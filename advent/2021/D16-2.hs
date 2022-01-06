{-# LANGUAGE RecordWildCards #-}
import Numeric (readHex)
import Data.Char (isHexDigit, ord)
import Debug.Trace (traceShow)
import Data.List(foldl')
import Text.Printf(printf)

data Packet = Literal {version :: Int, typeId :: Int, value :: Int, bitLength :: Int}
              | Operator {version :: Int, typeId :: Int, subpackets :: [Packet], bitLength :: Int}
    deriving (Show, Eq, Ord)

intToBinary :: Int -> String
intToBinary 0 = ""
intToBinary val = intToBinary (val `div` 2) ++ show (val `rem` 2)

hexToBinary :: String -> String
hexToBinary [] = ""
hexToBinary (head:rest) = paddedDigit ++ hexToBinary rest
    where thisDigit = case readHex [head] of
            (val,_):_ -> intToBinary val
            _ -> error "Bad digit " ++ [head]
          paddedDigit = replicate (4 - length thisDigit) '0' ++ thisDigit

binaryToInt :: String -> Int
binaryToInt = foldl' (\acc x -> 2*acc + (ord x - ord '0')) 0

parseLiteralValue :: String -> String
parseLiteralValue (typeBit:rest)
    | typeBit == '0' = thisValue
    | typeBit == '1' = thisValue ++ parseLiteralValue (drop 4 rest)
    where thisValue = take 4 rest
parseLiteralValue _ = ""

parseSubpacketsLength :: String -> Int -> [Packet]
parseSubpacketsLength input bitsLeft
    | bitsLeft == 0 = []
    | bitsLeft > 0 = nextPacket : parseSubpacketsLength (drop bitsRead input) (bitsLeft - bitsRead)
    | otherwise = error "Read too many bits"
    where nextPacket = parsePacket input
          bitsRead = bitLength nextPacket

parseSubpacketsNum :: String -> Int -> [Packet]
parseSubpacketsNum input numLeft
    | numLeft == 0 = []
    | otherwise = nextPacket : parseSubpacketsNum (drop bitsRead input) (numLeft - 1)
    where nextPacket = parsePacket input
          bitsRead = bitLength nextPacket

parsePacket :: String -> Packet
parsePacket (v1:v2:v3:'1':'0':'0':body) = Literal {version = version, typeId = 4, value = value, bitLength = len}
    where version = binaryToInt [v1,v2,v3]
          value = binaryToInt . parseLiteralValue $ body
          valueHex = printf "%x" value :: String
          len = 6 + length valueHex * 5
parsePacket (v1:v2:v3:t1:t2:t3:lenType:body)
    | lenType == '0' = let subPacketLength = binaryToInt $ take 15 body
                           restOfBody = drop 15 body
                           subpackets = parseSubpacketsLength restOfBody subPacketLength
                           totalLength = 22 + foldl' (+) 0 (map bitLength subpackets)
        in
            Operator {version = version, typeId = typeId, subpackets = subpackets, bitLength = totalLength}
    | lenType == '1' = let numSubpackets = binaryToInt $ take 11 body
                           restOfBody = drop 11 body
                           subpackets = parseSubpacketsNum restOfBody numSubpackets
                           totalLength = 18 + foldl' (+) 0 (map bitLength subpackets)
        in
            Operator {version = version, typeId = typeId, subpackets = subpackets, bitLength = totalLength}
    where version = binaryToInt [v1,v2,v3]
          typeId = binaryToInt [t1,t2,t3]
parsePacket input = error ("Bad input " ++ input)

evaluate :: Packet -> Int
evaluate Literal{..} = value
evaluate Operator{..}
    | typeId == 0 = foldl' (\acc x -> acc + evaluate x) 0 subpackets
    | typeId == 1 = foldl' (\acc x -> acc * evaluate x) 1 subpackets
    | typeId == 2 = foldl' (\acc x -> min acc (evaluate x)) 0x3f3f3f3f subpackets
    | typeId == 3 = foldl' (\acc x -> max acc (evaluate x)) 0 subpackets
    | typeId == 5 = if evaluate p1 > evaluate p2 then 1 else 0
    | typeId == 6 = if evaluate p1 < evaluate p2 then 1 else 0
    | typeId == 7 = if evaluate p1 == evaluate p2 then 1 else 0
    | otherwise = error ("Bad typeId " ++ show typeId)
    where (p1:p2:_) = take 2 subpackets

main :: IO ()
main = do
    input <- getContents
    let justHexNum = map (filter isHexDigit) $ lines input
        binaryNum = map hexToBinary justHexNum
        packet = map parsePacket binaryNum
        result = map evaluate packet
        strings = map (\(a, b, c) -> show a ++ "\n" ++ show b ++ "\n" ++ show c) (zip3 binaryNum packet result)

    mapM_ putStrLn strings