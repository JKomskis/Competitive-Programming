import Data.Text (split, pack, unpack)
import qualified Data.Map as Map
import Data.List

processDay :: Map.Map Int Int -> Map.Map Int Int
processDay map = reproduceMap
    where decMap = Map.foldlWithKey' (\acc key val -> Map.insert (key-1) val acc) map map
          numReproducing = Map.findWithDefault 0 (-1) decMap
          reproduceMap = Map.delete (-1) $
                         Map.adjust (+numReproducing) 6 $
                         Map.insert 8 numReproducing decMap

sumFish :: Map.Map Int Int -> Int
sumFish = Map.foldl' (+) 0

main :: IO ()
main = do
    input <- getContents
    let fish = map (read . unpack) . split (==',') . pack $ input :: [Int]
        freqMap = foldl' (\acc x -> Map.adjust (+1) x acc) (Map.fromAscList [(x, 0) | x<-[0..8]]) fish
        dayMaps = iterate processDay freqMap
        finalState = dayMaps !! 256
    -- mapM_ print $ take 19 dayMaps
    print finalState
    print $ sumFish finalState
