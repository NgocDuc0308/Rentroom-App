package com.example.rentroom.Adapter;

import android.content.Context;
import android.graphics.Color;
import android.icu.util.Calendar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentroom.R;

import java.util.List;

public class CalendarAdapter extends RecyclerView.Adapter<CalendarAdapter.DayViewHolder> {


    private final Context context;
    private final List<String> days;
    private int selectedStartPosition;
    private int selectedEndPosition;
    private boolean isOvernight = true; // Default is overnight
    private int currentDay; // Current day of the month

    public interface OnItemClickListener {
        void onItemClick(int position, String day);
    }

    private OnItemClickListener onItemClickListener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public CalendarAdapter(Context context, List<String> days) {
        this.context = context;
        this.days = days;

        // Get the current day of the month
        Calendar calendar = Calendar.getInstance();
        currentDay = calendar.get(Calendar.DAY_OF_MONTH);
        setDefaultSelection();

    }

    @NonNull
    @Override
    public DayViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.day_item, parent, false);
        return new DayViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DayViewHolder holder, int position) {
        String day = days.get(position);
        holder.tvDay.setText(day);
        // Get the numeric value of the day
        int dayNumber = Integer.parseInt(day);

        // Disable past days by changing their color to grey and making them not clickable
        if (dayNumber < currentDay) {
            holder.tvDay.setTextColor(Color.parseColor("#D3D3D3")); // Grey color
            holder.itemView.setClickable(false);
            holder.itemView.setEnabled(false);
        } else {
            holder.tvDay.setTextColor(Color.parseColor("#000000")); // Default color
            holder.itemView.setClickable(true);
            holder.itemView.setEnabled(true);

            // Highlight selected days
            if (isOvernight) {
                // Overnight mode: highlight only start and next day
                if (selectedStartPosition == position || selectedEndPosition == position) {
                    holder.tvDay.setBackgroundColor(Color.parseColor("#FFCC00")); // Highlight color
                    holder.tvDay.setTextColor(Color.parseColor("#FFFFFF")); // Selected text color
                } else {
                    holder.tvDay.setBackgroundColor(Color.TRANSPARENT);
                    holder.tvDay.setTextColor(Color.parseColor("#000000"));
                }
            } else {
                // By date mode: highlight range between start and end
                if (position >= selectedStartPosition && position <= selectedEndPosition && selectedStartPosition != -1) {
                    holder.tvDay.setBackgroundColor(Color.parseColor("#FFCC00")); // Highlight color
                    holder.tvDay.setTextColor(Color.parseColor("#FFFFFF")); // Selected text color
                } else {
                    holder.tvDay.setBackgroundColor(Color.TRANSPARENT);
                    holder.tvDay.setTextColor(Color.parseColor("#000000"));
                }
            }

            // Handle click events for each day
            holder.itemView.setOnClickListener(v -> {
                if (isOvernight) {
                    // Overnight stay: select current day and next day
                    selectedStartPosition = holder.getAdapterPosition();
                    selectedEndPosition = selectedStartPosition + 1; // Next day
                } else {
                    // By date mode: select start and end dates
                    if (selectedStartPosition == -1) {
                        // Select the first date
                        selectedStartPosition = holder.getAdapterPosition();
                        selectedEndPosition = -1; // Reset end position
                    } else if (selectedEndPosition == -1) {
                        // Select the end date
                        int newPosition = holder.getAdapterPosition();
                        if (newPosition > selectedStartPosition) {
                            selectedEndPosition = newPosition;
                        } else {
                            selectedStartPosition = newPosition;
                            selectedEndPosition = -1;
                        }
                    } else {
                        // If both dates are selected, reset
                        selectedStartPosition = holder.getAdapterPosition();
                        selectedEndPosition = -1;
                    }
                }
                notifyDataSetChanged();
            });
        }
    }

    public void setOvernight(boolean overnight) {
        isOvernight = overnight;
        setDefaultSelection();
        notifyDataSetChanged();
    }
    @Override
    public int getItemCount() {
        return days.size();
    }
    private void setDefaultSelection() {
        selectedStartPosition = currentDay - 1; // Current day
        selectedEndPosition = isOvernight ? selectedStartPosition + 1 : -1; // Next day for overnight
    }

    public static class DayViewHolder extends RecyclerView.ViewHolder {
        TextView tvDay;

        public DayViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDay = itemView.findViewById(R.id.tvDay);
        }
    }
}