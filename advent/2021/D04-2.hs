import Data.Text (splitOn, pack, unpack)
import Data.List ( foldl', find )
import Debug.Trace

parseLine :: String -> [(Int, Bool)]
parseLine line = map (\x -> (read x, False)) (words line) :: [(Int, Bool)]

parseBoard :: [String] -> [(Int, Bool)]
parseBoard board = concat $ map parseLine board

parseBoards :: [String] -> [[(Int, Bool)]]
parseBoards [] = []
parseBoards (_:l1:l2:l3:l4:l5:xs) = parseBoard [l1, l2, l3, l4, l5] : parseBoards xs

hasBingoRow :: [(Int, Bool)] -> Bool
hasBingoRow board = any (\row -> all (\x -> snd (board !! x)) row) rows
    where rows = [ [0..4], [5..9], [10..14], [15..19], [20..24] ]

hasBingoCol :: [(Int, Bool)] -> Bool
hasBingoCol board = any (\col -> all (\x -> snd (board !! x)) col) cols
    where cols = [ [0,5..24], [1,6..24], [2,7..24], [3,8..24], [4,9..24] ]

hasBingo :: [(Int, Bool)] -> Bool
hasBingo board = hasBingoRow board || hasBingoCol board

getLastWinningBoard :: [[(Int, Bool)]] -> [Int] -> (Int, [(Int, Bool)])
getLastWinningBoard boards [] = (0, [])
getLastWinningBoard boards (num:numbers) = case length losingBoards of
    0 -> (num, head newBoards)
    1 -> getLastWinningBoard [head losingBoards] numbers
    _  -> getLastWinningBoard newBoards numbers
    where newBoards = map (\x -> map(\(y, used) -> if y == num then (y, True) else (y, used)) x) boards
          losingBoards = filter (not . hasBingo) newBoards

main :: IO ()
main = do
    input <- getContents
    let numbersLine:boardLines = lines input
        numbers = map (read . unpack) (splitOn (pack ",") (pack numbersLine)) :: [Int]
        -- boardNums = map read $ words . concat $ boardLines :: [Int]
        boards = parseBoards boardLines
        (num, winningBoard) = getLastWinningBoard boards numbers
        unmarkedSum = foldl' (\acc x -> fst x + acc) 0 $ filter (not . snd) winningBoard
    print num
    print winningBoard
    print (num * unmarkedSum)