import qualified Data.Map as Map
import Data.Text (pack, splitOn, unpack)
import Data.List (foldl', sort)

processStep :: Map.Map String Char -> String -> String
processStep rules (first:second:rest) = first : (rules Map.! [first,second]) : processStep rules (second:rest)
processStep rules template = template

main :: IO ()
main = do
    input <- getContents
    let (template:_:ruleLines) = lines input
        rules = map (\x -> let before:after:_ = (map unpack . splitOn (pack " -> ") . pack $ x) in (before, head after)) ruleLines
        rulesMap = Map.fromList rules
        steps = iterate (processStep rulesMap) template
        step10 = steps !! 10
        freqMap = foldl' (\acc x -> Map.insertWith (+) x 1 acc) Map.empty step10
        freqs = sort $ Map.elems freqMap
        ans = last freqs - head freqs

    print freqs
    print (last freqs, head freqs)
    print ans