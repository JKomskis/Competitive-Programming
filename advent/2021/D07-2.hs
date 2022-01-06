import Data.Text (pack, split, unpack)
import Data.List (foldl', sort)

calculateCost:: [Int] -> Int -> Int 
calculateCost positions target = foldl' (\acc x ->
    let dist = abs (target - x) in
        acc + (dist * (dist+1) `div` 2)) 0 positions

main :: IO ()
main = do
    input <- getContents
    let positions = map (read . unpack) . split (==',') . pack $ input :: [Int]
        averagePosition = fromIntegral(sum positions) / fromIntegral (length positions)
        target1 = floor averagePosition
        target2 = ceiling averagePosition
        ans = min (calculateCost positions target1) (calculateCost positions target2)
    print target1
    print target2
    print ans

