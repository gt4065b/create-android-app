package com.classroom.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter : RecyclerView.Adapter<ChatAdapter.MessageViewHolder>() {

    private val messages = mutableListOf<Message>()

    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }

    fun getMessages(): List<Message> = messages.toList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(messages[position])
    }

    override fun getItemCount(): Int = messages.size

    class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val senderName: TextView = itemView.findViewById(R.id.senderName)
        private val messageText: TextView = itemView.findViewById(R.id.messageText)
        private val timestamp: TextView = itemView.findViewById(R.id.timestamp)
        private val messageCard: CardView = itemView.findViewById(R.id.messageCard)

        fun bind(message: Message) {
            senderName.text = message.senderName
            messageText.text = message.content
            timestamp.text = message.getFormattedTime()

            // Set color based on role
            val color = if (message.isTeacher) {
                itemView.context.getColor(R.color.teacher_color)
            } else {
                itemView.context.getColor(R.color.student_color)
            }
            senderName.setTextColor(color)

            // Set background based on role
            val bgColor = if (message.isTeacher) {
                itemView.context.getColor(R.color.message_received)
            } else {
                itemView.context.getColor(R.color.message_sent)
            }
            messageCard.setCardBackgroundColor(bgColor)
        }
    }
}
