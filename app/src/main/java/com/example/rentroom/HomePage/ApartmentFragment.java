package com.example.rentroom.HomePage;

import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.rentroom.Adapter.AdapterFlashSale;
import com.example.rentroom.Adapter.AdapterSpecical;
import com.example.rentroom.Adapter.AdapterSuggest;
import com.example.rentroom.R;
import com.example.rentroom.model.Room;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ApartmentFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ApartmentFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ApartmentFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ApartmentFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ApartmentFragment newInstance(String param1, String param2) {
        ApartmentFragment fragment = new ApartmentFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
        specialArrayList = new ArrayList<>();
        flashSaleArrayList = new ArrayList<>();
        suggestArrayList = new ArrayList<>();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_apartment, container, false);
    }

    AdapterFlashSale adapterFlashSale;
    AdapterSpecical adapterSpecical;
    AdapterSuggest adapterSuggest;

    RecyclerView rcFlashSale, rcSpecial, rcSuggest;
    TextView tvTitleFlashSale, tvTitleSpecial, tvTitleSuggestion;

    ArrayList<Room> specialArrayList;
    ArrayList<Room> flashSaleArrayList;
    ArrayList<Room> suggestArrayList;

    FirebaseDatabase fDatabase;
    DatabaseReference databaseReference;
    String endPointFlashSale = "DataRentRoom/Room";
    String endPointSpecial = "DataRentRoom/Room";
    String endPointSuggest = "DataRentRoom/Room";


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ProgressDialog dialog = new ProgressDialog(view.getContext(), R.style.CustomProgressDialog);
        dialog.show();
        fDatabase = FirebaseDatabase.getInstance();
        databaseReference = fDatabase.getReference();
        rcFlashSale = view.findViewById(R.id.rcFlashSale);
        rcSpecial = view.findViewById(R.id.rcSpecial);
        rcSuggest = view.findViewById(R.id.rcSuggestion);

        tvTitleFlashSale = view.findViewById(R.id.tvTitleFlashSale);
        tvTitleSpecial = view.findViewById(R.id.tvTitleSpecial);
        tvTitleSuggestion = view.findViewById(R.id.tvSuggestion);


        adapterFlashSale = new AdapterFlashSale(flashSaleArrayList, getContext());

        rcFlashSale.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rcFlashSale.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
        rcFlashSale.setAdapter(adapterFlashSale);


        Query qProduct = databaseReference.child(endPointFlashSale);
        qProduct.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                flashSaleArrayList.clear();
                for (DataSnapshot roomSnapshot : snapshot.getChildren()) {

                    Room room = roomSnapshot.getValue(Room.class);
                    if (room.getTypeRoom() == 2) {
                        if (room.getType() == 1) {
                            if (room.getStatus() != null && room.getStatus() == 1) {
                                flashSaleArrayList.add(room);
                            }
                        }
                    }

                }
                dialog.dismiss();
                tvTitleFlashSale.setVisibility(View.VISIBLE);
                adapterFlashSale.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });


        adapterSpecical = new AdapterSpecical(specialArrayList, getContext());

        rcSpecial.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rcSpecial.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
        rcSpecial.setAdapter(adapterSpecical);


        Query qSpecial = databaseReference.child(endPointSpecial);
        qSpecial.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                specialArrayList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Room room = dataSnapshot.getValue(Room.class);
                    if (room.getTypeRoom() == 2) {
                        if (room.getType() == 2) {
                            if (room.getStatus() != null && room.getStatus() == 1) {
                                specialArrayList.add(room);
                            }
                        }
                    }

                }

                tvTitleSpecial.setVisibility(View.VISIBLE);

                adapterSpecical.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });

        adapterSuggest = new AdapterSuggest(suggestArrayList, getContext(), 1);

        rcSuggest.setLayoutManager(new

                LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rcSuggest.addItemDecoration(new

                DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
        rcSuggest.setAdapter(adapterSuggest);


        Query qSuggest = databaseReference.child(endPointSuggest);
        qSuggest.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                suggestArrayList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Room room = dataSnapshot.getValue(Room.class);
                    if (room.getTypeRoom() == 2) {
                        if (room.getType() == 3) {
                            if (room.getStatus() != null && room.getStatus() == 1) {
                                suggestArrayList.add(room);
                            }
                        }
                    }
                }
                tvTitleSuggestion.setVisibility(View.VISIBLE);

                adapterSuggest.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });
    }
}