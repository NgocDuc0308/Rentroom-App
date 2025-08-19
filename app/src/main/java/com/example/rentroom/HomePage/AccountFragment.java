package com.example.rentroom.HomePage;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.rentroom.Activity.Admin.ManageAccountActivity;
import com.example.rentroom.Activity.Admin.ManageOrderAdminActivity;
import com.example.rentroom.Activity.Admin.ManageRoomActivity;
import com.example.rentroom.Activity.ManageOrderActivity;
import com.example.rentroom.Login.LoginActivity;
import com.example.rentroom.R;
import com.example.rentroom.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Objects;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AccountFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AccountFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public AccountFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment AccountFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static AccountFragment newInstance(String param1, String param2) {
        AccountFragment fragment = new AccountFragment();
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
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_account, container, false);
    }

    TextView tvLogin;

    FirebaseAuth auth;
    LinearLayout lnChuaLogin, lnDaLogin, rlHistoryOrder, lnAdminOrder, lnAdmin, lnAdminRoom;
    FirebaseDatabase database;


    TextView tvSDT, tvUserName;
    LinearLayout logout;


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        lnChuaLogin = view.findViewById(R.id.lnChuaLogin);
        lnDaLogin = view.findViewById(R.id.lnHasLogin);

        tvUserName = view.findViewById(R.id.tvUserName);
        tvSDT = view.findViewById(R.id.tvSDT);
        rlHistoryOrder = view.findViewById(R.id.rlHistoryOrder);
        lnAdminOrder = view.findViewById(R.id.lnAdminOrder);
        lnAdmin = view.findViewById(R.id.lnAdmin);
        logout = view.findViewById(R.id.logout);
        lnAdminRoom = view.findViewById(R.id.lnAdminRoom);
        lnAdminRoom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), ManageRoomActivity.class));

            }
        });


        lnAdminOrder.setOnClickListener(view1 -> {
            startActivity(new Intent(getActivity(), ManageOrderAdminActivity.class));

        });
        lnAdmin.setOnClickListener(view1 -> {
            startActivity(new Intent(getActivity(), ManageAccountActivity.class));
        });

        tvLogin = view.findViewById(R.id.tvLogin);
        tvLogin.setOnClickListener(view1 -> {
            startActivity(new Intent(view.getContext(), LoginActivity.class));
        });

        rlHistoryOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), ManageOrderActivity.class));
            }
        });

        String id = auth.getUid();
        if (id == null) return;
        logout.setVisibility(View.VISIBLE);
        lnDaLogin.setVisibility(View.VISIBLE);
        lnChuaLogin.setVisibility(View.GONE);
        database.getReference().child("user").child(Objects.requireNonNull(auth.getUid())).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    User user = snapshot.getValue(User.class);
                    if (user.getName() != null) {
                        tvUserName.setText(user.getName());
                    } else {
                        tvUserName.setVisibility(View.GONE);
                    }
                    if (user.getName() != null) {
                        tvSDT.setText(user.getMobile());
                    } else {
                        tvSDT.setVisibility(View.GONE);
                    }
                    if (user.getRole().equalsIgnoreCase("user")) {
                        rlHistoryOrder.setVisibility(View.VISIBLE);
                    } else {
                        tvSDT.setVisibility(View.GONE);

                        lnAdmin.setVisibility(View.VISIBLE);
                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        logout.setOnClickListener(view1 -> {
            final Dialog dialog = new Dialog(getContext());
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.dialog_request_logout);
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.show();
            AppCompatButton logoutLayout = dialog.findViewById(R.id.btnYes);
            AppCompatButton no = dialog.findViewById(R.id.btnNo);
            no.setOnClickListener(view2 -> {
                dialog.dismiss();
            });

            logoutLayout.setOnClickListener(v -> {
                auth.signOut();
                if (dialog != null)
                    dialog.dismiss();
                getActivity().recreate();

            });


        });

    }
}
