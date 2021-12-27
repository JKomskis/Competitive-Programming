import Data.Char (digitToInt)
import Data.List
import Debug.Trace

binaryDigitsToInt :: [Int] -> Int
binaryDigitsToInt = foldl' (\acc x -> acc * 2 + x) 0

selectO2Num :: [[Int]] -> [Int]
selectO2Num [value] = value
selectO2Num matrix = mostCommon : selectO2Num (map tail (filter (\x -> head x == mostCommon) matrix))
    where nums = length matrix
          firstColSum = sum (map (!! 0) matrix)
          mostCommon = if firstColSum * 2 >= nums then 1 else 0

selectCO2Num :: [[Int]] -> [Int]
selectCO2Num [value] = value
selectCO2Num matrix = leastCommon : selectCO2Num (map tail (filter (\x -> head x == leastCommon) matrix))
    where nums = length matrix
          firstColSum = sum . map (!! 0) $ matrix
          mostCommon = if firstColSum * 2 >= nums then 1 else 0
          leastCommon = if mostCommon == 1 then 0 else 1

main :: IO ()
main = do
    input <- getContents
    let inputMatrix = map (map digitToInt) (lines input)
        o2Num = binaryDigitsToInt . selectO2Num $ inputMatrix
        co2Num = binaryDigitsToInt . selectCO2Num $ inputMatrix
    -- print o2Num
    -- print co2Num
    print (o2Num * co2Num)