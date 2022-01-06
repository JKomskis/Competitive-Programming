import qualified Data.Map as Map
import Data.Text (pack, splitOn, unpack)
import Data.List (foldl', sort)
import Data.Char (ord, chr)
import qualified Data.Array as Array
import Debug.Trace (traceShow)

getFreqMap :: String -> Map.Map Char Int
getFreqMap = foldl' (\acc x -> Map.insertWith (+) x 1 acc) Map.empty

mergeFreqMaps :: Map.Map Char Int -> Map.Map Char Int -> Map.Map Char Int
mergeFreqMaps = Map.unionWith (+)

getCharsBetween :: Map.Map String Char -> Char -> Char -> Int -> Map.Map Char Int
getCharsBetween rules first second depth = f rules first second depth
    where f rules first second 0 = Map.empty
          f rules first second depth = let newChar = rules Map.! [first,second] in
                Map.singleton newChar 1
                `mergeFreqMaps` (fs Array.! (ord first, ord newChar, depth-1))
                `mergeFreqMaps` (fs Array.! (ord newChar, ord second, depth-1))
            
          bounds = ((ord 'A', ord 'A', 0), (ord 'Z', ord 'Z', depth))
          fs = Array.listArray bounds [f rules (chr x) (chr y) z | (x, y, z) <- Array.range bounds]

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
        step10 = processTemplate rulesMap template 40

        freqs = sort $ Map.elems step10
        ans = last freqs - head freqs

    print freqs
    print (last freqs, head freqs)
    print ans