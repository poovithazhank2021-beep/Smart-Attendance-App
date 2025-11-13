package com.example.smartattendanceapp;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class HistoryAdapter extends ArrayAdapter<AttendanceHistoryRecord> {

    public HistoryAdapter(Context context, List<AttendanceHistoryRecord> records) {
        super(context, 0, records);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        AttendanceHistoryRecord record = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        // Lookup view for data population
        TextView text1 = convertView.findViewById(android.R.id.text1);
        TextView text2 = convertView.findViewById(android.R.id.text2);

        // Populate the data into the template view
        text1.setText(record.getCourseName());

        // Set the status text and color
        if (record.getStatus()) {
            text2.setText("Present");
            text2.setTextColor(Color.parseColor("#008000")); // Green
        } else {
            text2.setText("Absent");
            text2.setTextColor(Color.RED);
        }

        // Return the completed view to render on screen
        return convertView;
    }
}