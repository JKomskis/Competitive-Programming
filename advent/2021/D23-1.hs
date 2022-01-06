import qualified Data.Array as Array
import qualified Data.PSQueue as PQ
import qualified Data.Set as Set
import Data.List (foldl')
import Debug.Trace (traceShow, trace)
import Data.Char (isAlpha)

-- data State = State{matrix :: Array.Array (Int, Int) Char, doneMoving :: Set.Set (Int, Int)}
--     deriving (Show, Eq, Ord)

type State = Array.Array (Int, Int) Char

getNext :: (Ord a, Ord b) => PQ.PSQ a b -> a
getNext pq = case PQ.findMin pq of
    Just binding -> PQ.key binding
    Nothing -> error "PQ is empty"

pqLookup :: (Ord a, Show a, Ord b, Show b) => PQ.PSQ a b -> a -> b
pqLookup pq key = case key `PQ.lookup` pq of
            Just cost -> cost
            Nothing -> error (show key ++ " Not in PQ" ++ show pq)

done :: Array.Array (Int, Int) Char -> Bool
done map = map Array.! (2,3) == 'A' && map Array.! (3,3) == 'A' &&
           map Array.! (2,5) == 'B' && map Array.! (3,5) == 'B' &&
           map Array.! (2,7) == 'C' && map Array.! (3,7) == 'C' &&
           map Array.! (2,9) == 'D' && map Array.! (3,9) == 'D'

charCost :: Char -> Int
charCost 'A' = 1
charCost 'B' = 10
charCost 'C' = 100
charCost 'D' = 1000
charCost  _  = 0x3f3f3f3f

isRoomLoc :: (Int, Int) -> Bool
isRoomLoc x = x `notElem` [(1, c) | c<-[1..11]]

moveLegal :: State -> (Int, Int) -> (Int, Int) -> Bool
moveLegal state start@(startR, startC) end@(endR, endC)
    | isRoomLoc start =
        all (\r -> state Array.! (r, nextC) == '.') [1..nextR]
        && all (\c -> state Array.! (1, c) == '.') [(min nextC endC)..(max nextC endC)]
    | otherwise =
        all (\r -> state Array.! (r, endC) == '.') [1..endR]
        && all (\c -> state Array.! (1, c) == '.') [(min nextC endC)..(max nextC endC)]
        && state Array.! (endR+1, endC) /= '.'
    where (nextR, nextC)
            | isRoomLoc start = (startR - 1, startC)
            | startC < endC = (startR, startC + 1)
            | otherwise = (startR, startC - 1)

getLegalMoves :: State -> (Int, Int) -> [(Int, Int)]
getLegalMoves state currLoc@(currR, currC)
    | isRoomLoc currLoc = filter (moveLegal state currLoc) legalHallwayLocs
    | state Array.! currLoc == 'A' = filter (moveLegal state currLoc) legalRoomALocs
    | state Array.! currLoc == 'B' = filter (moveLegal state currLoc) legalRoomBLocs
    | state Array.! currLoc == 'C' = filter (moveLegal state currLoc) legalRoomCLocs
    | state Array.! currLoc == 'D' = filter (moveLegal state currLoc) legalRoomDLocs
    | otherwise = error "getLegalMoves"
    where ((minR, minC), (maxR, maxC)) = Array.bounds state
          legalHallwayLocs = [(1,1), (1,2), (1,4), (1,6), (1,8), (1,10), (1,11)]
          legalRoomALocs = [(r, 3) | r<-[2..maxR-1]]
          legalRoomBLocs = [(r, 5) | r<-[2..maxR-1]]
          legalRoomCLocs = [(r, 7) | r<-[2..maxR-1]]
          legalRoomDLocs = [(r, 9) | r<-[2..maxR-1]]

getLegalNextStates :: State -> Set.Set State -> (Int, Int) -> [(State, Int)]
getLegalNextStates state visited currLoc@(currR, currC) = filter (\(x,_) -> not (x `Set.member` visited)) zipped
    where nextMoves = getLegalMoves state currLoc
          currChar = state Array.! currLoc
          nextStates = map (\loc -> state Array.// [(currLoc, '.'), (loc, currChar)]) nextMoves
          costs = map (\(r, c) -> charCost currChar * (abs (currR - r) + abs (currC - c))) nextMoves
          zipped = zip nextStates costs

neighbors :: State -> Set.Set State -> [(State, Int)]
neighbors state visited = concatMap (getLegalNextStates state visited) allLocs
    where roomALocs
            | state Array.! (3, 3) /= 'A' = [(2, 3), (3, 3)]
            | state Array.! (2, 3) /= 'A' = [(2, 3)]
            | otherwise = []
          roomBLocs
            | state Array.! (3, 5) /= 'B' = [(2, 5), (3, 5)]
            | state Array.! (2, 5) /= 'B' = [(2, 5)]
            | otherwise = []
          roomCLocs
            | state Array.! (3, 7) /= 'C' = [(2, 7), (3, 7)]
            | state Array.! (2, 7) /= 'C' = [(2, 7)]
            | otherwise = []
          roomDLocs
            | state Array.! (3, 9) /= 'D' = [(2, 9), (3, 9)]
            | state Array.! (2, 9) /= 'D' = [(2, 9)]
            | otherwise = []
          hallwayLocs = [(1, c) | c<-[1..11]]
          allLocs = filter (\x -> isAlpha (state Array.! x) ) (roomALocs ++ roomBLocs ++ roomCLocs ++ roomDLocs ++ hallwayLocs)

numCorrect :: State -> Int
numCorrect state = numAs + numBs + numCs + numDs
    where ((minR, minC), (maxR, maxC)) = Array.bounds state
          numAs = length $ filter (\x -> state Array.! x == 'A') [(r, 3) | r<-[2..maxR-1]]
          numBs = length $ filter (\x -> state Array.! x == 'B') [(r, 5) | r<-[2..maxR-1]]
          numCs = length $ filter (\x -> state Array.! x == 'C') [(r, 7) | r<-[2..maxR-1]]
          numDs = length $ filter (\x -> state Array.! x == 'D') [(r, 9) | r<-[2..maxR-1]]

dijkstra :: PQ.PSQ State (Int, Int) -> Set.Set State -> Int
dijkstra currCosts visited
    | done currNode = snd currNodeCost
    | otherwise = dijkstra newCurrCosts newVisited
    where currNode = getNext currCosts
          currNodeCost = pqLookup currCosts currNode
          adjStates = neighbors currNode visited
          newCurrCosts = --trace (printMap currNode ++ show currNodeCost)
                foldl' (\acc (state, addCost) ->
                let newCost = (numCorrect state, snd currNodeCost + addCost) in
                    PQ.insertWith min state newCost acc)
                (PQ.deleteMin currCosts) adjStates
          newVisited = Set.insert currNode visited

printMap :: Array.Array (Int, Int) Char -> String
printMap matrix = unlines [[matrix Array.! (r,c) | c<-[minC..maxC]] | r<-[minR..maxR]]
    where ((minR, minC), (maxR, maxC)) = Array.bounds matrix

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        map = Array.listArray ((0, 0), (length lns - 1, length (head lns) - 1)) (concat lns)
        ans = dijkstra (PQ.singleton map (numCorrect map, 0)) Set.empty

    print ans