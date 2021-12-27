import Data.List

foldFunc :: (Int, Int) -> (String, Int) -> (Int, Int)
foldFunc (xLoc, depLoc) ("forward", amt) = (xLoc + amt, depLoc)
foldFunc (xLoc, depLoc) ("up", amt) = (xLoc, depLoc - amt)
foldFunc (xLoc, depLoc) ("down", amt) = (xLoc, depLoc + amt)

getFinalLocation :: [(String, Int)] -> (Int, Int)
getFinalLocation cmds = foldl' foldFunc (0, 0) cmds

main :: IO ()
main = do
    input <- getContents
    let cmdStrs = map words $ lines input
        cmds = map (\(dir:amt:_) -> (dir, read amt :: Int)) cmdStrs
        finalLoc = getFinalLocation cmds
    print (fst finalLoc * snd finalLoc)
