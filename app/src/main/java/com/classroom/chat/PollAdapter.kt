package com.classroom.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PollAdapter(
    private val onVoteClick: (Poll, Int) -> Unit
) : RecyclerView.Adapter<PollAdapter.PollViewHolder>() {

    private val polls = mutableListOf<Poll>()

    fun addPoll(poll: Poll) {
        polls.add(0, poll)
        notifyItemInserted(0)
    }

    fun updatePoll(pollId: String) {
        val index = polls.indexOfFirst { it.id == pollId }
        if (index != -1) {
            notifyItemChanged(index)
        }
    }

    fun getPolls(): List<Poll> = polls.toList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PollViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_poll, parent, false)
        return PollViewHolder(view, onVoteClick)
    }

    override fun onBindViewHolder(holder: PollViewHolder, position: Int) {
        holder.bind(polls[position])
    }

    override fun getItemCount(): Int = polls.size

    class PollViewHolder(
        itemView: View,
        private val onVoteClick: (Poll, Int) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {
        private val pollCreator: TextView = itemView.findViewById(R.id.pollCreator)
        private val pollQuestion: TextView = itemView.findViewById(R.id.pollQuestion)
        private val pollOptions: RadioGroup = itemView.findViewById(R.id.pollOptions)
        private val voteButton: Button = itemView.findViewById(R.id.voteButton)
        private val pollResults: TextView = itemView.findViewById(R.id.pollResults)

        fun bind(poll: Poll) {
            pollCreator.text = "${poll.creatorName} (선생님)"
            pollQuestion.text = poll.question

            // Clear existing options
            pollOptions.removeAllViews()

            // Add radio buttons for each option
            poll.options.forEachIndexed { index, option ->
                val radioButton = RadioButton(itemView.context).apply {
                    id = View.generateViewId()
                    text = option
                    textSize = 16f
                    setPadding(8, 8, 8, 8)
                }
                pollOptions.addView(radioButton)
            }

            // Handle vote button click
            voteButton.setOnClickListener {
                val selectedId = pollOptions.checkedRadioButtonId
                if (selectedId != -1) {
                    val selectedIndex = pollOptions.indexOfChild(
                        pollOptions.findViewById(selectedId)
                    )
                    onVoteClick(poll, selectedIndex)
                    showResults(poll)
                }
            }

            // Show results if there are votes
            if (poll.getTotalVotes() > 0) {
                showResults(poll)
            }
        }

        private fun showResults(poll: Poll) {
            val resultsText = buildString {
                append("투표 결과:\n")
                poll.options.forEach { option ->
                    val votes = poll.votes[option] ?: 0
                    val percentage = poll.getVotePercentage(option)
                    append("$option: $votes표 ($percentage%)\n")
                }
                append("\n총 ${poll.getTotalVotes()}명 참여")
            }
            pollResults.text = resultsText
            pollResults.visibility = View.VISIBLE
        }
    }
}
