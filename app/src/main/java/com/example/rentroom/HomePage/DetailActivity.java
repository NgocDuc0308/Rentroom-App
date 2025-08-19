package com.example.rentroom.HomePage;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.rentroom.Activity.DateActivity;
import com.example.rentroom.Activity.PaymentActivity;
import com.example.rentroom.Login.LoginActivity;
import com.example.rentroom.R;
import com.example.rentroom.model.DateRangePickerFragment;
import com.example.rentroom.model.Room;
import com.example.rentroom.model.User;
import com.example.rentroom.model.ImageList;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

public class DetailActivity extends AppCompatActivity implements DateRangePickerFragment.OnDateRangeSelectedListener {
    private ImageView imgRoom;
    private RecyclerView rcDetail;
    private TextView tvMoney;
    private TextView tvDienTich;
    private TextView tvPhongNgu;
    private TextView textView1;
    private TextView textView2;
    private TextView textView3;
    private TextView textView4;
    private TextView textView5;
    private TextView textView6;
    private TextView textView7;
    private TextView textView8;
    private Button btnOrder;
    TextView descriptionText;
    TextView tvNameHotel;
    ArrayList<ImageList> ImageLists;
    ImageView btnBack;

    ImageList ImageList;

    FirebaseAuth auth;
    Room room;

    String idRoom;

    FirebaseDatabase database;

    String endPoint = "DataRentRoom/Room";
    Activity activity;
    String role;

    @Override
    protected void onRestart() {
        super.onRestart();
        recreate();
    }

    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    Button btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        setActivity(this);
        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        btnDelete = findViewById(R.id.btnDelete);


        imgRoom = findViewById(R.id.imgRoom);
        rcDetail = findViewById(R.id.rcDetail);
        tvMoney = findViewById(R.id.tvMoney);
        tvDienTich = findViewById(R.id.tvDienTich);
        tvPhongNgu = findViewById(R.id.tvPN);
        textView1 = findViewById(R.id.textView1);
        textView2 = findViewById(R.id.textView2);
        textView3 = findViewById(R.id.textView3);
        textView4 = findViewById(R.id.textView4);
        textView5 = findViewById(R.id.textView5);
        textView6 = findViewById(R.id.textView6);
        textView7 = findViewById(R.id.textView7);
        textView8 = findViewById(R.id.textView8);
        btnOrder = findViewById(R.id.btnOrder);
        descriptionText = findViewById(R.id.descriptionText);
        tvNameHotel = findViewById(R.id.tvNameHotel);

        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish();
        });
        idRoom = getIntent().getStringExtra("detail");
        if (auth.getUid() != null) {
            database.getReference().child("user").child(Objects.requireNonNull(auth.getUid())).addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        User user = snapshot.getValue(User.class);
                        role = user.getRole();
                        if (user.getRole().equalsIgnoreCase("admin")) {
                            btnOrder.setText("Chỉnh sửa thông tin");
                            btnDelete.setVisibility(View.VISIBLE);
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });


        }
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                database.getReference().child(endPoint).child(idRoom).removeValue().addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        Toast.makeText(v.getContext(), "Đã xoá phòng", Toast.LENGTH_LONG).show();
                        finish();
                    }
                });
            }
        });

        database.getReference().child(endPoint).child(idRoom).addListenerForSingleValueEvent(new ValueEventListener() {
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
                    if (room.getMoney() != null) {
                        tvMoney.setText(room.getMoneyMonth());
                    }

                    if (room.getNameHotel() != null) {
                        tvNameHotel.setText(room.getNameHotel());
                    }
                    if (room.getDienTich() != null) {
                        tvDienTich.setText(room.getDienTich());
                    }
                    if (room.getPhongNgu() != null) {
                        tvPhongNgu.setText(room.getPhongNgu());
                    }
                    if (room.getDescription() != null) {
                        descriptionText.setText(room.getDescription());
                    }

                    if (room.getDetail() != null) {
                        if (room.getDetail().getInfo_1() != null) {
                            textView1.setText(room.getDetail().getInfo_1());
                        }
                        if (room.getDetail().getInfo_2() != null) {
                            textView2.setText(room.getDetail().getInfo_2());
                        }
                        if (room.getDetail().getInfo_3() != null) {
                            textView3.setText(room.getDetail().getInfo_3());
                        }
                        if (room.getDetail().getInfo_4() != null) {
                            textView4.setText(room.getDetail().getInfo_4());
                        }
                        if (room.getDetail().getInfo_5() != null) {
                            textView5.setText(room.getDetail().getInfo_5());
                        }
                        if (room.getDetail().getInfo_6() != null) {
                            textView6.setText(room.getDetail().getInfo_6());
                        }
                        if (room.getDetail().getInfo_7() != null) {
                            textView7.setText(room.getDetail().getInfo_7());
                        }
                        if (room.getDetail().getInfo_8() != null) {
                            textView8.setText(room.getDetail().getInfo_8());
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

        btnOrder.setOnClickListener(view -> {
            checkLoginAndOrder();
        });
    }

    void checkLoginAndOrder() {
        if (auth.getUid() == null) {
            Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.dialog_request_login);
            dialog.getWindow().setBackgroundDrawableResource(R.color.transparent);
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.show();

            AppCompatButton btnLogin = dialog.findViewById(R.id.btnLogin);
            btnLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(v.getContext(), LoginActivity.class));
                }
            });
        } else if (role.equalsIgnoreCase("admin")) {
            Intent intent = new Intent(this, Update.class);
            intent.putExtra("detail", idRoom);
            startActivity(intent);

        } else {
            selectDay();

        }
    }

    void selectDay() {
        Calendar cd = Calendar.getInstance();
        Date hj = new Date();
        cd.setTime(hj);
        cd.add(Calendar.DATE, 0);
        DateRangePickerFragment rangePickerFragment = new DateRangePickerFragment();
        rangePickerFragment.initialize(DetailActivity.this, true);
        rangePickerFragment.showPerido(true);
        rangePickerFragment.setMinDate(new Date(), new Date());
        rangePickerFragment.setStartDate((cd.get(Calendar.YEAR)), (cd.get(Calendar.MONTH)), (cd.get(Calendar.DAY_OF_MONTH)));
        rangePickerFragment.show(getSupportFragmentManager(), "MainActivity");
    }

    @Override
    public void onDateRangeSelected(int startDay, int startMonth, int startYear, int endDay, int endMonth, int endYear) {
        DateFormat df = DateFormat.getDateInstance(DateFormat.MEDIUM, Locale.getDefault());

        Calendar c = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c.set(startYear, startMonth, startDay);
        c2.set(endYear, endMonth, endDay);

        String dataStart = df.format(c.getTime()) + "\n";
        String dataEnd = df.format(c2.getTime());

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

        Date firstDate = c.getTime();
        Date endDate = c2.getTime();

        long date;
        date = endDate.getTime() - firstDate.getTime();


        Log.d("TAG", "onDateRangeSelected: " + dataStart + " dataEnd: " + dataEnd + "date: " + date / 1000 / 60 / 60 / 24 + " simple" +
                " " + simpleDateFormat.format(firstDate));
        Intent intent = new Intent(this, PaymentActivity.class);
        intent.putExtra("day", date / 1000 / 60 / 60 / 24);
        intent.putExtra("dayStart", simpleDateFormat.format(firstDate));
        intent.putExtra("dayEnd", simpleDateFormat.format(endDate));
        intent.putExtra("detail", room);
        startActivity(intent);

    }


}