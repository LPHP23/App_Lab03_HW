package com.example.app_lab3_hw;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app_lab3_hw.adapter.ImageAdapter;
import com.example.app_lab3_hw.api.PixabayResponse;
import com.example.app_lab3_hw.api.PixabayService;
import com.example.app_lab3_hw.model.ProcessedImage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ImageAdapter adapter;
    List<ProcessedImage> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        adapter = new ImageAdapter(list);
        recyclerView.setAdapter(adapter);

        loadData();
    }

    private void loadData() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://pixabay.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        PixabayService api = retrofit.create(PixabayService.class);

        api.getImages("55705146-7b95b6bea8f694b09d9f7999e", "nature", 1, 10)
                .enqueue(new retrofit2.Callback<PixabayResponse>() {
                    @Override
                    public void onResponse(retrofit2.Call<PixabayResponse> call,
                                           retrofit2.Response<PixabayResponse> response) {

                        if (response.isSuccessful() && response.body() != null && response.body().hits != null) {

                            List<ProcessedImage> newList = new ArrayList<>();

                            for (int i = 0; i < response.body().hits.size(); i++) {
                                String url = response.body().hits.get(i).webformatURL;

                                newList.add(new ProcessedImage(
                                        url,
                                        Arrays.asList("image")
                                ));
                            }

                            adapter.setData(newList);

                        } else {
                            System.out.println("API ERROR: " + response.code());
                        }
                        System.out.println("SIZE = " + response.body().hits.size());d
                    }

                    @Override
                    public void onFailure(retrofit2.Call<PixabayResponse> call, Throwable t) {
                        t.printStackTrace();
                    }
                });
    }
}