package com.example.rentroom.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentroom.R;
import com.example.rentroom.model.Reward;
import com.example.rentroom.model.Rewards;

import java.util.List;

public class RewardAdapter extends RecyclerView.Adapter<RewardAdapter.RewardViewHolder> {

    private List<Rewards> rewardList;
    private onClickReward onRoomClickListener;

    public RewardAdapter(List<Rewards> rewardList, onClickReward onClickReward) {
        this.rewardList = rewardList;
        this.onRoomClickListener = onClickReward;
    }
    public RewardAdapter(List<Rewards> rewardList) {
        this.rewardList = rewardList;
    }

    @NonNull
    @Override
    public RewardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_reward, parent, false);
        return new RewardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RewardViewHolder holder, int position) {
        Rewards reward = rewardList.get(position);
        holder.tvTitle.setText(reward.getTitle());
        holder.tvDescription.setText(reward.getDescription());
        holder.tvDiscount.setText(reward.getDiscount());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onRoomClickListener.onRewardClick(reward);
            }
        });
    }

    @Override
    public int getItemCount() {
        return rewardList.size();
    }

    public static class RewardViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvDiscount;

        public RewardViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDiscount = itemView.findViewById(R.id.tvDiscount);
        }
    }

    public interface onClickReward {
        void onRewardClick(Rewards reward);

    }
}