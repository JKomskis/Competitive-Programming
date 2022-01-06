{-# LANGUAGE TupleSections #-}
import Data.Char (digitToInt)
import Data.List (foldl', sortOn, sortBy)
import qualified Data.Array as Array
import qualified Data.Map as Map
import Debug.Trace (traceShow)

data Point = Point {rLoc :: Int, cLoc :: Int}
    deriving (Eq, Show, Ord)

-- isLowSpot :: [[Int]] -> Point -> Bool
-- isLowSpot matrix point = all (\adjP -> matrix !! rLoc point !! cLoc point < matrix !! rLoc adjP !! cLoc adjP) adjPoints
--     where rows = length matrix
--           cols = length . head $ matrix
--           adjPoints = filter (\p -> rLoc p >= 0 && rLoc p < rows && cLoc p >= 0 && cLoc p < cols)
--             [ Point {rLoc = rLoc point - 1, cLoc = cLoc point + 0},
--               Point {rLoc = rLoc point + 1, cLoc = cLoc point + 0}, 
--               Point {rLoc = rLoc point + 0, cLoc = cLoc point - 1},
--               Point {rLoc = rLoc point + 0, cLoc = cLoc point + 1}
--             ]


-- findLowSpots :: [[Int]] -> [[(Int, Bool)]]
-- findLowSpots matrix = map (map (\x -> (matrix !! rLoc x !! cLoc x, isLowSpot matrix x))) locations
--     where rows = length matrix
--           cols = length . head $ matrix
--           locations = [ [Point {rLoc = x, cLoc = y} | y<-[0..cols-1]] | x<-[0..rows-1] ]

neighbors :: Point -> [Point]
neighbors point = [ Point{rLoc = r-1, cLoc = c}, Point{rLoc = r+1, cLoc = c}, Point{rLoc = r, cLoc = c-1}, Point{rLoc = r, cLoc = c+1} ]
    where r = rLoc point
          c = cLoc point

floodFill :: (Array.Array (Int, Int) (Int, Int), Int) -> Point -> (Array.Array (Int, Int) (Int, Int), Int)
floodFill (matrix, basinNum) point = if rLoc point >= firstRow && rLoc point <= lastRow && cLoc point >= firstCol && cLoc point <= lastCol
                                        && fst (matrix Array.! (rLoc point, cLoc point)) /= 9
                                        && snd (matrix Array.! (rLoc point, cLoc point)) == -1
                                     then
                                        (updatedMatrixWest, basinNum + 1)
                                     else
                                        (matrix, basinNum)
    where ((firstRow, firstCol), (lastRow, lastCol)) = Array.bounds matrix
          adjPoints = neighbors point
          (val, _) = matrix Array.! (rLoc point, cLoc point)
          updatedMatrixSelf = matrix Array.// [((rLoc point, cLoc point), (val, basinNum))]
          updatedMatrixSouth = fst $ floodFill (updatedMatrixSelf, basinNum) (adjPoints !! 0)
          updatedMatrixNorth = fst $ floodFill (updatedMatrixSouth, basinNum) (adjPoints !! 1)
          updatedMatrixEast = fst $ floodFill (updatedMatrixNorth, basinNum) (adjPoints !! 2)
          updatedMatrixWest = fst $ floodFill (updatedMatrixEast, basinNum) (adjPoints !! 3)


findBasins :: Array.Array (Int, Int) Int -> Array.Array (Int, Int) (Int, Int)
findBasins matrix = fst $ foldl' floodFill (initialBasins, 0) $ concat locations
    where (_, (lastRow, lastCol)) = Array.bounds matrix
          locations = [ [Point {rLoc = x, cLoc = y} | y<-[0..lastCol], matrix Array.! (x, y) /= 9] | x<-[0..lastRow] ]
          initialBasins = Array.listArray (Array.bounds matrix) $ map (, -1) $ Array.elems matrix

main :: IO ()
main = do
    input <- getContents
    let matrix = map (map digitToInt) . lines $ input :: [[Int]]
        rows = length matrix
        cols = length $ head matrix
        matrixArr = Array.listArray ((0, 0), (rows-1, cols-1)) $ concat matrix
        withBasins = findBasins matrixArr
        -- withLowSpots = findLowSpots matrix
        -- lowHeights = map fst . filter snd $ concat withLowSpots
        basinSizes = foldl' (\acc x -> Map.insert x (Map.findWithDefault 0 x acc + 1) acc) Map.empty $
            filter (/= -1) $ map snd $ Array.elems withBasins
        top3Basins = take 3 $ sortBy (flip compare) $ Map.elems basinSizes
        ans = product top3Basins

    -- print withBasins
    print basinSizes
    print ans