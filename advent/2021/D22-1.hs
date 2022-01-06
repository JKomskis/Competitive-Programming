import Data.Text (splitOn, pack, unpack)
data Command = Command{
    on :: Bool,
    minX :: Int,
    maxX :: Int,
    minY :: Int,
    maxY :: Int,
    minZ :: Int,
    maxZ :: Int
}

parseCommand :: String -> Command
parseCommand line = Command{on = state == "on", minX = minX, maxX = maxX, minY = minY, maxY = maxY, minZ = minZ, maxZ = maxZ}
    where [state, rest] = words line
          [_:_:xStr, _:_:yStr, _:_:zStr] = map unpack $ splitOn (pack ",") $ pack rest
          [minX, maxX] = map (read . unpack) $ splitOn (pack "..") $ pack xStr
          [minY, maxY] = map (read . unpack) $ splitOn (pack "..") $ pack yStr
          [minZ, maxZ] = map (read . unpack) $ splitOn (pack "..") $ pack zStr

pointInCommand :: Command -> (Int, Int, Int) -> Bool
pointInCommand cmd (x,y,z) = x >= minX cmd && x <= maxX cmd
                             && y >= minY cmd && y <= maxY cmd
                             && z >= minZ cmd && z <= maxZ cmd

isOn :: [Command] -> (Int, Int, Int) -> Bool
isOn commands point = not (null firstRelevant) && on (head firstRelevant)
    where firstRelevant = dropWhile (\x -> not $ pointInCommand x point) commands

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        commands = reverse $ map parseCommand lns
        queryPoints = [(x, y, z) | x<-[-50..50], y<-[-50..50], z<-[-50..50]]
        numOn = length $  filter (== True) $ map (isOn commands) queryPoints

    print numOn