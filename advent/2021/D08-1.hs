import qualified Data.Map as Map
import qualified Data.Set as Set
import Debug.Trace
import Data.List (foldl')

data Entry = Entry { patterns :: [Set.Set Char], readout :: [Set.Set Char] }
    deriving (Eq, Ord, Show)

num1478 :: [Entry] -> Int 
num1478 = foldl' (\acc x -> acc + 
    foldl' (\acc2 x2 -> acc2 + if length x2 `elem` numSegs then 1 else 0) 0 (readout x)) 0
    where numSegs = [2, 3, 4, 7]

parseLine :: String -> Entry
parseLine line = Entry { patterns = map Set.fromList pats, readout = map Set.fromList display }
    where wrds = words line
          (pats, _:display) = break (== "|") wrds

main :: IO ()
main = do
    input <- getContents
    let entries = map parseLine . lines $ input
    print entries
    print $ num1478 entries