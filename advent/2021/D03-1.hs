import Data.Char (digitToInt)
import Data.List

binaryDigitsToInt :: [Int] -> Int
binaryDigitsToInt = foldl' (\acc x -> acc * 2 + x) 0

getRates :: [[Int]] -> (Int, Int)
getRates matrix = (binaryDigitsToInt gammaDigits, binaryDigitsToInt epsilonDigits)
    where matrixT = transpose matrix
          nums = length matrix
          rowSums = map sum matrixT
          gammaDigits = map (\total -> if total >= (nums `div` 2) then 1 else 0) rowSums
          epsilonDigits = map (\digit -> if digit == 0 then 1 else 0) gammaDigits
          

main :: IO ()
main = do
    input <- getContents
    let inputMatrix = map (map digitToInt) (lines input)
        (gammaRate, epsilonRate) = getRates inputMatrix
    print (gammaRate * epsilonRate)