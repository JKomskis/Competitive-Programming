-- Compile with the -package parsec flag
import Text.Parsec.Char
import Text.Parsec.String
import Text.Parsec.Combinator
import Text.Parsec.Prim
import qualified Data.Set as Set
import Data.List (foldl')

data Fold = YFold Int | XFold Int
    deriving (Eq, Show)

parseDots :: Parser [(Int, Int)]
parseDots = many $ do
    x <- read <$> many1 digit
    char ','
    y <- read <$> many1 digit
    char '\n'
    return (x, y)

parseFolds :: Parser [Fold]
parseFolds = many $ do
    string "fold along "
    dir <- letter
    char '='
    loc <- read <$> many1 digit
    char '\n'
    if dir == 'x' then return (XFold loc)
        else return (YFold loc)

parseInput :: Parser ([(Int, Int)], [Fold])
parseInput = do
    dots <- parseDots
    char '\n'
    folds <- parseFolds
    return (dots, folds)

foldPaper :: Set.Set (Int, Int) -> Fold -> Set.Set (Int, Int)
foldPaper dots (YFold foldRow) = finalPaper
    where (beforeFold, afterFold) = Set.partition (\(col, row) -> row < foldRow) dots
          finalPaper = Set.foldl' (\acc (col, row) -> Set.insert (col, foldRow - (row - foldRow)) acc) beforeFold afterFold
foldPaper dots (XFold foldCol) = finalPaper
    where (beforeFold, afterFold) = Set.partition (\(col, row) -> col < foldCol) dots
          finalPaper = Set.foldl' (\acc (col, row) -> Set.insert (foldCol - (col - foldCol), row) acc) beforeFold afterFold

printPaper :: Set.Set (Int, Int) -> String
printPaper dots = unlines matrix
    where lastCol = maximum . map fst . Set.toList $ dots
          lastRow = maximum . map snd . Set.toList $ dots
          matrix = [ [char | col<-[0..lastCol], let char = if (col, row) `Set.member` dots then '#' else '.'] | row<-[0..lastRow] ]

main :: IO ()
main = do
    input <- getContents
    case parse parseInput "" input of
      Left error -> print error
      Right (dotsList, folds) -> do
          putStrLn (printPaper afterFolds)
        where dots = Set.fromList dotsList
              afterFolds = foldl' foldPaper dots folds

    return ()