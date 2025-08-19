package com.example.rentroom.HomePage;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.rentroom.R;
import com.example.rentroom.model.Order;
import com.example.rentroom.model.Room;
import com.example.rentroom.model.ImageList;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class InfoRoomActivity extends AppCompatActivity {
    Order order;
    FirebaseDatabase database;
    String endPoint = "DataRentRoom/Room";
    String endPointOrder = "order";

    Room room;
    ArrayList<ImageList> ImageLists;
    FirebaseAuth auth;
    private ImageView imgRoom;
    private TextView tvMoney;
    TextView tvNameHotel;
    TextView descriptionText, tvMobile, nameUser, tvPTTT;
    TextView tvDay;
    ImageList ImageList;
    ImageView btnBack;

    Activity activity;

    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    private RecyclerView rcDetail;
    Button btnCancel;
    TextView tvDayStart, tvDayEnd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_room);
        setActivity(this);
        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();
        descriptionText = findViewById(R.id.descriptionText);
        tvNameHotel = findViewById(R.id.tvNameHotel);
        imgRoom = findViewById(R.id.imgRoom);
        tvMoney = findViewById(R.id.tvMoney);
        tvDay = findViewById(R.id.tvDay);
        tvMobile = findViewById(R.id.tvMobile);
        nameUser = findViewById(R.id.nameUser);
        rcDetail = findViewById(R.id.rcDetail);
        btnCancel = findViewById(R.id.btnCancel);
        tvPTTT = findViewById(R.id.tvPttt);

        tvDayStart = findViewById(R.id.tvTimeStart);
        tvDayEnd = findViewById(R.id.tvEndTime);


        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        order = (Order) getIntent().getSerializableExtra("detail");
        database.getReference().child(endPoint).child(order.getIdRoom()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    room = snapshot.getValue(Room.class);
                    if (room.getImgList() != null) {
                        ImageLists = room.getImgList();
                    }

                    Log.d("TAG", "onCreate: " + room.getImg());
                    if (room.getImg() != null) {
                        Glide.with(getActivity()).load(room.getImg()).into(imgRoom);
                    }

                    if (room.getNameHotel() != null) {
                        tvNameHotel.setText(room.getNameHotel());
                    }

                    if (room.getDescription() != null) {
                        descriptionText.setText(room.getDescription());
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        Log.d("TAG", "getUid: " + auth.getUid());

        database.getReference().child(endPointOrder).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    if (dataSnapshot.exists()) {
                        Order order = dataSnapshot.getValue(Order.class);
                        Log.d("TAG", "onDataChange: " + order.getStatus());
                        if (order.getIdUser().equalsIgnoreCase(auth.getUid())) {
                            tvMoney.setText(order.getTotal());
                            tvDay.setText(order.getDay());
                            tvMobile.setText(order.getMobile());
                            nameUser.setText(order.getNameUser());
                            tvPTTT.setText(order.getPttt());
                            tvDayStart.setText(order.getDayStart());
                            tvDayEnd.setText(order.getDayEnd());

                        }
                    }
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        if (ImageLists != null) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                @Override
                public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                    return new ViewHolder(getLayoutInflater().inflate(R.layout.list_item_image_room, parent, false));
                }

                @Override
                public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                    ViewHolder viewHolder = (ViewHolder) holder;
                    ImageList = ImageLists.get(position);
                    Glide.with(holder.itemView.getContext()).load(ImageList.getImg()).into(viewHolder.img);

                }

                @Override
                public int getItemCount() {
                    return ImageLists.size();
                }

                class ViewHolder extends RecyclerView.ViewHolder {
                    final ImageView img;

                    ViewHolder(android.view.View itemView) {
                        super(itemView);
                        img = itemView.findViewById(R.id.imgRoom);
                    }
                }
            };

            LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
            rcDetail.setLayoutManager(layoutManager);

            rcDetail.setAdapter(adapter);

        } else {
            rcDetail.setVisibility(View.GONE);
        }

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    if (isDateAfterToday(tvDayStart.getText().toString())) {
                        Map<String, Object> orderUpdate = new HashMap<>();
                        orderUpdate.put("status", 0);


                        database.getReference().child(endPointOrder).addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                    if (dataSnapshot.exists()) {
                                        Order order = dataSnapshot.getValue(Order.class);
                                        Log.d("TAG", "onDataChange: " + order.getStatus());
                                        if (order.getIdUser().equalsIgnoreCase(auth.getUid())) {
                                            database.getReference().child(endPointOrder).child(dataSnapshot.getKey()).updateChildren(orderUpdate).addOnCompleteListener(new OnCompleteListener<Void>() {
                                                @Override
                                                public void onComplete(@NonNull Task<Void> task) {
                                                    updateRoom();
                                                }
                                            });
                                        }
                                    }
                                }
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                    } else {
                        Toast.makeText(getActivity(), "Đã quá hạn để huỷ phòng", Toast.LENGTH_LONG).show();
                    }
                }


            }
        });
    }

    void updateRoom() {
        Map<String, Object> statusUpdate = new HashMap<>();
        statusUpdate.put("status", 1);
        database.getReference().child(endPoint).child(order.getIdRoom()).updateChildren(statusUpdate).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {
                    finish();
                }
            }
        });

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public static boolean isDateAfterToday(String dateStr) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            LocalDate inputDate = LocalDate.parse(dateStr, formatter);

            LocalDate currentDate = LocalDate.now();

            return inputDate.isAfter(currentDate);
        } catch (DateTimeParseException e) {
            System.err.println("Invalid date format: " + dateStr);
            return false;
        }
    }
}