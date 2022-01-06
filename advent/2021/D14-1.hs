import qualified Data.Map as Map
import Data.Text (pack, splitOn, unpack)
import Data.List (foldl', sort)

getFreqMap :: String -> Map.Map Char Int
getFreqMap = foldl' (\acc x -> Map.insertWith (+) x 1 acc) Map.empty

mergeFreqMaps :: Map.Map Char Int -> Map.Map Char Int -> Map.Map Char Int
mergeFreqMaps = Map.unionWith (+)

getCharsBetween :: Map.Map String Char -> Char -> Char -> Int -> Map.Map Char Int
getCharsBetween rules first second 0 = Map.empty
getCharsBetween rules first second depth = Map.insertWith (+) newChar 1 $ mergeFreqMaps leftResult rightResult
    where newChar = rules Map.! [first,second]
          leftResult = getCharsBetween rules first newChar (depth-1)
          rightResult = getCharsBetween rules newChar second (depth-1)

processTemplate :: Map.Map String Char -> String -> Int -> Map.Map Char Int
processTemplate rules template depth = finalFreqMap
    where templateFreqMap = getFreqMap template
          adjPairs = zip template (tail template)
          finalFreqMap = foldl' (\acc (first, second) -> mergeFreqMaps acc (getCharsBetween rules first second depth)) templateFreqMap adjPairs

main :: IO ()
main = do
    input <- getContents
    let (template:_:ruleLines) = lines input
        rules = map (\x -> let before:after:_ = (map unpack . splitOn (pack " -> ") . pack $ x) in (before, head after)) ruleLines
        rulesMap = Map.fromList rules
        step10 = processTemplate rulesMap template 10
        
        freqs = sort $ Map.elems step10
        ans = last freqs - head freqs

    print freqs
    print (last freqs, head freqs)
    print ans