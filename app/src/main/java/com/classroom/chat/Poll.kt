package com.classroom.chat

data class Poll(
    val id: String = java.util.UUID.randomUUID().toString(),
    val creatorName: String,
    val question: String,
    val options: List<String>,
    val votes: MutableMap<String, Int> = mutableMapOf(),
    val timestamp: Long = System.currentTimeMillis()
) {
    fun addVote(optionIndex: Int) {
        val option = options.getOrNull(optionIndex) ?: return
        votes[option] = (votes[option] ?: 0) + 1
    }

    fun getTotalVotes(): Int = votes.values.sum()

    fun getVotePercentage(option: String): Int {
        val total = getTotalVotes()
        if (total == 0) return 0
        val optionVotes = votes[option] ?: 0
        return ((optionVotes.toFloat() / total) * 100).toInt()
    }
}
