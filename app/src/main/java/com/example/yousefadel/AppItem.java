package com.example.yousefadel;

public class AppItem {
    private final String name;
    private final int imageResId;
    private final float rating;
    private final String size;
    private final String downloads;

    public AppItem(String name, int imageResId, float rating, String size, String downloads) {
        this.name = name;
        this.imageResId = imageResId;
        this.rating = rating;
        this.size = size;
        this.downloads = downloads;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }

    public float getRating() {
        return rating;
    }

    public String getSize() {
        return size;
    }

    public String getDownloads() {
        return downloads;
    }
}

