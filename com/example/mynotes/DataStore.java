package com.example.mynotes;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static final String PREF_NAME = "MyNotesPrefs";
    private static final String KEY_COUNT = "note_count";

    public static List<Note> loadNotes(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        int count = prefs.getInt(KEY_COUNT, 0);
        List<Note> list = new ArrayList<Note>();
        for (int i = 0; i < count; i++) {
            long id = prefs.getLong("note_id_" + i, 0);
            String title = prefs.getString("note_title_" + i, "");
            String content = prefs.getString("note_content_" + i, "");
            String color = prefs.getString("note_color_" + i, "#3F51B5");
            list.add(new Note(id, title, content, color));
        }
        return list;
    }

    public static void saveNotes(Context context, List<Note> notes) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.putInt(KEY_COUNT, notes.size());
        for (int i = 0; i < notes.size(); i++) {
            Note n = notes.get(i);
            editor.putLong("note_id_" + i, n.id);
            editor.putString("note_title_" + i, n.title);
            editor.putString("note_content_" + i, n.content);
            editor.putString("note_color_" + i, n.color);
        }
        editor.commit();
    }
}