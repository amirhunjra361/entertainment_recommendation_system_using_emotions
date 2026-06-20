package com.app.fyp.entertainment_recommendation_system_using_emotions.History;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.app.fyp.entertainment_recommendation_system_using_emotions.R;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.AngryActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.DisgustActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.FearActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.Happy_vedio;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.NeutralActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.SadActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.SurpriseActivity;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DetectionHistoryActivity extends AppCompatActivity {
    private DetectionHistoryDatabase historyDatabase;
    private SimpleCursorAdapter adapter;
    private Cursor cursor;
    private ListView listView;
    private TextView emptyView;
    private PieChart moodChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detection_history);
        moodChart = findViewById(R.id.moodChart);
        listView = findViewById(R.id.historyListView);
        emptyView = findViewById(R.id.emptyView);
        historyDatabase = new DetectionHistoryDatabase(this);

        loadHistory();

        listView.setOnItemClickListener((parent, view, position, id) -> {
            cursor.moveToPosition(position);
            String label = cursor.getString(cursor.getColumnIndexOrThrow("label"));
            String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));

            Toast.makeText(this, "Emotion: " + label + "\nDate: " + date, Toast.LENGTH_SHORT).show();

            switch (label) {
                case "Angry":
                    startActivity(new Intent(this, AngryActivity.class));
                    break;
                case "Disgust":
                    startActivity(new Intent(this, DisgustActivity.class));
                    break;
                case "Fear":
                    startActivity(new Intent(this, FearActivity.class));
                    break;
                case "Happy":
                    startActivity(new Intent(this, Happy_vedio.class));
                    break;
                case "Neutral":
                    startActivity(new Intent(this, NeutralActivity.class));
                    break;
                case "Sad":
                    startActivity(new Intent(this, SadActivity.class));
                    break;
                case "Surprise":
                    startActivity(new Intent(this, SurpriseActivity.class));
                    break;
                default:
                    Toast.makeText(this, "No activity found for: " + label, Toast.LENGTH_SHORT).show();
                    break;
            }
        });


        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            new AlertDialog.Builder(DetectionHistoryActivity.this)
                    .setTitle("Delete this history item?")
                    .setMessage("Are you sure you want to delete this record?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        historyDatabase.deleteDetectionById(id);
                        loadHistory();
                        Toast.makeText(this, "Deleted successfully", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });
    }

    private void loadHistory() {
        cursor = historyDatabase.getAllDetections();

        if (cursor.getCount() == 0) {
            emptyView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
            moodChart.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            moodChart.setVisibility(View.VISIBLE);

            adapter = new SimpleCursorAdapter(
                    this,
                    R.layout.list_item_history,
                    cursor,
                    new String[]{"label", "date"},
                    new int[]{R.id.text1, R.id.text2},
                    0
            ) {
                @Override
                public void bindView(View view, Context context, Cursor cursor) {
                    super.bindView(view, context, cursor);
                    TextView emoji = view.findViewById(R.id.emojiIcon);
                    String label = cursor.getString(cursor.getColumnIndexOrThrow("label"));

                    // Map label to Emoji
                    switch (label) {
                        case "Happy": emoji.setText("😊"); break;
                        case "Neutral": emoji.setText("😐"); break;
                        case "Angry": emoji.setText("😠"); break;
                        case "Sad": emoji.setText("😢"); break;
                        case "Surprise": emoji.setText("😲"); break;
                        default: emoji.setText("😶");
                    }
                }
            };
            listView.setAdapter(adapter);
            setupChart(cursor);
        }
    }

    private void setupChart(Cursor cursor) {
        HashMap<String, Integer> counts = new HashMap<>();
        if (cursor.moveToFirst()) {
            do {
                String label = cursor.getString(cursor.getColumnIndexOrThrow("label"));
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    counts.put(label, counts.getOrDefault(label, 0) + 1);
                }
            } while (cursor.moveToNext());
        }

        ArrayList<PieEntry> entries = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            entries.add(new PieEntry(entry.getValue(), entry.getKey()));
        }

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(new int[]{Color.parseColor("#FFCC00"), Color.parseColor("#94A3B8"), Color.parseColor("#F44336"), Color.parseColor("#2196F3")});
        dataSet.setValueTextSize(12f);
        dataSet.setValueTextColor(Color.WHITE);

        PieData data = new PieData(dataSet);
        moodChart.setData(data);
        moodChart.getDescription().setEnabled(false);
        moodChart.setCenterText("Moods");
        moodChart.animateY(1000);
        moodChart.invalidate();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cursor != null) cursor.close();
    }
}
