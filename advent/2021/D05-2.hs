-- Compile with the -package parsec flag
import Text.Parsec.Char
import Text.Parsec.String
import Text.Parsec.Combinator
import Text.Parsec.Prim
import qualified Data.Map as Map
import Data.List
import Debug.Trace

data VentLine = VentLine { startX :: Int, startY :: Int, endX :: Int, endY :: Int }
    deriving (Eq, Show)

data Point = Point { x :: Int, y :: Int }
    deriving (Eq, Ord, Show)

parseLines :: Parser [VentLine]
parseLines = many $ do
    startX <- read <$> many1 digit
    char ','
    startY <- read <$> many1 digit
    string " -> "
    endX <- read <$> many1 digit
    char ','
    endY <- read <$> many1 digit
    char '\n'
    return VentLine { startX = startX, startY = startY, endX = endX, endY = endY}

pointsInVentLine :: VentLine -> [Point]
pointsInVentLine ventLine = if startX ventLine == endX ventLine || startY ventLine == endY ventLine
    then
        [Point {x = x, y = y} | x <- xRange, y <- yRange]
    else
        zipWith (\x y -> Point {x = x, y = y}) xRange yRange
    where xRange = if startX ventLine <= endX ventLine then [startX ventLine..endX ventLine] else [startX ventLine, startX ventLine - 1..endX ventLine]
          yRange = if startY ventLine <= endY ventLine then [startY ventLine..endY ventLine] else [startY ventLine, startY ventLine - 1..endY ventLine]

addPointsToMap :: Map.Map Point Int -> [Point] -> Map.Map Point Int
addPointsToMap = foldl' (\acc x -> Map.insert x (Map.findWithDefault 0 x acc + 1) acc)

getOverlappingPoints :: [VentLine] -> Int
getOverlappingPoints ventLines = length $ Map.filter (>= 2) pointFreq
    where pointFreq = foldl' (\acc x -> addPointsToMap acc (pointsInVentLine x)) Map.empty ventLines

main :: IO ()
main = do
    input <- getContents
    case parse parseLines "" input of
      Left error -> print error
      Right ventLines -> print ans
          where ans = getOverlappingPoints ventLines

    return ()