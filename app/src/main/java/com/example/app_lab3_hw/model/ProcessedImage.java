package com.example.app_lab3_hw.model;

import java.util.List;

public class ProcessedImage {
    public String imageUrl;
    public List<String> labels;

    public ProcessedImage(String imageUrl, List<String> labels) {
        this.imageUrl = imageUrl;
        this.labels = labels;
    }
}