import qualified Data.Map as Map
import qualified Data.Set as Set
import Debug.Trace
import Data.List (foldl')

data Entry = Entry { patterns :: [Set.Set Char], readout :: [Set.Set Char], segmentMapping :: Map.Map Char Char }
    deriving (Eq, Ord, Show)

num1478 :: [Entry] -> Int
num1478 = foldl' (\acc x -> acc +
    foldl' (\acc2 x2 -> acc2 + if length x2 `elem` numSegs then 1 else 0) 0 (readout x)) 0
    where numSegs = [2, 3, 4, 7]

getPatternsByLength :: Entry -> Int -> [Set.Set Char]
getPatternsByLength entry len = filter (\x -> length x == len) (patterns entry)

setMappings :: Entry -> Entry
setMappings entry = newEntry
    where segments = ['a'..'g']
          mapping = foldl' (\acc x -> Map.insert (getMapping entry x) x acc) Map.empty segments
          newEntry = entry{ segmentMapping = mapping}

getMapping :: Entry -> Char -> Char
getMapping entry 'a' = Set.elemAt 0 $ head (getPatternsByLength entry 3) Set.\\ head (getPatternsByLength entry 2)
getMapping entry 'd' = let patterns = getPatternsByLength entry 5
                           number4 = head $ getPatternsByLength entry 4 in
    Set.elemAt 0 $ foldl' Set.intersection number4 patterns
getMapping entry 'f' = let patterns = getPatternsByLength entry 6
                           number1 = head $ getPatternsByLength entry 2 in
    Set.elemAt 0 $ foldl' Set.intersection number1 patterns
getMapping entry 'c' = Set.elemAt 0 $ head (getPatternsByLength entry 2) Set.\\ Set.fromList [getMapping entry 'f']
getMapping entry 'g' = let (first:others) = getPatternsByLength entry 5 in
    Set.elemAt 0 $ foldl' Set.intersection first others Set.\\ Set.fromList [getMapping entry 'a', getMapping entry 'd']
getMapping entry 'b' = let patterns = getPatternsByLength entry 6
                           number4 = head $ getPatternsByLength entry 4
                           number1 = head $ getPatternsByLength entry 2 in
    Set.elemAt 0 $ foldl' Set.intersection (number4 Set.\\ number1) patterns
getMapping entry 'e' = Set.elemAt 0 $ Set.fromList ['a', 'b', 'c', 'd', 'e', 'f', 'g']
                                        Set.\\ Set.fromList[getMapping entry x | x<-['a'..'g'], x /= 'e']
getMapping entry _ = '\0'

translateDigit :: Entry -> Set.Set Char -> Set.Set Char
translateDigit entry digit = translated
    where translated = Set.map (segmentMapping entry Map.!) digit

translateReadout :: Entry -> Int
translateReadout entry = foldl' (\acc x -> acc * 10 + x) 0 digits
    where segmentNumberMap = Map.fromList [
            (Set.fromList ['a', 'b', 'c', 'e', 'f', 'g'], 0),
            (Set.fromList ['c', 'f'], 1),
            (Set.fromList ['a', 'c', 'd', 'e', 'g'], 2),
            (Set.fromList ['a', 'c', 'd', 'f', 'g'], 3),
            (Set.fromList ['b', 'c', 'd', 'f'], 4),
            (Set.fromList ['a', 'b', 'd', 'f', 'g'], 5),
            (Set.fromList ['a', 'b', 'd', 'e', 'f', 'g'], 6),
            (Set.fromList ['a', 'c', 'f'], 7),
            (Set.fromList ['a', 'b', 'c', 'd', 'e', 'f', 'g'], 8),
            (Set.fromList ['a', 'b', 'c', 'd', 'f', 'g'], 9)
            ]
          translatedSegs = map (translateDigit entry) (readout entry)
          digits = map (segmentNumberMap Map.!) translatedSegs


parseLine :: String -> Entry
parseLine line = Entry { patterns = map Set.fromList pats, readout = map Set.fromList display, segmentMapping = Map.empty }
    where wrds = words line
          (pats, _:display) = break (== "|") wrds

main :: IO ()
main = do
    input <- getContents
    let entries = map parseLine . lines $ input
        processedEntries = map setMappings entries
    mapM_ print processedEntries
    let outputNums = map translateReadout processedEntries
    mapM_ print $ zip processedEntries outputNums
    print $ sum outputNums

-- 1 -> pattern with 2 segs
-- 4 -> pattern with 4 segs
-- 7 -> pattern with 3 segs
-- 8 -> pattern with 7 segs

-- seg a = pattern with 3 segs - pattern with 2 segs
-- seg d = intersection of all patterns with 5 segs and #4
-- seg f = intersection of all patterns with 6 segs and #1
-- seg c = #1 - seg f
-- seg g = intersection of all pattersn with 5 segs - a - d
-- seg b = (#4 - #1) intersect intersection of all patterns with 6 segs
-- seg e = #8 - other segs
