package com.example.apprecyclerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements SelectListener {

    RecyclerView recyclerView;
    List<MyModel> myModelList;
    CustomAdapter customAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        myModelList = new ArrayList<>();
        myModelList.add(new MyModel("Phúc", 23));
        myModelList.add(new MyModel("Nhung", 13));
        myModelList.add(new MyModel("Minh", 41));
        myModelList.add(new MyModel("Hải", 22));
        myModelList.add(new MyModel("Hoài", 17));
        myModelList.add(new MyModel("Thương", 28));

        customAdapter = new CustomAdapter(this, myModelList, this);
        recyclerView.setAdapter(customAdapter);
    }

    @Override
    public void onItemClicked(MyModel myModel) {
        Toast.makeText(this, myModel.getName(), Toast.LENGTH_SHORT).show();
    }
}