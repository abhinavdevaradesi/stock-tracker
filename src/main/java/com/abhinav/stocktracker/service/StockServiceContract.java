package com.abhinav.stocktracker.service;

import com.abhinav.stocktracker.dto.DailyStockResponse;
import com.abhinav.stocktracker.dto.StockHistoryResponse;
import com.abhinav.stocktracker.dto.StockOverviewResponse;
import com.abhinav.stocktracker.dto.StockResponse;
import com.abhinav.stocktracker.entity.FavoriteStock;

import java.util.List;

public interface StockServiceContract {

    public StockResponse getStockForSymbol(final String stockSymbol);

    public StockOverviewResponse getStockOverviewForSymbol(final String stockSymbol);

    public List<DailyStockResponse> getHistory(final String stockSymbol, int days);

    public FavoriteStock addFavorite(final String stockSymbol);

    public List<StockResponse> getFavoritesWithLivePrices();


}
