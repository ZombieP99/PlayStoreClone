package com.example.yousefadel;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup header tabs
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        tabLayout.addTab(tabLayout.newTab().setText("For you"));
        tabLayout.addTab(tabLayout.newTab().setText("Top charts"));
        tabLayout.addTab(tabLayout.newTab().setText("Children"));
        tabLayout.addTab(tabLayout.newTab().setText("Premium"));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(new AppAdapter(getAppItems()));
    }

    private List<AppItem> getAppItems() {
        List<AppItem> items = new ArrayList<>();
        items.add(new AppItem("Block Blast!", R.drawable.block_blast_1, 4.6f, "161 MB", "100M+"));
        items.add(new AppItem("Vita Mahjong", R.drawable.vita_mahjong_2, 4.6f, "142 MB", "10M+"));
        items.add(new AppItem("Jigsolitaire", R.drawable.jigsolitaire_3, 4.3f, "71 MB", "5M+"));
        items.add(new AppItem("Tile Explorer - Triple Match", R.drawable.tile_explorer_triple_match_4, 4.5f, "120 MB", "10M+"));
        items.add(new AppItem("Water Match™ - ASMR Water Sort", R.drawable.water_match_asmr_water_sort_5, 4.7f, "174 MB", "50M+"));
        items.add(new AppItem("Roblox", R.drawable.roblox_6, 4.4f, "150 MB", "1B+"));
        items.add(new AppItem("Happy Color®: Colouring Game", R.drawable.happy_color_7, 4.8f, "90 MB", "100M+"));
        return items;
    }
}