import Data.List (foldl')
import qualified Data.Array as Array

getNumWins :: (Int, Int, Int, Int, Int) -> (Int, Int)
getNumWins (turn, p1pos, p2pos, p1points, p2points) = f turn p1pos p2pos p1points p2points
    where possibleRolls = [a+b+c | a<-[1..3], b<-[1..3], c<-[1..3]]
          f turn p1pos p2pos p1points p2points
            | p1points >= 21 = (1, 0)
            | p2points >= 21 = (0, 1)
            | turn == 1 = foldl' (\(p1Wins, p2Wins) moveAmt ->
                let newPos = ((p1pos + moveAmt - 1) `mod` 10) + 1
                    (thisP1Wins, thisP2Wins) = fs Array.! (2, newPos, p2pos, p1points + newPos, p2points)
                in
                    (p1Wins + thisP1Wins, p2Wins + thisP2Wins))
                (0, 0) possibleRolls
            | otherwise = foldl' (\(p1Wins, p2Wins) moveAmt ->
                let newPos = ((p2pos + moveAmt - 1) `mod` 10) + 1
                    (thisP1Wins, thisP2Wins) = fs Array.! (1, p1pos, newPos, p1points, p2points + newPos)
                in
                    (p1Wins + thisP1Wins, p2Wins + thisP2Wins))
                (0, 0) possibleRolls

          bounds = ((1, 1, 1, 0, 0), (2, 10, 10, 40, 40))
          fs = Array.listArray bounds [f a b c d e | (a, b, c, d, e) <- Array.range bounds]

main :: IO ()
main = do
    let player1pos = 7
        player2pos = 6
        (totalP1Wins, totalP2Wins) = getNumWins (1, player1pos, player2pos, 0, 0)

    print totalP1Wins
    print totalP2Wins