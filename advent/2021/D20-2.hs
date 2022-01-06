import qualified Data.Array as Array
import Data.Char (digitToInt, intToDigit)
import Data.List (foldl')
import Debug.Trace

binaryToInt :: [Int] -> Int
binaryToInt = foldl' (\acc x -> acc*2 + x) 0

getOutputPixel :: Array.Array Int Int -> Array.Array (Int, Int) Int -> (Int, Int) -> Int
getOutputPixel algo matrix (row, col) = algo Array.! index
    where binaryVal = [matrix Array.! (r, c) | r<-[row-1..row+1], c<-[col-1..col+1]]
          index = binaryToInt binaryVal

processStep :: Array.Array Int Int -> Array.Array (Int, Int) Int -> Array.Array (Int, Int) Int
processStep algo matrix = outputMatrix
    where ((minX, minY), (maxX, maxY)) = Array.bounds matrix
          outputMatrix = Array.array ((minX+1,minY+1), (maxX-1,maxY-1))
            [((r, c), getOutputPixel algo matrix (r, c)) | r<-[minX+1..maxX-1], c<-[minY+1..maxY-1]]

printArray :: Array.Array (Int, Int) Int -> String
printArray arr = unlines strings
    where ((minR, minC), (maxR, maxC)) = Array.bounds arr
          strings = [[if arr Array.! (r, c) == 0 then '.' else '#' | c<-[minC..maxC]] | r<-[minR..maxR]]

main :: IO ()
main = do
    input <- getContents
    let algo:_:grid = lines input
        numAlgo = Array.listArray (0, length algo - 1) (map (\x -> if x == '.' then 0 else 1) algo)
        numGrid = map (map (\x -> if x == '.' then 0 else 1)) grid :: [[Int]]
        rows = length numGrid
        cols = length $ head numGrid
        inputArray = Array.listArray ((0, 0), (rows-1, cols-1)) (concat numGrid)
        startingArray = Array.array ((-110, -110), (rows+109, cols+109)) [((r, c), 0) | r<-[-110..rows+109], c<-[-110..cols+109]]
                        Array.// Array.assocs inputArray
        steps = iterate (processStep numAlgo) startingArray
        step2 = steps !! 50
        numLitPixels = length . filter (== 1) . Array.elems $ step2

    -- putStrLn $ printArray startingArray
    -- putStrLn $ printArray (steps !! 1)
    -- putStrLn $ printArray (steps !! 2)
    print numLitPixels