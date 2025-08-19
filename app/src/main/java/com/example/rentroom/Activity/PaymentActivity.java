package com.example.rentroom.Activity;


import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.rentroom.Adapter.RewardAdapter;
import com.example.rentroom.HomePage.MainActivity;
import com.example.rentroom.R;
import com.example.rentroom.model.Order;
import com.example.rentroom.model.Rewards;
import com.example.rentroom.model.Room;
import com.example.rentroom.model.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PaymentActivity extends AppCompatActivity implements RewardAdapter.onClickReward {


    ImageView imgRoom, imgPayment;
    TextView tvNameHotel, btnPay;
    TextView descriptionText, tvNameUser, tvMobile, tvChoose;
    FirebaseAuth firebaseAuth;

    FirebaseDatabase firebaseDatabase;
    FrameLayout btnBack;

    DatabaseReference databaseReference;
    RelativeLayout rlChoosePayment;
    private RecyclerView recyclerViewRewards;
    private RewardAdapter rewardAdapter;
    private List<Rewards> rewardList;
    FirebaseDatabase fDatabase;
    Boolean hasPayment = false;
    User user;
    Integer type, typeRoom;
    ProgressDialog dialog;
    String idRoom;
    TextView tvMoneyRoom, tvMaGiamGia, tvEdit;
    TextView tvDay;
    /// thanh toan theo ngay
    RelativeLayout tvChooseMaGiamGia;
    Dialog dialog1;
    String idMaGiamGia;
    Boolean discount = false;
    String discountText = "0";
    long day;
    String dayStart, dayEnd;
    TextView tvDayStart, tvDayEnd;
    TextView tvTotalMoney;
    Room room;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);
        tvMoneyRoom = findViewById(R.id.tvMoneyRoom);
        tvMaGiamGia = findViewById(R.id.tvMaGiamGia);
        tvDayStart = findViewById(R.id.tvTimeStart);
        tvDayEnd = findViewById(R.id.tvEndTime);


        firebaseAuth = FirebaseAuth.getInstance();
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(view -> finish());
        firebaseDatabase = FirebaseDatabase.getInstance();
        tvNameUser = findViewById(R.id.nameUser);
        tvMobile = findViewById(R.id.tvMobile);
        imgRoom = findViewById(R.id.imgRoom);
        descriptionText = findViewById(R.id.descriptionText);
        tvNameHotel = findViewById(R.id.tvNameHotel);
        rlChoosePayment = findViewById(R.id.rlChoosePayment);
        tvChoose = findViewById(R.id.tvChoose);
        imgPayment = findViewById(R.id.imgPayment);
        btnPay = findViewById(R.id.btnPay);
        tvEdit = findViewById(R.id.tvEdit);
        tvChooseMaGiamGia = findViewById(R.id.tvChooseMaGiamGia);
        tvDay = findViewById(R.id.tvDay);
        tvTotalMoney = findViewById(R.id.tvTotalMoney);

        day = getIntent().getLongExtra("day", 1);
        tvDay.setText(String.valueOf(day));

        dayStart = getIntent().getStringExtra("dayStart");
        dayEnd = getIntent().getStringExtra("dayEnd");
        tvDayStart.setText(dayStart);
        tvDayEnd.setText(dayEnd);

        room = (Room) getIntent().getSerializableExtra("detail");
        if (room == null) return;
        type = room.getType();
        typeRoom = room.getTypeRoom();
        idRoom = room.getIdRoom();

        tvMoneyRoom.setText(room.getMoney());
        tvTotalMoney.setText(formatCurrency(calculateTotalAmount(tvMaGiamGia.getText().toString(), String.valueOf(day), room.getMoney())));


        if (room.getImg() != null) {
            Glide.with(this).load(room.getImg()).into(imgRoom);
        }
        if (room.getNameHotel() != null) {
            tvNameHotel.setText(room.getNameHotel());
        }
        if (room.getDescription() != null) {
            descriptionText.setText(room.getDescription());
        }
        String idUser = firebaseAuth.getUid();

        firebaseDatabase.getReference().child("user").child(idUser).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    user = snapshot.getValue(User.class);
                    if (user == null) return;
                    if (user.getReward() != null) {
                        tvMobile.setText(user.getMobile());
                        tvNameUser.setText(user.getName());

                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        rlChoosePayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BottomSheetDialog bottomSheetView = new BottomSheetDialog(view.getContext(), R.style.BottomSheetDialogTheme);
                bottomSheetView.setContentView(R.layout.layout_payment_method);
                bottomSheetView.show();
                RelativeLayout rlMomo = bottomSheetView.findViewById(R.id.rlMomo);
                RelativeLayout rlZalo = bottomSheetView.findViewById(R.id.rlZalo);
                RelativeLayout rlCredit = bottomSheetView.findViewById(R.id.rlCredit);
                RelativeLayout rlATM = bottomSheetView.findViewById(R.id.rlATM);

                rlMomo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        bottomSheetView.dismiss();
                        imgPayment.setImageResource(R.drawable.ic_momo_off);
                        tvChoose.setText("Ví MoMo");
                        hasPayment = true;
                    }
                });
                rlZalo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        bottomSheetView.dismiss();
                        imgPayment.setImageResource(R.drawable.ic_zalo_pay);
                        tvChoose.setText("Ví ZaloPay");
                        hasPayment = true;
                    }
                });
                rlATM.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        bottomSheetView.dismiss();
                        imgPayment.setImageResource(R.drawable.ic_atm_on);
                        tvChoose.setText("Thẻ ATM");
                        hasPayment = true;
                    }
                });
                rlCredit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        bottomSheetView.dismiss();
                        imgPayment.setImageResource(R.drawable.ic_credit_on);
                        tvChoose.setText("Thẻ Credit");
                        hasPayment = true;
                    }
                });

            }
        });


        btnPay.setOnClickListener(view -> {

            if (hasPayment) {
                discountText = tvMaGiamGia.getText().toString();
                String dayText = tvDay.getText().toString();
                String moneyRoomText = room.getMoney();
                int money = calculateTotalAmount(discountText, dayText, moneyRoomText);
                dialog = new ProgressDialog(this, R.style.CustomProgressDialog);
                dialog.show();
                Order order = new Order();
                order.setNameHotel(room.getNameHotel());
                order.setDescription(room.getDescription());
                order.setImg(room.getImg());
                order.setNameUser(user.getName());
                order.setMobile(user.getMobile());
                order.setTotal(formatCurrency(money));
                order.setIdUser(idUser);
                order.setIdRoom(room.getIdRoom());
                order.setDay(dayText);
                order.setStatus(1);
                order.setPttt(tvChoose.getText().toString());
                order.setDayStart(dayStart);
                order.setDayEnd(dayEnd);


                String key = firebaseDatabase.getReference().child("order").push().getKey();
                databaseReference = firebaseDatabase.getReference().child("order").child(key);

                databaseReference.setValue(order, new DatabaseReference.CompletionListener() {
                    @Override
                    public void onComplete(@Nullable DatabaseError error, @NonNull DatabaseReference ref) {
                        updateValue();

                    }
                });
            } else {
                Toast.makeText(view.getContext(), "Vui lòng chọn phương thức thanh toán", Toast.LENGTH_LONG).show();

            }

        });


        tvEdit.setOnClickListener(v -> {
            BottomSheetDialog bottomSheetView = new BottomSheetDialog(v.getContext(), R.style.BottomSheetDialogTheme);
            bottomSheetView.setContentView(R.layout.edit_info_payment);
            bottomSheetView.show();

            TextInputEditText tvUserName = bottomSheetView.findViewById(R.id.tvUserName);
            TextInputEditText tvSdt = bottomSheetView.findViewById(R.id.tvSDT);
            AppCompatButton btnSave = bottomSheetView.findViewById(R.id.btnSave);


            tvUserName.setText(user.getName());
            tvSdt.setText(user.getMobile());
            btnSave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tvMobile.setText(tvSdt.getText().toString());
                    tvNameUser.setText(tvUserName.getText().toString());
                    bottomSheetView.dismiss();
                }
            });


        });

        tvChooseMaGiamGia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog1 = new Dialog(v.getContext());
                dialog1.setContentView(R.layout.activity_reward);
                dialog1.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                rewardList = new ArrayList<>();
                recyclerViewRewards = dialog1.findViewById(R.id.recyclerViewRewards);
                recyclerViewRewards.setLayoutManager(new LinearLayoutManager(PaymentActivity.this));
                fDatabase = FirebaseDatabase.getInstance();
                databaseReference = fDatabase.getReference();

                Query qSpecial = databaseReference.child("Reward");
                qSpecial.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        rewardList.clear();
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            Rewards room = dataSnapshot.getValue(Rewards.class);
                            if (room.getStatus() != null && room.getStatus() == 1) {
                                rewardList.add(room);
                            }
                        }

                        rewardAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.d("TAG", "onCancelled: " + error.getMessage());
                    }
                });

                rewardAdapter = new RewardAdapter(rewardList, PaymentActivity.this);
                recyclerViewRewards.setAdapter(rewardAdapter);

                dialog1.show();


            }
        });

    }


    String endPoint = "DataRentRoom/Room";


    void updateValue() {
        Map<String, Object> statusUpdate = new HashMap<>();
        statusUpdate.put("status", 0);
        firebaseDatabase.getReference().child(endPoint).child(idRoom).updateChildren(statusUpdate).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {
                    if (discount) {
                        updateReward();
                    } else {
                        dialog.dismiss();
                        Toast.makeText(PaymentActivity.this, "Thanh toán thành công, vui lòng kiểm tra đơn hàng", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(PaymentActivity.this, MainActivity.class));
                    }
                }
            }
        });

    }

    public static String extractNumbers(String text) {
        Pattern pattern = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group();
        }

        return "0";
    }

    public static String formatCurrency(int amount) {
        NumberFormat numberFormat = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
        String formattedAmount = numberFormat.format(amount);

        return formattedAmount + "đ";
    }

    public int calculateTotalAmount(String discountText, String dayText, String moneyRoomText) {
        float numberDiscount = Float.parseFloat(extractNumbers(discountText));
        int day = Integer.parseInt(extractNumbers(dayText));
        float moneyRoom = Float.parseFloat(extractW(moneyRoomText));

        float totalMoney = moneyRoom * day;

        float discountAmount;
        float totalAmount;
        discountAmount = totalMoney * (numberDiscount / 100);


        if (discount) {
            totalAmount = totalMoney - discountAmount;
        } else {
            totalAmount = totalMoney;
        }

        return (int) totalAmount;
    }

    public static String extractW(String text) {
        text = text.replaceAll("\\D", "");
        return text;
    }

    @Override
    public void onRewardClick(Rewards reward) {
        discount = true;
        tvMaGiamGia.setText(reward.getDiscount());
        tvMaGiamGia.setVisibility(View.VISIBLE);
        idMaGiamGia = reward.getIdReward();
        dialog1.dismiss();
        tvTotalMoney.setText(formatCurrency(calculateTotalAmount(tvMaGiamGia.getText().toString(), tvDay.getText().toString(), room.getMoney())));

    }

    String endPointReward = "Reward";

    void updateReward() {
        Map<String, Object> statusUpdate = new HashMap<>();
        statusUpdate.put("status", 0);
        firebaseDatabase.getReference().child(endPointReward).child(idMaGiamGia).updateChildren(statusUpdate).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                dialog.dismiss();
                Toast.makeText(PaymentActivity.this, "Thanh toán thành công, vui lòng kiểm tra đơn hàng", Toast.LENGTH_LONG).show();
                startActivity(new Intent(PaymentActivity.this, MainActivity.class));
            }
        });
    }
}