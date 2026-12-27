package com.example.mynotes;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class MainActivity extends Activity {

    private EditText etTitle, etContent;
    private Button btnSave;
    private LinearLayout containerNotes;
    private List<Note> notesList;
    private String selectedColor = "#3F51B5";
    private long editingId = -1;

    private View viewColor1, viewColor2, viewColor3, viewColor4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = (EditText) findViewById(R.id.etTitle);
        etContent = (EditText) findViewById(R.id.etContent);
        btnSave = (Button) findViewById(R.id.btnSave);
        containerNotes = (LinearLayout) findViewById(R.id.containerNotes);

        viewColor1 = findViewById(R.id.color1);
        viewColor2 = findViewById(R.id.color2);
        viewColor3 = findViewById(R.id.color3);
        viewColor4 = findViewById(R.id.color4);

        setupColorSelection();

        notesList = DataStore.loadNotes(this);
        renderNotes();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = etTitle.getText().toString().trim();
                String content = etContent.getText().toString().trim();

                if (title.isEmpty() && content.isEmpty()) {
                    Toast.makeText(MainActivity.this, "يرجى كتابة عنوان أو محتوى للملاحظة", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (editingId != -1) {
                    for (int i = 0; i < notesList.size(); i++) {
                        if (notesList.get(i).id == editingId) {
                            notesList.get(i).title = title;
                            notesList.get(i).content = content;
                            notesList.get(i).color = selectedColor;
                            break;
                        }
                    }
                    editingId = -1;
                } else {
                    long id = System.currentTimeMillis();
                    notesList.add(0, new Note(id, title, content, selectedColor));
                }

                DataStore.saveNotes(MainActivity.this, notesList);
                etTitle.setText("");
                etContent.setText("");
                renderNotes();
            }
        });
    }

    private void setupColorSelection() {
        final View[] colorViews = new View[]{viewColor1, viewColor2, viewColor3, viewColor4};
        final String[] hexCodes = new String[]{"#3F51B5", "#4CAF50", "#FF9800", "#E91E63"};

        for (int i = 0; i < colorViews.length; i++) {
            final int index = i;
            colorViews[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedColor = hexCodes[index];
                    for (int j = 0; j < colorViews.length; j++) {
                        if (j == index) {
                            colorViews[j].setScaleX(1.2f);
                            colorViews[j].setScaleY(1.2f);
                        } else {
                            colorViews[j].setScaleX(1.0f);
                            colorViews[j].setScaleY(1.0f);
                        }
                    }
                }
            });
        }
    }

    private void renderNotes() {
        containerNotes.removeAllViews();
        if (notesList.isEmpty()) {
            TextView emptyTv = new TextView(this);
            emptyTv.setText(R.string.empty_notes);
            emptyTv.setGravity(android.view.Gravity.CENTER);
            emptyTv.setTextColor(Color.GRAY);
            emptyTv.setPadding(0, 32, 0, 0);
            containerNotes.addView(emptyTv);
            return;
        }

        for (int i = 0; i < notesList.size(); i++) {
            final Note note = notesList.get(i);

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 12);
            card.setLayoutParams(params);
            card.setPadding(16, 16, 16, 16);
            card.setBackgroundColor(Color.WHITE);

            try {
                card.setBackgroundColor(Color.WHITE);
            } catch (Exception e) {}

            TextView tvTitle = new TextView(this);
            tvTitle.setText(note.title);
            tvTitle.setTextSize(16);
            tvTitle.setTextColor(Color.BLACK);
            tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView tvContent = new TextView(this);
            tvContent.setText(note.content);
            tvContent.setTextSize(14);
            tvContent.setTextColor(Color.DKGRAY);
            tvContent.setPadding(0, 4, 0, 8);

            LinearLayout actionsLayout = new LinearLayout(this);
            actionsLayout.setOrientation(LinearLayout.HORIZONTAL);
            actionsLayout.setGravity(android.view.Gravity.END);

            Button btnEdit = new Button(this);
            btnEdit.setText(R.string.edit);
            btnEdit.setTextSize(12);
            btnEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    etTitle.setText(note.title);
                    etContent.setText(note.content);
                    editingId = note.id;
                    selectedColor = note.color;
                }
            });

            Button btnDelete = new Button(this);
            btnDelete.setText(R.string.delete);
            btnDelete.setTextSize(12);
            btnDelete.setTextColor(Color.RED);
            btnDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    notesList.remove(note);
                    DataStore.saveNotes(MainActivity.this, notesList);
                    renderNotes();
                }
            });

            actionsLayout.addView(btnEdit);
            actionsLayout.addView(btnDelete);

            card.addView(tvTitle);
            card.addView(tvContent);
            card.addView(actionsLayout);

            containerNotes.addView(card);
        }
    }
}