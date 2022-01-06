import Data.List (foldl', sort)
data LineResult = Correct
                | Corrupt Char
                | Incomplete String
                | InvalidToken
    deriving (Show, Eq, Ord)

isOpenBracket :: Char -> Bool
isOpenBracket '(' = True
isOpenBracket '[' = True
isOpenBracket '{' = True
isOpenBracket '<' = True
isOpenBracket _ = False

matchingCloseBracket :: Char -> Char
matchingCloseBracket '(' = ')'
matchingCloseBracket '[' = ']'
matchingCloseBracket '{' = '}'
matchingCloseBracket '<' = '>'
matchingCloseBracket char = char

getLineResult :: String -> String -> LineResult
getLineResult [] [] = Correct
getLineResult [] stack@(head:rest) = Incomplete stack
getLineResult (nextToken:rest) [] = getLineResult rest [nextToken]
getLineResult (nextToken:restOfLine) stack@(head:restOfStack)
  | isOpenBracket nextToken = getLineResult restOfLine (nextToken:stack)
  | nextToken == matchingCloseBracket head = getLineResult restOfLine restOfStack
  | otherwise = Corrupt nextToken

getResultScore :: Char -> Int
getResultScore '(' = 1
getResultScore '[' = 2
getResultScore '{' = 3
getResultScore '<' = 4
getResultScore _ = 0

getIncompleteScore :: LineResult -> Int
getIncompleteScore (Incomplete chars) = foldl' (\acc x -> acc * 5 + getResultScore x) 0 chars
getIncompleteScore _ = -1

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        results = map (`getLineResult` "") lns
        scores = sort . filter (/= -1) . map getIncompleteScore $ results
        middleScore = scores !! (length scores `div` 2)

    -- print results
    print scores
    print middleScore