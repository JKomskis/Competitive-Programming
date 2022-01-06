import Data.Array as Array
import Data.List (foldl')
import Debug.Trace

nextCol :: Array.Array (Int, Int) Char -> Int -> Int
nextCol matrix c = (c + 1) `mod` (maxC+1)
    where ((minR, minC), (maxR, maxC)) = Array.bounds matrix

nextRow :: Array.Array (Int, Int) Char -> Int -> Int
nextRow matrix r = (r + 1) `mod` (maxR+1)
    where ((minR, minC), (maxR, maxC)) = Array.bounds matrix

canMoveEast :: Array.Array (Int, Int) Char -> (Int, Int) -> Bool
canMoveEast matrix (r, c) = matrix Array.! (r, c) == '>'
                            && matrix Array.! (targetR, targetC) == '.'
    where (targetR, targetC) = (r, nextCol matrix c)

processEast :: Array.Array (Int, Int) Char -> [((Int, Int), Char)]
processEast matrix = delta
    where ((minR, minC), (maxR, maxC)) = Array.bounds matrix
          locs = [(r, c) | r<-[minR..maxR], c<-[minC..maxC]]
          delta = foldl' (\acc (r, c) ->
              if canMoveEast matrix (r, c) then acc ++ [((r, c), '.'), ((r, nextCol matrix c), '>')]
              else acc
            ) [] locs

canMoveSouth :: Array.Array (Int, Int) Char -> (Int, Int) -> Bool
canMoveSouth matrix (r, c) = matrix Array.! (r, c) == 'v'
                            && matrix Array.! (targetR, targetC) == '.'
    where (targetR, targetC) = (nextRow matrix r, c)

processSouth :: Array.Array (Int, Int) Char -> [((Int, Int), Char)]
processSouth matrix = delta
    where ((minR, minC), (maxR, maxC)) = Array.bounds matrix
          locs = [(r, c) | r<-[minR..maxR], c<-[minC..maxC]]
          delta = foldl' (\acc (r, c) ->
              if canMoveSouth matrix (r, c) then acc ++ [((r, c), '.'), ((nextRow matrix r, c), 'v')]
              else acc
            ) [] locs

processStep :: Array.Array (Int, Int) Char -> Array.Array (Int, Int) Char
processStep matrix = matrixAfterSouth
    where eastMoves = processEast matrix
          matrixAfterEast = matrix Array.// eastMoves
          southMoves = processSouth matrixAfterEast
          matrixAfterSouth = matrixAfterEast Array.// southMoves

printArray :: Array.Array (Int, Int) Char -> String
printArray matrix = str
    where ((minR, minC), (maxR, maxC)) = Array.bounds matrix
          str = unlines [[matrix Array.! (r, c) | c<-[minC..maxC]] | r<-[minR..maxR]]

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        maxR = length $ lines input
        maxC = length $ head $ lines input
        matrix = Array.listArray ((0, 0), (maxR-1, maxC-1)) (concat lns)
        steps = iterate processStep matrix
        changes = zip steps (tail steps)
        first = break (uncurry (==)) changes
        ans = length (fst first) + 1

    -- putStrLn $ printArray $ head steps
    -- putStrLn $ printArray $ steps !! 1
    print ans
    return ()