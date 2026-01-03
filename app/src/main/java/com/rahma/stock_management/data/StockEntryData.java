package com.rahma.stock_management.data;

import com.rahma.stock_management.model.StockEntry;

import java.util.ArrayList;
import java.util.List;

public class StockEntryData {

    private static StockEntryData instance;
    private final List<StockEntry> stockEntries;

    private StockEntryData() {
        stockEntries = new ArrayList<>();
    }

    public static StockEntryData getInstance() {
        if (instance == null) {
            instance = new StockEntryData();
        }
        return instance;
    }

    public List<StockEntry> getStockEntries() {
        return stockEntries;
    }

    public void addStockEntry(StockEntry entry) {
        stockEntries.add(entry);
    }

    public void updateStockEntry(int position, StockEntry entry) {
        if (position >= 0 && position < stockEntries.size()) {
            stockEntries.set(position, entry);
        }
    }

    public void deleteStockEntry(int position) {
        if (position >= 0 && position < stockEntries.size()) {
            stockEntries.remove(position);
        }
    }
}
