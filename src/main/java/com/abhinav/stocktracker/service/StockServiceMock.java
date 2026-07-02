package com.abhinav.stocktracker.service;

import com.abhinav.stocktracker.dto.DailyStockResponse;
import com.abhinav.stocktracker.dto.StockHistoryResponse;
import com.abhinav.stocktracker.dto.StockOverviewResponse;
import com.abhinav.stocktracker.dto.StockResponse;
import com.abhinav.stocktracker.entity.FavoriteStock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Profile("mock")
@Service
public class StockServiceMock implements StockServiceContract {

    private final ObjectMapper objectMapper;

    @Autowired
    public StockServiceMock(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public StockResponse getStockForSymbol(String stockSymbol) {
        StockResponse quote;
        try (InputStream mock = getClass().getResourceAsStream("/mock/StockQuote.json")) {
            List<StockResponse> quotes = objectMapper.readValue(mock, new TypeReference<List<StockResponse>>() {
            });
            quote = quotes.stream().filter((obj) -> obj.symbol().equalsIgnoreCase(stockSymbol)).findFirst().orElseThrow(() -> new RuntimeException("Stock with symbol " + stockSymbol + " not found in mock data"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        return quote;
    }

    @Override
    public StockOverviewResponse getStockOverviewForSymbol(String stockSymbol) {
        StockOverviewResponse stockOverview;
        try (InputStream mock = getClass().getResourceAsStream("/mock/StockOverview.json")) {
            List<StockOverviewResponse> quoteOverview = objectMapper.readValue(mock, new TypeReference<List<StockOverviewResponse>>() {
            });

            stockOverview = quoteOverview.stream().filter((obj) -> obj.symbol().equalsIgnoreCase(stockSymbol)).findFirst().orElseThrow(() -> new RuntimeException("Stock with symbol " + stockSymbol + " not found in mock data"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return stockOverview;
    }

    @Override
    public List<DailyStockResponse> getHistory(String stockSymbol, int days) {
        StockHistoryResponse stockHistory;
        try (InputStream mock = getClass().getResourceAsStream("/mock/StockHistory.json")) {
            Map<String, StockHistoryResponse> dailyStocks = objectMapper.readValue(mock, new TypeReference<HashMap<String, StockHistoryResponse>>() {
            });


            stockHistory = dailyStocks.get(stockSymbol);
            if (stockHistory == null) {
                throw new RuntimeException("Stock with symbol " + stockSymbol.toUpperCase() + " not found in mock data");
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return stockHistory.timeSeries().entrySet().stream().limit(days).map(entry -> {
            var date = entry.getKey();
            var daily = entry.getValue();
            return new DailyStockResponse(date, Double.parseDouble(daily.open()), Double.parseDouble(daily.close()), Double.parseDouble(daily.high()), Double.parseDouble(daily.low()), Long.parseLong(daily.volume()));
        }).collect(Collectors.toList());

    }

    @Override
    public FavoriteStock addFavorite(String stockSymbol) {
        return null;
    }

    @Override
    public List<StockResponse> getFavoritesWithLivePrices() {
        List<StockResponse> response;

        try (InputStream favorites = getClass().getResourceAsStream("/mock/StockFavorites.json")) {

            response = objectMapper.readValue(favorites, new TypeReference<List<StockResponse>>() {
            });

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return response;
    }
}
