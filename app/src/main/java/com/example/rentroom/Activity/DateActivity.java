package com.example.rentroom.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.example.rentroom.Adapter.CalendarAdapter;
import com.example.rentroom.R;
import com.example.rentroom.model.DateRangePickerFragment;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DateActivity extends AppCompatActivity implements DateRangePickerFragment.OnDateRangeSelectedListener {

    Button select;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date);

        select = findViewById(R.id.btn);
        select.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar cd = Calendar.getInstance();
                Date hj = new Date();
                cd.setTime(hj);
                cd.add(Calendar.DATE, 0);
                DateRangePickerFragment rangePickerFragment = new DateRangePickerFragment();
                rangePickerFragment.initialize(DateActivity.this, true);
                rangePickerFragment.showPerido(true);
                rangePickerFragment.setMinDate(new Date(), new Date());
                rangePickerFragment.setStartDate((cd.get(Calendar.YEAR)), (cd.get(Calendar.MONTH)), (cd.get(Calendar.DAY_OF_MONTH)));
                rangePickerFragment.show(getSupportFragmentManager(), "MainActivity");
            }
        });

    }

    @Override
    public void onDateRangeSelected(int startDay, int startMonth, int startYear, int endDay, int endMonth, int endYear) {
        DateFormat df = DateFormat.getDateInstance(DateFormat.MEDIUM, Locale.getDefault());
        DateFormat tf = DateFormat.getTimeInstance(DateFormat.SHORT, Locale.getDefault()); // Định dạng giờ

        Calendar c = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c.set(startYear, startMonth, startDay);
        c2.set(endYear, endMonth, endDay);

        String dataStart = "Start " + df.format(c.getTime()) + "\n";
        String dataEnd = " End " + df.format(c2.getTime());

        Date firstDate = c.getTime();
        Date endDate = c2.getTime();

        long date;
        date = endDate.getTime() - firstDate.getTime();
        // Lấy giờ hiện tại
        Calendar now = Calendar.getInstance();

        // Làm tròn giờ hiện tại lên
        int minutes = now.get(Calendar.MINUTE);
        int roundedMinutes = ((minutes + 4) / 5) * 5; // Làm tròn lên đến bội số của 5 phút
        now.set(Calendar.MINUTE, roundedMinutes);
        now.set(Calendar.SECOND, 0);
        now.set(Calendar.MILLISECOND, 0);
        // Chuyển đổi giờ hiện tại thành chuỗi
        String currentTime = tf.format(now.getTime());

        Log.d("TAG", "onDateRangeSelected: " + dataStart + " dataEnd: " + dataEnd + "date: " + date / 1000 / 60 / 60 / 24);

    }
}