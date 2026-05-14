package com.pluralsight.finance;

import java.util.ArrayList;
import java.util.List;

public class Portfolio implements Valuable {
    private String name;
    private String owner;
    private List<Valuable> assets;

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.assets = new ArrayList<>();
    }

    public void add(Valuable asset){
        assets.add(asset);
    }

    @Override
    public double getValue(){
        double total = 0;
        for(Valuable v: assets){
            total += v.getValue();
        }
        return total;
    }

    public Valuable getMostValuable(){
        double value = 0;
        Valuable mostValuable = null;
        for (Valuable v: assets){
            if(value < v.getValue()){
                mostValuable = v;
                value = v.getValue();
            }
        }
        return mostValuable;
    }

    public Valuable getLeastValuable(){
        double value = assets.get(0).getValue();
        Valuable mostValuable = null;
        for (Valuable v: assets){
            if(value > v.getValue()){
                mostValuable = v;
                value = v.getValue();
            }
        }
        return mostValuable;
    }
}

