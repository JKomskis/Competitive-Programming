-- Compile with the -package parsec flag
import Text.Parsec.Char
import Text.Parsec.String
import Text.Parsec.Combinator
import Text.Parsec.Prim
import Data.Char (digitToInt)
import Data.List (foldl')

data Node = Leaf Int | Pair Node Node
    deriving (Show, Eq, Ord)

data ExplodeState = ExplodeState {leftS :: Maybe Int, rightS :: Maybe Int}

parseInt :: Parser Node
parseInt = do
    number <- digitToInt <$> digit
    return (Leaf number)

parseNode :: Parser Node
parseNode = do
    char '['
    left <- parseInt <|> parseNode
    char ','
    right <- parseInt <|> parseNode
    char ']'
    return (Pair left right)

parseNodes :: Parser [Node]
parseNodes = many $ do
    node <- parseNode
    char '\n'
    return node

updateExplodeRight :: ExplodeState -> Node -> Node
updateExplodeRight ExplodeState{rightS = Nothing} node = node
updateExplodeRight ExplodeState{rightS = Just val} (Leaf oldVal) = Leaf (oldVal + val)
updateExplodeRight state (Pair left right) = Pair (updateExplodeRight state left) right

updateExplodeLeft :: ExplodeState -> Node -> Node
updateExplodeLeft ExplodeState{leftS = Nothing} node = node
updateExplodeLeft ExplodeState{leftS = Just val} (Leaf oldVal) = Leaf (oldVal + val)
updateExplodeLeft state (Pair left right) = Pair left (updateExplodeLeft state right)

doExplodeNode :: Int -> Node -> (Node, ExplodeState)
doExplodeNode depth node@(Leaf val) = (node, ExplodeState{leftS = Nothing, rightS = Nothing})
doExplodeNode 4 node@(Pair (Leaf left) (Leaf right)) = (Leaf 0, ExplodeState{leftS = Just left, rightS = Just right})
doExplodeNode depth node@(Pair left right) = ret
    where (newLeft, leftState) = doExplodeNode (depth+1) left
          (newRight, rightState) = doExplodeNode (depth+1) right
          ret = if newLeft /= left then -- explode occurred on left
            let newRight = updateExplodeRight leftState right
                in (Pair newLeft newRight, ExplodeState{leftS = leftS leftState, rightS = Nothing})
          else if newRight /= right then -- explode occured on right
            let newLeft = updateExplodeLeft rightState left
                in (Pair newLeft newRight, ExplodeState{leftS = Nothing, rightS = rightS rightState})
          else (node, ExplodeState{leftS = Nothing, rightS = Nothing})

explodeNode :: Node -> Node
explodeNode node = fst $ doExplodeNode 0 node

splitNode :: Node -> Node
splitNode node@(Leaf val)
    | val >= 10 = let half = fromIntegral val / fromIntegral 2 in
        (Pair (Leaf (floor half)) (Leaf (ceiling half)))
    | otherwise = node
splitNode node@(Pair left right) = ret
    where newLeft = splitNode left
          newRight = splitNode right
          ret = if newLeft /= left then
              (Pair newLeft right)
          else if newRight /= right then
              (Pair left newRight)
          else
              (Pair left right)

reduceNodeStep :: Node -> Node
reduceNodeStep node = ret
    where explodedNode = explodeNode node
          splittedNode = splitNode node
          ret = if explodedNode /= node then
              explodedNode
          else if splittedNode /= node then
              splittedNode
          else
              node

reduceNode :: Node -> Node
reduceNode node = reduced
    where steps = iterate (reduceNodeStep) node
          comparing = zip steps (tail steps)
          reduced = fst $ head $ dropWhile (\(bef, aft) -> bef /= aft) comparing

addNumbers :: Node -> Node -> Node
addNumbers a b = reducedNode
    where newNode = Pair a b
          reducedNode = reduceNode newNode

getMagnitude :: Node -> Int
getMagnitude (Leaf val) = val
getMagnitude (Pair left right) = 3 * (getMagnitude left) + 2 * (getMagnitude right)

main :: IO ()
main = do
    input <- getContents
    case parse parseNodes "" input of
        Left error -> print error
        Right nodes -> do
            print nodes
            let ans = foldl' (addNumbers) (head nodes) (tail nodes)
                mag = getMagnitude ans
            print ans
            print mag