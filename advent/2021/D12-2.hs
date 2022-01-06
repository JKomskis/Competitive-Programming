import qualified Data.Map as Map
import qualified Data.Set as Set
import Data.List (foldl', nub)
import Debug.Trace

makeGraph :: [(String, String)] -> Map.Map String (Set.Set String)
makeGraph entries = foldl' (\acc (src, dest) -> Map.adjust (Set.insert src) dest $
                                                Map.adjust (Set.insert dest) src acc) defaultMap entries
    where nodes = nub . uncurry (++) . unzip $ entries
          defaultMap = Map.fromList $ zip nodes (repeat Set.empty)

countPaths :: Map.Map String (Set.Set String) -> String -> Set.Set String -> String -> [String] -> Int
countPaths adjList "end" visited visitedTwice parents = 1
countPaths adjList currNode visited visitedTwice parents
    | Set.member currNode visited && (visitedTwice /= "" || currNode == "start") = 0
    | otherwise = foldl' (\acc x -> acc + countPaths adjList x newVisited newVisitedTwice newParents) 0 neighbors
    where neighbors = Set.toAscList $ adjList Map.! currNode
          newVisited = if head currNode `elem` ['a'..'z'] then Set.insert currNode visited else visited
          newVisitedTwice = if Set.member currNode visited && visitedTwice == "" && currNode /= "start" then currNode else visitedTwice
          newParents = currNode:parents

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        edges = map (\x -> let (src, _:dest) = break (== '-') x in (src, dest)) lns
        adjList = makeGraph edges
        numPaths = countPaths adjList "start" Set.empty "" []
    print adjList
    print numPaths