{-# LANGUAGE TupleSections #-}
import Debug.Trace (traceShow)
import Data.List (foldl')
possibleXVelocities :: Int -> Int -> [Int]
possibleXVelocities minX maxX = [1..216]

allPoints :: (Int, Int) -> Int -> Int -> [(Int, Int)]
allPoints (xLoc, yLoc) xVel yVel = newLoc : allPoints newLoc newXVel newYVel
    where newLoc = (xLoc + xVel, yLoc + yVel)
          newXVel = max 0 (xVel-1)
          newYVel = yVel-1

inTargetArea :: (Int, Int) -> (Int, Int) -> Int -> Int -> Bool
inTargetArea (minX, maxX) (minY, maxY) xVel yVel = any (\(x, y) -> x >= minX && x <= maxX && y >= minY && y <= maxY) points
    where points = takeWhile (\(x,y) -> y >= minY && x <= maxX) (allPoints (0, 0) xVel yVel)

getPossibleYVelocities :: (Int, Int) -> (Int, Int) -> Int -> [Int]
getPossibleYVelocities xBound@(minX, maxX) yBound@(minY, maxY) xVel = possibleY
    where possibleY = filter (inTargetArea xBound yBound xVel) [-133..1000]

main :: IO ()
main  = do
    input <- getContents
    let [minX, maxX, minY, maxY] = map read $ words input :: [Int]
        possibleX = possibleXVelocities minX maxX
        possibleVelocities = concatMap (\x -> let yVels = getPossibleYVelocities (minX, maxX) (minY, maxY) x in
            map (x,) yVels) possibleX
        
    print possibleVelocities
    print $ length possibleVelocities