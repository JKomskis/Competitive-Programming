import Data.List
data DepthInfo = DepthInfo { currDepth :: Int, numIncreases :: Int}

foldFunc :: (Int, Int) -> Int -> (Int, Int)
foldFunc (currDepth, numIncreases) x = (x, newNumIncreases)
    where newNumIncreases = if x > currDepth then numIncreases + 1 else numIncreases

getNumIncreasing :: [Int] -> Int
getNumIncreasing (initialDepth:depths) =
    snd $ foldl' foldFunc (initialDepth, 0) depths

groupNums :: [Int] -> [Int]
groupNums [] = []
groupNums [_] = []
groupNums [_, _] = []
groupNums (a:b:c:xs) = (a + b + c) : groupNums (b:c:xs)

main :: IO ()
main = do
    input <- getContents
    let inputNums = map read $ lines input
        inputGroups = groupNums inputNums
        ans = getNumIncreasing inputGroups
    print ans
