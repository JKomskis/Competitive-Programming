import Data.List (foldl')
data GameState = GameState {turn :: Int,
                            p1pos :: Int,
                            p2pos :: Int,
                            lastDiceRoll :: Int,
                            p1points :: Int,
                            p2points :: Int,
                            numRolls :: Int}
    deriving (Show, Eq, Ord)

rollDice :: GameState -> GameState
rollDice state
    | turn newState == 1 = newState{p1pos = ((p1pos newState + nextRoll - 1) `mod` 10) + 1}
    | otherwise = newState{p2pos = ((p2pos newState + nextRoll - 1) `mod` 10) + 1}
    where nextRoll = if lastDiceRoll state == 100 then 1 else lastDiceRoll state + 1
          newState = state{lastDiceRoll = nextRoll, numRolls = numRolls state + 1}
    -- state{lastDiceRoll = if lastRoll == 100 then 1 else lastRoll+1, numRolls = numRolls+1}

scorePoints :: GameState -> GameState
scorePoints state
    | turn state == 1 = state{turn = 2, p1points = p1points state + p1pos state}
    | otherwise = state{turn = 1, p2points = p2points state + p2pos state}

takeTurn :: GameState -> GameState
takeTurn state = stateAfterScore
    where stateAfterRolls = foldl' (\intState _ -> rollDice intState) state [1..3]
          stateAfterScore = scorePoints stateAfterRolls

main :: IO ()
main = do
    let player1pos = 7
        player2pos = 6
        initialState = GameState{turn = 1,
                                 p1pos = player1pos,
                                 p2pos = player2pos,
                                 lastDiceRoll = 100,
                                 p1points = 0,
                                 p2points = 0,
                                 numRolls = 0}
        turns = iterate takeTurn initialState
        endState = head $ dropWhile (\s -> p1points s < 1000 && p2points s < 1000) turns
    
    print endState
    print (min (p1points endState) (p2points endState) * numRolls endState)