-- compile with -package PSQueue
import Data.Char (digitToInt)
import qualified Data.Array as Array
import qualified Data.Set as Set
import qualified Data.PSQueue as PQ
import Data.List (foldl')
import Debug.Trace

getRiskLevel :: Array.Array (Int, Int) Int -> (Int, Int) -> Int
getRiskLevel matrix point@(rLoc, cLoc) = if rawValue > 9 then rawValue - 9 else rawValue
    where (_, (lastR, lastC)) = Array.bounds matrix
          rowTile = rLoc `div` (lastR+1)
          colTile = cLoc `div` (lastC+1)
          rawValue = matrix Array.! (rLoc `mod` (lastR+1), cLoc `mod` (lastC+1)) + rowTile + colTile

neighbors :: (Int, Int) -> Set.Set (Int, Int) -> (Int, Int) -> [(Int, Int)]
neighbors (lastR, lastC) visited (currR, currC) = nodes
    where offsets = [(-1, 0), (1, 0), (0, -1), (0, 1)]
          adjNodes = map (\(dR, dC) -> (currR + dR, currC + dC)) offsets
          nodes = filter (\(nR, nC) -> nR >= 0 && nR <= (lastR+1)*5-1 && nC >= 0 && nC <= (lastC+1)*5-1 && not ((nR, nC) `Set.member` visited)) adjNodes

getNextNode :: PQ.PSQ (Int, Int) Int -> (Int, Int)
getNextNode pq = case PQ.findMin pq of
    Just binding -> PQ.key binding
    Nothing -> error "PQ is empty"

-- printCurrCosts :: Map.Map (Int, Int) Int -> Map.Map (Int, Int) Int
-- printCurrCosts = Map.filter (/= 0x3f3f3f3f)

pqLookup :: PQ.PSQ (Int, Int) Int -> (Int, Int) -> Int
pqLookup pq key = case key `PQ.lookup` pq of
            Just cost -> cost
            Nothing -> error (show key ++ " Not in PQ" ++ show pq)

dijkstra :: Array.Array (Int, Int) Int -> PQ.PSQ (Int, Int) Int -> Set.Set (Int, Int) -> (Int, Int) -> Int
dijkstra matrix currCosts visited currNode@(currR, currC)
    | (currR, currC) == ((lastR+1)*5-1, (lastC+1)*5-1) = currNodeCost
    | otherwise = dijkstra matrix newCurrCosts newVisited nextNode
    where (lastR, lastC) = snd (Array.bounds matrix)
          adjNodes = neighbors (lastR, lastC) visited currNode
          currNodeCost = pqLookup currCosts currNode
          newCurrCosts =
              foldl' (\acc x -> let oldCost = pqLookup currCosts x
                                    newCost = currNodeCost + getRiskLevel matrix x
                  in if newCost < oldCost then
                      PQ.adjust (const newCost) x acc
                    else acc) (PQ.deleteMin currCosts) adjNodes

          newVisited = Set.insert currNode visited
          nextNode = getNextNode newCurrCosts

main :: IO ()
main = do
    input <- getContents
    let inputNums = map (map digitToInt) (lines input)
        bounds@(_, (lastR, lastC)) = ((0, 0), (length inputNums - 1, (length . head $ inputNums) - 1))
        matrix = Array.listArray bounds (concat inputNums)
        initialCosts = PQ.adjust (const 0) (0, 0) $ PQ.fromList [(r, c) PQ.:-> 0x3f3f3f3f | r<-[0..(lastR+1)*5-1], c<-[0..(lastC+1)*5-1]]
        ans = dijkstra matrix initialCosts (Set.singleton (0, 0)) (0, 0)
    --     test = [show ([getRiskLevel matrix (r, c) | c <- [0 .. (lastC+1) * 5 - 1]]) |
    --        r <- [0 .. (lastR+1) * 5 - 1]]

    -- putStrLn $ unlines test
    print ans