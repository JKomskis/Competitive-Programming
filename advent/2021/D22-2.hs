import Data.Text (splitOn, pack, unpack)
import Data.List (foldl')
data Cuboid = Cuboid{
    multiplier :: Int,
    minX :: Int,
    maxX :: Int,
    minY :: Int,
    maxY :: Int,
    minZ :: Int,
    maxZ :: Int
}
    deriving (Show, Eq, Ord)

parseCommand :: String -> Cuboid
parseCommand line = Cuboid{multiplier = if state == "on" then 1 else -1, minX = minX, maxX = maxX, minY = minY, maxY = maxY, minZ = minZ, maxZ = maxZ}
    where [state, rest] = words line
          [_:_:xStr, _:_:yStr, _:_:zStr] = map unpack $ splitOn (pack ",") $ pack rest
          [minX, maxX] = map (read . unpack) $ splitOn (pack "..") $ pack xStr
          [minY, maxY] = map (read . unpack) $ splitOn (pack "..") $ pack yStr
          [minZ, maxZ] = map (read . unpack) $ splitOn (pack "..") $ pack zStr

getIntersection :: Cuboid -> Cuboid -> Maybe Cuboid
getIntersection a b = if resultGood then Just int else Nothing
    where int = Cuboid{
            multiplier = multiplier a * (-1),
            minX = max (minX a) (minX b),
            maxX = min (maxX a) (maxX b),
            minY = max (minY a) (minY b),
            maxY = min (maxY a) (maxY b),
            minZ = max (minZ a) (minZ b),
            maxZ = min (maxZ a) (maxZ b)
            }
          resultGood = minX int <= maxX int && minY int <= maxY int && minZ int <= maxZ int

getAllCuboids :: [Cuboid] -> Cuboid -> [Cuboid]
getAllCuboids cuboids cmd = finalCuboids
    where newCuboids = foldl' (\acc x -> 
            case getIntersection x cmd of
              Just int -> int : acc
              Nothing -> acc) [] cuboids
          finalCuboids = if multiplier cmd == 1 then
              cmd : newCuboids
          else
              newCuboids

getArea :: Cuboid -> Int
getArea c = multiplier c * (maxX c - minX c + 1) * (maxY c - minY c + 1) * (maxZ c - minZ c + 1)

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        commands = map parseCommand lns
        cuboids = foldl' (\acc x -> acc ++ getAllCuboids acc x) [head commands] (tail commands)
        area = sum $ map getArea cuboids

    -- putStrLn $ unlines $ map show cuboids
    -- print $ map getArea cuboids
    print area