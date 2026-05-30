package com.example.movie_catalog_service.models;

public class CatalogItem {

    private String name;
    private String desc;
    private int ratings;

    public CatalogItem(String name, String desc, int ratings) {
        this.name = name;
        this.desc = desc;
        this.ratings = ratings;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public int getRatings() {
        return ratings;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setRatings(int ratings) {
        this.ratings = ratings;
    }
}
