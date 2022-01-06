data LineResult = Correct
                | Corrupt Char
                | Incomplete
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
getLineResult [] (head:rest) = Incomplete
getLineResult line@(nextToken:rest) [] = getLineResult rest [nextToken]
getLineResult line@(nextToken:restOfLine) stack@(head:restOfStack)
  | isOpenBracket nextToken = getLineResult restOfLine (nextToken:stack)
  | nextToken == matchingCloseBracket head = getLineResult restOfLine restOfStack
  | otherwise = Corrupt nextToken

getResultScore :: LineResult -> Int
getResultScore (Corrupt ')') = 3
getResultScore (Corrupt ']') = 57
getResultScore (Corrupt '}') = 1197
getResultScore (Corrupt '>') = 25137
getResultScore _ = 0

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        results = map (`getLineResult` "") lns
        ans = sum . map getResultScore $ results

    print results
    print ans