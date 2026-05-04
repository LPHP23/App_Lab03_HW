package com.example.app_lab3_hw.api;

import java.util.List;

public class PixabayResponse {
    public List<Hit> hits;

    public static class Hit {
        public String webformatURL;
    }
}