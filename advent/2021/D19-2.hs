import Data.Text (splitOn, pack, unpack)
import Debug.Trace (traceShow)
import qualified Data.Array as Array
import Data.List (foldl', nub, sort)
import qualified Data.Map as Map

type Point = (Int, Int, Int)
data Scanner = Scanner {scannerNum :: Int, scannerLoc :: Point, beaconLocs :: [Point]}
    deriving (Show, Eq, Ord)

scannerLocated :: Scanner -> Bool
scannerLocated scanner = (-1, -1, -1) /= scannerLoc scanner

subtractPoints :: Point -> Point -> Point
subtractPoints a@(x1,y1,z1) b@(x2,y2,z2) = addPoints a (-x2,-y2,-z2)

addPoints :: Point -> Point -> Point
addPoints (x1,y1,z1) (x2,y2,z2) = (x1+x2,y1+y2,z1+z2)

-- from https://rosettacode.org/wiki/Matrix_multiplication#Haskell
matMult :: Point -> [[Int]] -> Point
matMult (x,y,z) vss =
  let uss = [[x, y, z]]
      go xs
        | null xs = []
        | otherwise = foldl1 (zipWith (+)) xs
      [[newX, newY, newZ]] = go . zipWith (flip (map . (*))) vss <$> uss
   in (newX, newY, newZ)

parseScanner :: [String] -> Int -> Scanner
parseScanner (header:lns) scannerNum = Scanner{scannerNum = scannerNum, scannerLoc = (-1, -1, -1), beaconLocs = locs}
    where numStrs = map (map (read . unpack) . splitOn (pack ",") . pack) lns :: [[Int]]
          locs = map (\[x,y,z] -> (x, y, z)) numStrs
parseScanner _ _ = error "Error parsing scanner"

parseScanners :: [String] ->Int -> [Scanner]
parseScanners [] _ = []
parseScanners lines scannerNum = parseScanner scannerLines scannerNum : parseScanners noNewLine (scannerNum+1)
    where (scannerLines, rest) = break null lines
          noNewLine
            | null rest = rest
            | head rest == "" = tail rest
            | otherwise = rest

rotationMatrices :: [[[Int]]]
rotationMatrices = [
    [[1,0,0],[0,1,0],[0,0,1]],
    [[1,0,0],[0,0,-1],[0,1,0]],
    [[1,0,0],[0,-1,0],[0,0,-1]],
    [[1,0,0],[0,0,1],[0,-1,0]],
    [[0,-1,0],[1,0,0],[0,0,1]],
    [[0,0,1],[1,0,0],[0,1,0]],
    [[0,1,0],[1,0,0],[0,0,-1]],
    [[0,0,-1],[1,0,0],[0,-1,0]],
    [[-1,0,0],[0,-1,0],[0,0,1]],
    [[-1,0,0],[0,0,-1],[0,-1,0]],
    [[-1,0,0],[0,1,0],[0,0,-1]],
    [[-1,0,0],[0,0,1],[0,1,0]],
    [[0,1,0],[-1,0,0],[0,0,1]],
    [[0,0,1],[-1,0,0],[0,-1,0]],
    [[0,-1,0],[-1,0,0],[0,0,-1]],
    [[0,0,-1],[-1,0,0],[0,1,0]],
    [[0,0,-1],[0,1,0],[1,0,0]],
    [[0,1,0],[0,0,1],[1,0,0]],
    [[0,0,1],[0,-1,0],[1,0,0]],
    [[0,-1,0],[0,0,-1],[1,0,0]],
    [[0,0,-1],[0,-1,0],[-1,0,0]],
    [[0,-1,0],[0,0,1],[-1,0,0]],
    [[0,0,1],[0,1,0],[-1,0,0]],
    [[0,1,0],[0,0,-1],[-1,0,0]]
    ]

getAllRotations :: Scanner -> [Scanner]
getAllRotations scanner = map (\mat -> scanner{beaconLocs = map (`matMult` mat) (beaconLocs scanner)}) rotationMatrices

overlaps :: Scanner -> Scanner -> Maybe Scanner
overlaps reference scanner = ans
    where allPairs = [(refPoint, currPoint) | refPoint<-beaconLocs reference, currPoint<-beaconLocs scanner]
          diffs = map (uncurry subtractPoints) allPairs
          diffMap = Map.fromListWith (+) [(k, 1) | k <- diffs]
          mostCommon = Map.foldlWithKey' (\acc@(maxKey, maxFreq) key x -> if x > maxFreq then (key, x) else acc) ((0, 0, 0), 0) diffMap
          ans = if snd mostCommon >= 12 then
              traceShow (show (scannerNum reference) ++ "->" ++ show (scannerNum scanner) ++ " " ++ show (fst mostCommon))
              Just scanner{scannerLoc = addPoints (scannerLoc reference) (fst mostCommon)}
            else
              Nothing
        --   ans = if snd mostCommon >= 12 then
        --         traceShow (show (scannerNum reference) ++ "->" ++ show (scannerNum scanner) ++ " " ++ show (fst mostCommon)) Just (fst mostCommon)
        --     else
        --         Nothing

tryToLocateScanner :: Scanner -> Scanner -> Scanner
tryToLocateScanner reference scanner
    | scannerLocated scanner = scanner
    | otherwise = newScanner
    where rotations = getAllRotations scanner
          results = map (overlaps reference) rotations
          successfulOverlap = dropWhile (Nothing ==) results
          newScanner = if null successfulOverlap then
                scanner
              else case head successfulOverlap of
                Just s -> s
                Nothing -> error "Nothing should be dropped"

locateScanners :: [Scanner] -> Scanner -> [Scanner]
locateScanners scanners reference = finalScanners
    where newScanners = map (tryToLocateScanner reference) scanners
          updatedScanners = map snd $ filter (uncurry (/=)) $ zip scanners newScanners
          finalScanners = foldl' locateScanners newScanners updatedScanners

manhattanDistance :: Point -> Point -> Int
manhattanDistance (x1,y1,z1) (x2,y2,z2) = abs (x1-x2) + abs (y1-y2) + abs (z1-z2)

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        scanners = parseScanners lns 0
        initialScanners =  (head scanners){scannerLoc = (0, 0, 0)} : tail scanners
        withLocations = locateScanners initialScanners (head initialScanners)
        allBeacons = nub $ concatMap (\s -> map (addPoints (scannerLoc s)) (beaconLocs s)) withLocations
        scannerLocs = map scannerLoc withLocations
        distances = [manhattanDistance a b | a<-scannerLocs, b<-scannerLocs]

    print scanners
    print withLocations
    print $ sort allBeacons
    print $ length allBeacons
    print $ maximum distances