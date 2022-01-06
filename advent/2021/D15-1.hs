import Data.Char (digitToInt)
import qualified Data.Array as Array
import qualified Data.Set as Set
import qualified Data.Map as Map
import Data.List (foldl')
import Debug.Trace

neighbors :: (Int, Int) -> Set.Set (Int, Int) -> (Int, Int) -> [(Int, Int)]
neighbors (lastR, lastC) visited (currR, currC) = nodes
    where offsets = [(-1, 0), (1, 0), (0, -1), (0, 1)]
          adjNodes = map (\(dR, dC) -> (currR + dR, currC + dC)) offsets
          nodes = filter (\(nR, nC) -> nR >= 0 && nR <= lastR && nC >= 0 && nC <= lastC && not ((nR, nC) `Set.member` visited)) adjNodes

getNextNode :: Map.Map (Int, Int) Int -> (Int, Int)
getNextNode = fst . Map.foldlWithKey' (\a@(_, nextNodeCost) currNode currNodeCost -> if nextNodeCost < currNodeCost then a else (currNode, currNodeCost)) ((0, 0), 0x3f3f3f3f)

printCurrCosts :: Map.Map (Int, Int) Int -> Map.Map (Int, Int) Int
printCurrCosts = Map.filter (/= 0x3f3f3f3f)

dijkstra :: Array.Array (Int, Int) Int -> Map.Map (Int, Int) Int -> Set.Set (Int, Int) -> (Int, Int) -> Int
dijkstra matrix currCosts visited currNode@(currR, currC)
    | (currR, currC) == (lastR, lastC) = currCosts Map.! currNode
    | otherwise = dijkstra matrix newCurrCosts newVisited nextNode
    where (lastR, lastC) = snd (Array.bounds matrix)
          adjNodes = neighbors (lastR, lastC) visited currNode
          currNodeCost = currCosts Map.! currNode
          newCurrCosts = Map.delete currNode $
              foldl' (\acc x -> let oldCost = currCosts Map.! x
                                    newCost = currNodeCost + matrix Array.! x
                  in Map.insert x (min oldCost newCost) acc ) currCosts adjNodes
          newVisited = Set.insert currNode visited
          nextNode = getNextNode newCurrCosts

main :: IO ()
main = do
    input <- getContents
    let inputNums = map (map digitToInt) (lines input)
        bounds@(_, (lastR, lastC)) = ((0, 0), (length inputNums - 1, (length . head $ inputNums) - 1))
        matrix = Array.listArray bounds (concat inputNums)
        initialCosts = Map.insert (0, 0) 0 $ Map.fromList [((r, c), 0x3f3f3f3f) | r<-[0..lastR], c<-[0..lastC]]
        ans = dijkstra matrix initialCosts (Set.singleton (0, 0)) (0, 0)

    print ans