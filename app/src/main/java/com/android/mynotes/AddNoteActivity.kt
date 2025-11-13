package com.android.mynotes

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val titleEditText = findViewById<EditText>(R.id.edit_text_title)
        val contentEditText = findViewById<EditText>(R.id.edit_text_content)
        val priorityRadioGroup = findViewById<RadioGroup>(R.id.radio_group_priority)
        val saveButton = findViewById<Button>(R.id.button_save)

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString()
            val content = contentEditText.text.toString()
            val selectedRadioButtonId = priorityRadioGroup.checkedRadioButtonId
            val priority = findViewById<RadioButton>(selectedRadioButtonId).text.toString()

            val note = Note(title, content, priority)
            NoteRepository.notes.add(note)

            finish()
        }
    }
}
