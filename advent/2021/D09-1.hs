import Data.Char (digitToInt)

data Point = Point {rLoc :: Int, cLoc :: Int}
    deriving (Eq, Show, Ord)

isLowSpot :: [[Int]] -> Point -> Bool
isLowSpot matrix point = all (\adjP -> matrix !! rLoc point !! cLoc point < matrix !! rLoc adjP !! cLoc adjP) adjPoints
    where rows = length matrix
          cols = length . head $ matrix
          adjPoints = filter (\p -> rLoc p >= 0 && rLoc p < rows && cLoc p >= 0 && cLoc p < cols)
            [ Point {rLoc = rLoc point - 1, cLoc = cLoc point + 0},
              Point {rLoc = rLoc point + 1, cLoc = cLoc point + 0}, 
              Point {rLoc = rLoc point + 0, cLoc = cLoc point - 1},
              Point {rLoc = rLoc point + 0, cLoc = cLoc point + 1}
            ]
          

findLowSpots :: [[Int]] -> [[(Int, Bool)]]
findLowSpots matrix = map (map (\x -> (matrix !! rLoc x !! cLoc x, isLowSpot matrix x))) locations
    where rows = length matrix
          cols = length . head $ matrix
          locations = [ [Point {rLoc = x, cLoc = y} | y<-[0..cols-1]] | x<-[0..rows-1] ]

sumLowSpots :: [Int] -> Int
sumLowSpots spots = sum spots + length spots

main :: IO ()
main = do
    input <- getContents
    let matrix = map (map digitToInt) . lines $ input :: [[Int]]
        withLowSpots = findLowSpots matrix
        lowHeights = map fst . filter snd $ concat withLowSpots
        ans = sumLowSpots lowHeights
    print ans