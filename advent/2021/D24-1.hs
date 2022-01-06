import Data.Char (digitToInt, intToDigit)
import Debug.Trace
type Block = [String]
data Registers = Registers{w :: Int, x :: Int, y :: Int, z :: Int, input :: [Int]}
    deriving (Show, Eq, Ord)

parseBlocks :: [String] -> [[String]]
parseBlocks [] = []
parseBlocks lines = block : parseBlocks rest
    where (block, rest) = splitAt 18 lines

simulate :: Block -> Registers -> Registers
simulate [] registers = registers
simulate (line:rest) registers = simulate rest newRegisters
    where op:arg1:_ = words line
          opFunc = case op of
              "add" -> (+)
              "mul" -> (*)
              "div" -> div
              "mod" -> mod
              "eql" -> (\a b -> if a == b then 1 else 0)
              _     -> error "opFunc"
          arg1Val = case arg1 of
              "w" -> w registers
              "x" -> x registers
              "y" -> y registers
              "z" -> z registers
              x   -> error ("arg1Val " ++ x)
          arg2Val = case words line !! 2 of
              "w" -> w registers
              "x" -> x registers
              "y" -> y registers
              "z" -> z registers
              num   -> read num
          newVal = case op of
              "inp" -> head $ input registers
              _ -> opFunc arg1Val arg2Val
          newRegisters = case (op, arg1) of
              ("inp", _) -> registers{w = newVal, input = tail $ input registers}
              (_, "w") -> registers{w = newVal}
              (_, "x") -> registers{x = newVal}
              (_, "y") -> registers{y = newVal}
              (_, "z") -> registers{z = newVal}
              x   -> error ("newRegisters " ++ show x)

-- verifySolution :: Block -> Registers -> Registers
-- verifySolution (nextLine:rest) registers = registers
--     where 

main :: IO ()
main = do
    input <- getContents
    let lns = lines input
        blocks = parseBlocks lns
        ans = simulate lns Registers{w=0, x=0, y=0, z=0, input=[1,3,6,2,1,1,1,1,4,8,1,3,1,5]}

    -- putStrLn $ unlines $ map unlines blocks
    print ans