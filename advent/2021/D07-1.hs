import Data.Text (pack, split, unpack)
import Data.List (foldl', sort)

calculateCost:: [Int] -> Int -> Int 
calculateCost positions target = foldl' (\acc x -> acc + abs (target - x)) 0 positions

main :: IO ()
main = do
    input <- getContents
    let positions = map (read . unpack) . split (==',') . pack $ input :: [Int]
        sortedPositions = sort positions
        target1 = sortedPositions !! (length sortedPositions `div` 2)
        target2 = sortedPositions !! ((length sortedPositions `div` 2) - 1)
        ans = min (calculateCost sortedPositions target1) (calculateCost sortedPositions target2)
    print target1
    print target2
    print ans