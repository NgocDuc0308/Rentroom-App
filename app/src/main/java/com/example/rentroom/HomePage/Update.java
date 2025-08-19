package com.example.rentroom.HomePage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.rentroom.R;
import com.example.rentroom.model.Room;
import com.example.rentroom.model.ImageList;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Update extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private ImageView imgRoom;
    private RecyclerView rcDetail;
    private EditText tvMoney;
    private EditText tvDienTich;
    private EditText tvPhongNgu;
    private EditText textView1;
    private EditText textView2;
    private EditText textView3;
    private EditText textView4;
    private EditText textView5;
    private EditText textView6;
    private EditText textView7;
    private EditText textView8;
    private EditText tvLocation;
    private EditText tvMoneyMonth;
    EditText descriptionText;
    EditText tvNameHotel;
    AutoCompleteTextView autoCompleteTextView, autoCompleteTextViewTypeRoom;

    private Button btnOrder;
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
    FirebaseStorage firebaseStorage;
    Uri uriImg;
    DatabaseReference databaseReference;


    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    private boolean areEditTextsFilled() {
        if (tvMoney == null || tvMoney.getText().toString().trim().isEmpty()) {
            tvMoney.setError("Vui lòng nhập số tiền");
            return false;
        }

        if (tvDienTich == null || tvDienTich.getText().toString().trim().isEmpty()) {
            tvDienTich.setError("Vui lòng nhập diện tích");
            return false;
        }

        if (tvPhongNgu == null || tvPhongNgu.getText().toString().trim().isEmpty()) {
            tvPhongNgu.setError("Vui lòng nhập số phòng ngủ");
            return false;
        }

        if (textView1 == null || textView1.getText().toString().trim().isEmpty()) {
            textView1.setError("Vui lòng nhập thông tin 1");
            return false;
        }

        if (textView2 == null || textView2.getText().toString().trim().isEmpty()) {
            textView2.setError("Vui lòng nhập thông tin 2");
            return false;
        }

        if (textView3 == null || textView3.getText().toString().trim().isEmpty()) {
            textView3.setError("Vui lòng nhập thông tin 3");
            return false;
        }

        if (textView4 == null || textView4.getText().toString().trim().isEmpty()) {
            textView4.setError("Vui lòng nhập thông tin 4");
            return false;
        }

        if (textView5 == null || textView5.getText().toString().trim().isEmpty()) {
            textView5.setError("Vui lòng nhập thông tin 5");
            return false;
        }

        if (textView6 == null || textView6.getText().toString().trim().isEmpty()) {
            textView6.setError("Vui lòng nhập thông tin 6");
            return false;
        }

        if (textView7 == null || textView7.getText().toString().trim().isEmpty()) {
            textView7.setError("Vui lòng nhập thông tin 7");
            return false;
        }

        if (textView8 == null || textView8.getText().toString().trim().isEmpty()) {
            textView8.setError("Vui lòng nhập thông tin 8");
            return false;
        }

        if (tvLocation == null || tvLocation.getText().toString().trim().isEmpty()) {
            tvLocation.setError("Vui lòng nhập vị trí");
            return false;
        }

        if (tvMoneyMonth == null || tvMoneyMonth.getText().toString().trim().isEmpty()) {
            tvMoneyMonth.setError("Vui lòng nhập số tiền mỗi tháng");
            return false;
        }

        if (descriptionText == null || descriptionText.getText().toString().trim().isEmpty()) {
            descriptionText.setError("Vui lòng nhập mô tả");
            return false;
        }

        if (tvNameHotel == null || tvNameHotel.getText().toString().trim().isEmpty()) {
            tvNameHotel.setError("Vui lòng nhập tên khách sạn");
            return false;
        }

        if (autoCompleteTextView == null || autoCompleteTextView.getText().toString().trim().isEmpty()) {
            autoCompleteTextView.setError("Vui lòng nhập thông tin ");
            return false;
        }

        if (autoCompleteTextViewTypeRoom == null || autoCompleteTextViewTypeRoom.getText().toString().trim().isEmpty()) {
            autoCompleteTextViewTypeRoom.setError("Vui lòng nhập loại phòng");
            return false;
        }

        return true; // Tất cả EditText đều được điền đầy đủ
    }

    LinearLayout lnType, lnTypeRoom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);
        setActivity(this);
        database = FirebaseDatabase.getInstance();
        firebaseStorage = FirebaseStorage.getInstance();
        databaseReference = database.getReference();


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
        tvLocation = findViewById(R.id.tvLocation);
        tvMoneyMonth = findViewById(R.id.tvMoneyMonth);
        lnType = findViewById(R.id.lnType);

        lnTypeRoom = findViewById(R.id.lnTypeRoom);


        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish();
        });
        idRoom = getIntent().getStringExtra("detail");
        if (idRoom != null) {
            lnTypeRoom.setVisibility(View.GONE);
            lnType.setVisibility(View.GONE);
            database.getReference().child(endPoint).child(idRoom).addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        room = snapshot.getValue(Room.class);
                        if (room.getImgList() != null) {
                            ImageLists = room.getImgList();
                        }
                        if (room.getImg() != null) {
                            imgRoom.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            Glide.with(getActivity()).load(room.getImg()).into(imgRoom);
                        }
                        if (room.getMoneyMonth() != null) {
                            tvMoney.setText(room.getMoney());
                        }
                        if (room.getMoney() != null) {
                            tvMoneyMonth.setText(room.getMoneyMonth());
                        }
                        if (room.getLocation() != null) {
                            tvLocation.setText(room.getLocation());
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
        }

        btnOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (idRoom != null) {
                    updateRoom();

                } else {
                    addRoom();
                }
            }
        });
        imgRoom.setOnClickListener(v -> getImage());
        String[] type = getResources().getStringArray(R.array.type);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, type);
        autoCompleteTextView = findViewById(R.id.tvDay);
        autoCompleteTextView.setAdapter(arrayAdapter);


        String[] typeRoom = getResources().getStringArray(R.array.typeRoom);
        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, typeRoom);
        autoCompleteTextViewTypeRoom = findViewById(R.id.autoComplete);
        autoCompleteTextViewTypeRoom.setAdapter(adapter);

    }


    private void addRoom() {
        if (uriImg == null) {
            Toast.makeText(this, "vui lòng chọn ảnh", Toast.LENGTH_LONG).show();
        } else {
            if (areEditTextsFilled()) {
                ProgressDialog dialog = ProgressDialog.show(this, "",
                        "Đang tải lên", true);

                dialog.show();
                if (uriImg != null) {
                    final StorageReference reference = firebaseStorage.getReference().child("store")
                            .child(String.valueOf(new Date().getTime()));
                    reference.putFile(uriImg).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                            reference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                @Override
                                public void onSuccess(Uri uri) {
                                    String key = database.getReference().child(endPoint).push().getKey();
                                    Map<String, Object> roomMap = new HashMap<>();
                                    HashMap<String, Object> detailMap = new HashMap<>();
                                    detailMap.put("info_1", textView1.getText().toString());
                                    detailMap.put("info_2", textView2.getText().toString());
                                    detailMap.put("info_3", textView3.getText().toString());
                                    detailMap.put("info_4", textView4.getText().toString());
                                    detailMap.put("info_5", textView5.getText().toString());
                                    detailMap.put("info_6", textView6.getText().toString());
                                    detailMap.put("info_7", textView7.getText().toString());
                                    detailMap.put("info_8", textView8.getText().toString());

                                    roomMap.put("nameHotel", tvNameHotel.getText().toString());
                                    roomMap.put("location", tvLocation.getText().toString());
                                    roomMap.put("money", tvMoney.getText().toString());
                                    roomMap.put("moneyMonth", tvMoneyMonth.getText().toString());
                                    roomMap.put("dienTich", tvDienTich.getText().toString());
                                    roomMap.put("phongNgu", tvPhongNgu.getText().toString());
                                    roomMap.put("description", descriptionText.getText().toString());
                                    roomMap.put("img", uri.toString());

                                    roomMap.put("detail", detailMap);

                                    switch (autoCompleteTextViewTypeRoom.getText().toString()) {
                                        case "Căn hộ":
                                            roomMap.put("typeRoom", 2);
                                            break;
                                        case "Biệt thự":
                                            roomMap.put("typeRoom", 1);
                                            break;
                                    }
                                    switch (autoCompleteTextView.getText().toString()) {
                                        case "Giá sốc":
                                            roomMap.put("type", 1);
                                            break;
                                        case "Ưu đãi":
                                            roomMap.put("type", 2);
                                            break;
                                        case "Gợi ý":
                                            roomMap.put("type", 3);
                                            break;
                                    }
                                    roomMap.put("status", 1);
                                    roomMap.put("idRoom", key);

                                    roomMap.put("img", uri.toString());
                                    databaseReference = database.getReference().child(endPoint).child(key);
                                    databaseReference.setValue(roomMap, new DatabaseReference.CompletionListener() {
                                        @Override
                                        public void onComplete(@Nullable DatabaseError error, @NonNull DatabaseReference ref) {
                                            dialog.dismiss();
                                            finish();
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            }
        }


    }

    void getImage() {
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, 10);
    }


    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10 && resultCode == RESULT_OK) {
            if (data != null && data.getData() != null) {
                uriImg = data.getData();
                imgRoom.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imgRoom.setImageURI(uriImg);
            }
        }
    }

    void updateRoom() {
        ProgressDialog dialog = ProgressDialog.show(this, "",
                "Đang tải lên", true);
        dialog.show();
        if (uriImg != null) {
            final StorageReference reference = firebaseStorage.getReference().child("store")
                    .child(String.valueOf(new Date().getTime()));
            reference.putFile(uriImg).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                @Override
                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                    reference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                        @Override
                        public void onSuccess(Uri uri) {

                            Map<String, Object> roomMap = new HashMap<>();

                            HashMap<String, Object> detailMap = new HashMap<>();
                            detailMap.put("info_1", textView1.getText().toString());
                            detailMap.put("info_2", textView2.getText().toString());
                            detailMap.put("info_3", textView3.getText().toString());
                            detailMap.put("info_4", textView4.getText().toString());
                            detailMap.put("info_5", textView5.getText().toString());
                            detailMap.put("info_6", textView6.getText().toString());
                            detailMap.put("info_7", textView7.getText().toString());
                            detailMap.put("info_8", textView8.getText().toString());

                            roomMap.put("nameHotel", tvNameHotel.getText().toString());
                            roomMap.put("location", tvLocation.getText().toString());
                            roomMap.put("moneyMonth", tvMoney.getText().toString());
                            roomMap.put("money", tvMoneyMonth.getText().toString());
                            roomMap.put("dienTich", tvDienTich.getText().toString());
                            roomMap.put("phongNgu", tvPhongNgu.getText().toString());
                            roomMap.put("description", descriptionText.getText().toString());
                            roomMap.put("img", uri.toString());
                            roomMap.put("detail", detailMap);
                            database.getReference().child(endPoint).child(idRoom).updateChildren(roomMap).addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()) {
                                        dialog.dismiss();
                                        finish();
                                    }
                                }
                            });

                        }
                    });
                }
            });
        } else {
            Map<String, Object> roomMap = new HashMap<>();
            roomMap.put("nameHotel", tvNameHotel.getText().toString());
            roomMap.put("location", tvLocation.getText().toString());
            roomMap.put("moneyMonth", tvMoney.getText().toString());
            roomMap.put("money", tvMoneyMonth.getText().toString());
            roomMap.put("dienTich", tvDienTich.getText().toString());
            roomMap.put("phongNgu", tvPhongNgu.getText().toString());
            roomMap.put("description", descriptionText.getText().toString());

            database.getReference().child(endPoint).child(idRoom).updateChildren(roomMap).addOnCompleteListener(new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    if (task.isSuccessful()) {
                        dialog.dismiss();
                        finish();
                    }
                }
            });
        }

    }
}