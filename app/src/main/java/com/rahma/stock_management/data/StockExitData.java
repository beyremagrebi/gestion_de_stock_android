package com.rahma.stock_management.data;

import com.rahma.stock_management.model.StockExit;

import java.util.ArrayList;
import java.util.List;

public class StockExitData {

    private static StockExitData instance;

    private final List<StockExit> stockExitList = new ArrayList<>();

    private StockExitData() {

    }

    public static StockExitData getInstance() {
        if (instance == null) {
            instance = new StockExitData();
        }
        return instance;
    }

    public List<StockExit> getStockExits() {
        return stockExitList;
    }



    public void addStockExit(StockExit stockExit) {
        stockExitList.add(stockExit);
    }

    public void updateStockExit(int position, StockExit stockExit) {
        if (position >= 0 && position < stockExitList.size()) {
            stockExitList.set(position, stockExit);
        }
    }

    public void deleteStockExit(int position) {
        if (position >= 0 && position < stockExitList.size()) {
            stockExitList.remove(position);
        }
    }

    public int size() {
        return stockExitList.size();
    }
}
