package com.example.apprecyclerview;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

public class CustomViewHolder extends RecyclerView.ViewHolder {
    TextView nameView, ageView;

    public CustomViewHolder(View itemView) {
        super(itemView);
        nameView = itemView.findViewById(R.id.nameText);
        ageView = itemView.findViewById(R.id.ageText);
    }
}
