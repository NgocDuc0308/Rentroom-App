package com.example.rentroom.HomePage;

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

import com.example.rentroom.Adapter.AdapterSuggest;
import com.example.rentroom.R;
import com.example.rentroom.model.Room;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SuggestFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SuggestFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public SuggestFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SuggestFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SuggestFragment newInstance(String param1, String param2) {
        SuggestFragment fragment = new SuggestFragment();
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
        suggestArrayList = new ArrayList<>();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_suggest, container, false);
    }

    RecyclerView rcSuggest;
    AdapterSuggest adapterSuggest;
    FirebaseAuth auth;

    LinearLayout lnChuaLogin;
    ArrayList<Room> suggestArrayList;
    String endPointSuggest = "DataRentRoom/suggest/villa";
    FirebaseDatabase fDatabase;
    DatabaseReference dRestaurant;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        lnChuaLogin = view.findViewById(R.id.lnChuaLogin);

        adapterSuggest = new AdapterSuggest(suggestArrayList, getContext(), 2);

        rcSuggest = view.findViewById(R.id.rcSuggest);
        rcSuggest.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        rcSuggest.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.VERTICAL));
        rcSuggest.setAdapter(adapterSuggest);
        fDatabase = FirebaseDatabase.getInstance();
        dRestaurant = fDatabase.getReference();


        Query qSuggest = dRestaurant.child(endPointSuggest);
        qSuggest.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                suggestArrayList.clear();
                for (DataSnapshot dataSnapshot : snapshot.child("Room").getChildren()) {
                    Room room = dataSnapshot.getValue(Room.class);
                    suggestArrayList.add(room);
                }
                adapterSuggest.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.d("TAG", "onCancelled: " + error.getMessage());
            }
        });
        auth = FirebaseAuth.getInstance();
        if (auth.getUid() != null) {
            lnChuaLogin.setVisibility(View.GONE);
        }

    }
}