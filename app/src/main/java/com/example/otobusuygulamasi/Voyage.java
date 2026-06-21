package com.example.otobusuygulamasi;

public class Voyage {
    int id;
    String company, time, price, route;

    public Voyage(int id, String company, String time, String price, String route) {
        this.id = id;
        this.company = company;
        this.time = time;
        this.price = price;
        this.route = route;
    }
}