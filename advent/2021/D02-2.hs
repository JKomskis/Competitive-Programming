import Data.List

-- Triple is horizontal position, depth, aim
foldFunc :: (Int, Int, Int) -> (String, Int) -> (Int, Int, Int)
foldFunc (xLoc, depLoc, aim) ("forward", amt) = (xLoc + amt, depLoc + amt * aim, aim)
foldFunc (xLoc, depLoc, aim) ("up", amt) = (xLoc, depLoc, aim - amt)
foldFunc (xLoc, depLoc, aim) ("down", amt) = (xLoc, depLoc, aim + amt)

getFinalLocation :: [(String, Int)] -> (Int, Int)
getFinalLocation cmds = (xLoc, depLoc)
    where (xLoc, depLoc, aim) = foldl' foldFunc (0, 0, 0) cmds

main :: IO ()
main = do
    input <- getContents
    let cmdStrs = map words $ lines input
        cmds = map (\(dir:amt:_) -> (dir, read amt :: Int)) cmdStrs
        finalLoc = getFinalLocation cmds
    print (fst finalLoc * snd finalLoc)
