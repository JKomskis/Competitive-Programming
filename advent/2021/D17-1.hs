import Debug.Trace (traceShow)
import Data.List (foldl')
possibleXVelocities :: Int -> Int -> [Int]
possibleXVelocities minX maxX = [x | x<-[1..maxX], let finalX = (x*(x+1)) `div` 2, finalX >= minX && finalX <= maxX]

allPoints :: (Int, Int) -> Int -> Int -> [(Int, Int)]
allPoints (xLoc, yLoc) xVel yVel = newLoc : allPoints newLoc newXVel newYVel
    where newLoc = (xLoc + xVel, yLoc + yVel)
          newXVel = max 0 (xVel-1)
          newYVel = yVel-1

inTargetArea :: (Int, Int) -> (Int, Int) -> Int -> Int -> Bool
inTargetArea (minX, maxX) (minY, maxY) xVel yVel = any (\(x, y) -> x >= minX && x <= maxX && y >= minY && y <= maxY) points
    where points = takeWhile (\(x,y) -> y >= minY && x <= maxX) (allPoints (0, 0) xVel yVel)

getMaxYVelocity :: (Int, Int) -> (Int, Int) -> Int -> Int
getMaxYVelocity xBound@(minX, maxX) yBound@(minY, maxY) xVel = last possibleY
    where possibleY = filter (inTargetArea xBound yBound xVel) [1..1000]

main :: IO ()
main  = do
    input <- getContents
    let [minX, maxX, minY, maxY] = map read $ words input :: [Int]
        possibleX = possibleXVelocities minX maxX
        possibleVelocities = map (\x -> (x, getMaxYVelocity (minX, maxX) (minY, maxY) x)) possibleX
        bestY = foldl' (\acc (xVel, yVel) -> max yVel acc) 0 possibleVelocities
        maxHeight = (bestY * (bestY + 1)) `div` 2
        
    print possibleVelocities
    print maxHeight