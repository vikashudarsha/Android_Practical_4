package com.vu.android_practical_day21.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.vu.android_practical_day21.R;
import com.vu.android_practical_day21.activity.ProfileActivity;
import com.vu.android_practical_day21.entity.User;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter <UserAdapter.ViewHolder>{

    List<User> userList;
    Context context;

     public  UserAdapter(List<User> userList){
        this.userList = userList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
  context = parent.getContext();

     View view =   LayoutInflater.from(parent.getContext())
                .inflate(R.layout.user_item,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

         User user = userList.get(position);

         holder.nameTextView.setText(user.getName());
         holder.cityTextView.setText(user.getCity());
         holder.userBtn.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {

                 Intent intent = new Intent(context, ProfileActivity.class);
//                 intent.putExtra("index",position);

                 context.startActivity(intent);


             }
         });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
          TextView nameTextView;
          TextView cityTextView;
          Button userBtn;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            nameTextView = itemView.findViewById(R.id.userNameTextView);
            cityTextView = itemView.findViewById(R.id.cityTextView);
            userBtn = itemView.findViewById(R.id.userBtn);
        }
    }
}
