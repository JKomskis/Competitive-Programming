import Data.Char (digitToInt)
import qualified Data.Map as Map
import UnVarGraph (neighbors)
import Data.List (foldl', intercalate)

neighbors :: (Int, Int) -> [(Int, Int)]
neighbors (r, c) = [(r + x, c + y) | x<-[-1..1], y<-[-1..1], not (x == 0 && y == 0)]

processFlash :: Map.Map (Int, Int) Int -> Map.Map (Int, Int) Int
processFlash matrix = if null $ Map.filter (> 9) matrix
                      then
                          matrix
                      else
                          let entries = Map.toList $ Map.filter (> 9) matrix
                              loc = fst . head $ entries
                              (lastRow, lastCol) = fst . last $ Map.toList matrix
                              matrix1 = Map.insert loc 0 matrix
                              adjPoints = filter (\(r, c) -> r >= 0 && r <= lastRow && c >= 0 && c <= lastCol) $ Main.neighbors loc
                              matrix2 = foldl' (\acc x -> Map.adjust (+1) x acc) matrix1 adjPoints
                              matrix3 = processFlash matrix2
                          in
                          Map.insert loc 0 matrix3

processStep :: Map.Map (Int, Int) Int -> Map.Map (Int, Int) Int
processStep matrix = fst firstSame
    where incrementedMatrix = Map.map (+ 1) matrix
          flashSubsteps = iterate processFlash incrementedMatrix
          adjSubsteps = zip flashSubsteps (tail flashSubsteps)
          firstSame = head $ dropWhile (\(before, after) -> before /= after) adjSubsteps

showMatrix :: Map.Map (Int, Int) Int -> String
showMatrix matrix = unlines rows
    where (lastRow, lastCol) = fst . last $ Map.toList matrix
          locations = [ [(r, c) | c<-[0..lastCol]] | r<-[0..lastRow] ]
          rows = map (concatMap (\(r, c) -> show $ matrix Map.! (r, c))) locations

main :: IO ()
main = do
    input <- getContents
    let rows = length . lines $ input
        cols = length . head . lines $ input
        matrixList = concatMap (map digitToInt) . lines $ input
        mapEntries = zip [(x, y) | x<-[0..rows-1], y<-[0..cols-1]] matrixList
        matrix = Map.fromList mapEntries
        steps = iterate processStep matrix
        numFlashes = map (Map.size . Map.filter (0 ==)) steps
        firstSyncFlash = length (takeWhile (rows*cols /=) numFlashes)
    putStrLn $ showMatrix matrix
    putStrLn $ showMatrix $ steps !! 1
    print $ numFlashes !! 1
    putStrLn $ showMatrix $ steps !! 2
    print $ numFlashes !! 2
    print firstSyncFlash
