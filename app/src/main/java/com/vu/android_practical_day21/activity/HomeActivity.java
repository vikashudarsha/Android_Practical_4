package com.vu.android_practical_day21.activity;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.vu.android_practical_day21.R;
import com.vu.android_practical_day21.adapter.UserAdapter;
import com.vu.android_practical_day21.entity.User;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    //data source
    public  static List<User> userList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Window window = getWindow();
        View decoView = window.getDecorView();

        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, decoView);
        controller.setAppearanceLightStatusBars(true);
        userList.add(new User("Saman Kumara", "Colombo"));
        userList.add(new User("Vihan Saman", "Kandy"));
        userList.add(new User("yahan Vihan", "Panadura"));
        userList.add(new User("yovin yahan", "Horana"));
        userList.add(new User("Damith yovin", "Piliyandala"));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        LinearLayoutManager m = new LinearLayoutManager(HomeActivity.this);
        m.setOrientation(LinearLayoutManager.VERTICAL);

        recyclerView.setLayoutManager(m);

        UserAdapter userAdapter = new UserAdapter(userList);
        recyclerView.setAdapter(userAdapter);

    }
}