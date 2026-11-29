package com.distantbytes.tictacterminal

class MnkGame (size: Int = 15, k: Int = 5) : Game(size, k) {
    override val board = MnkBoard(size, k)
    /* override val players = setOf(
        CurrentPlayer(),
        MnkBot(board, MnkBot.complexStrategies)
    ) */
    override val players: Set<Player>
    val difficulty: Difficulty
    init {
        difficulty = chooseDifficulty()
        println(getBundleString("hint.chosen") + " " + difficulty.string)
        players = setOf(
            CurrentPlayer() as Player,
            when (difficulty) {
                Difficulty.HARD -> MnkBot(
                    board,
                    MnkBot.complexStrategies.mapValues{ it.value * it.value },
                    10
                )
                Difficulty.MEDIUM -> MnkBot(
                    board,
                    run{
                        val algorithms = mutableMapOf<(Array<Square>, Piece, Int) -> List<Square>, Int>()
                        for ((eachAlgorithm, weight) in MnkBot.complexStrategies) { algorithms.put({ seq, target, k -> eachAlgorithm(seq, target, k).shuffled().take(1) }, weight * weight) }
                        algorithms
                    }
                )
                Difficulty.EASY -> MnkBot(
                    board,
                    MnkBot.complexStrategies.filterValues{ it > 2 },
                    0
                )
            } as Player
        )
    }
    enum class Difficulty(val string: String, val description: String) {
        HARD(getBundleString("game.hard"), getBundleString("game.hard.description")),
        MEDIUM(getBundleString("game.medium"), getBundleString("game.medium.description")),
        EASY(getBundleString("game.easy"), getBundleString("game.easy.description"))
    }
    private fun chooseDifficulty(): Difficulty {
        println(getBundleString("game.chooseDifficulty") + " [1, 2, 3] (" + getBundleString("prompt.default") + " 3)")
        for (textToPrint in arrayOf(
            arrayOf("3", Difficulty.HARD.string, Difficulty.HARD.description),
            arrayOf("2", Difficulty.MEDIUM.string, Difficulty.MEDIUM.description),
            arrayOf("1", Difficulty.EASY.string, Difficulty.EASY.description),
        )) {
            print("| " + textToPrint[0] + " |\t")
            print(textToPrint[1] + "\t\t")
            print(textToPrint[2] + "\n")
        }
        print(getBundleString("prompt.yourChoice") + "\t")
        when (readlnOrNull()?.trim()?:"") {
            "3" -> return Difficulty.HARD
            "2" -> return Difficulty.MEDIUM
            "1" -> return Difficulty.EASY
            else -> return Difficulty.HARD
        }
    }
}