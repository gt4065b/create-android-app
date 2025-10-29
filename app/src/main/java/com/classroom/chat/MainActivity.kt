package com.classroom.chat

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var messagesRecyclerView: RecyclerView
    private lateinit var messageInput: EditText
    private lateinit var sendButton: MaterialButton
    private lateinit var pollButton: MaterialButton
    private lateinit var quizButton: MaterialButton
    private lateinit var buttonBar: View

    private lateinit var chatAdapter: ChatAdapter
    private val polls = mutableListOf<Poll>()

    private var userName: String = ""
    private var isTeacher: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get user info from intent
        userName = intent.getStringExtra("USER_NAME") ?: "Anonymous"
        isTeacher = intent.getBooleanExtra("IS_TEACHER", false)

        // Set action bar title
        supportActionBar?.title = if (isTeacher) {
            "교실 채팅 - 선생님 ($userName)"
        } else {
            "교실 채팅 - 학생 ($userName)"
        }

        initViews()
        setupRecyclerView()
        setupClickListeners()

        // Show teacher buttons only for teachers
        buttonBar.visibility = if (isTeacher) View.VISIBLE else View.GONE

        // Add welcome message
        addSystemMessage("${userName}님이 입장하셨습니다.")
    }

    private fun initViews() {
        messagesRecyclerView = findViewById(R.id.messagesRecyclerView)
        messageInput = findViewById(R.id.messageInput)
        sendButton = findViewById(R.id.sendButton)
        pollButton = findViewById(R.id.pollButton)
        quizButton = findViewById(R.id.quizButton)
        buttonBar = findViewById(R.id.buttonBar)
    }

    private fun setupRecyclerView() {
        chatAdapter = ChatAdapter()
        messagesRecyclerView.apply {
            adapter = chatAdapter
            layoutManager = LinearLayoutManager(this@MainActivity).apply {
                stackFromEnd = true
            }
        }
    }

    private fun setupClickListeners() {
        sendButton.setOnClickListener {
            sendMessage()
        }

        messageInput.setOnEditorActionListener { _, _, _ ->
            sendMessage()
            true
        }

        pollButton.setOnClickListener {
            showCreatePollDialog()
        }

        quizButton.setOnClickListener {
            Toast.makeText(this, "퀴즈 기능은 곧 추가될 예정입니다!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun sendMessage() {
        val content = messageInput.text.toString().trim()
        if (content.isEmpty()) return

        val message = Message(
            senderName = userName,
            content = content,
            isTeacher = isTeacher
        )

        chatAdapter.addMessage(message)
        messageInput.text.clear()
        scrollToBottom()
    }

    private fun addSystemMessage(content: String) {
        val message = Message(
            senderName = "시스템",
            content = content,
            isTeacher = false
        )
        chatAdapter.addMessage(message)
        scrollToBottom()
    }

    private fun scrollToBottom() {
        messagesRecyclerView.scrollToPosition(chatAdapter.itemCount - 1)
    }

    private fun showCreatePollDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_create_poll, null)
        val questionInput = dialogView.findViewById<EditText>(R.id.pollQuestionInput)
        val option1Input = dialogView.findViewById<EditText>(R.id.option1Input)
        val option2Input = dialogView.findViewById<EditText>(R.id.option2Input)
        val option3Input = dialogView.findViewById<EditText>(R.id.option3Input)
        val option4Input = dialogView.findViewById<EditText>(R.id.option4Input)

        AlertDialog.Builder(this)
            .setTitle("투표 만들기")
            .setView(dialogView)
            .setPositiveButton("만들기") { _, _ ->
                val question = questionInput.text.toString().trim()
                val options = listOfNotNull(
                    option1Input.text.toString().trim().takeIf { it.isNotEmpty() },
                    option2Input.text.toString().trim().takeIf { it.isNotEmpty() },
                    option3Input.text.toString().trim().takeIf { it.isNotEmpty() },
                    option4Input.text.toString().trim().takeIf { it.isNotEmpty() }
                )

                if (question.isEmpty() || options.size < 2) {
                    Toast.makeText(this, "질문과 최소 2개의 옵션을 입력하세요", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                createPoll(question, options)
            }
            .setNegativeButton("취소", null)
            .show()
    }

    private fun createPoll(question: String, options: List<String>) {
        val poll = Poll(
            creatorName = userName,
            question = question,
            options = options
        )
        polls.add(poll)

        // Add poll as a system message with special formatting
        val pollMessage = buildString {
            append("📊 투표가 시작되었습니다!\n")
            append("질문: $question\n")
            append("옵션:\n")
            options.forEachIndexed { index, option ->
                append("${index + 1}. $option\n")
            }
        }
        addSystemMessage(pollMessage)

        // Show voting dialog to everyone
        showVotingDialog(poll)
    }

    private fun showVotingDialog(poll: Poll) {
        val options = poll.options.toTypedArray()
        var selectedOption = -1

        AlertDialog.Builder(this)
            .setTitle(poll.question)
            .setSingleChoiceItems(options, -1) { _, which ->
                selectedOption = which
            }
            .setPositiveButton("투표") { _, _ ->
                if (selectedOption != -1) {
                    poll.addVote(selectedOption)
                    Toast.makeText(this, "투표 완료!", Toast.LENGTH_SHORT).show()
                    showPollResults(poll)
                }
            }
            .setNegativeButton("취소", null)
            .show()
    }

    private fun showPollResults(poll: Poll) {
        val results = buildString {
            append("📊 투표 결과:\n")
            append("질문: ${poll.question}\n\n")
            poll.options.forEach { option ->
                val votes = poll.votes[option] ?: 0
                val percentage = poll.getVotePercentage(option)
                append("$option: $votes표 ($percentage%)\n")
            }
            append("\n총 ${poll.getTotalVotes()}명 참여")
        }
        addSystemMessage(results)
    }
}
