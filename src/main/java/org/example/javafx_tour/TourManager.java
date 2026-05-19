package org.example.javafx_tour;

import java.util.List;

public interface TourManager {
    boolean addTour(Tour t);
    boolean editTour(Tour t);
    boolean delTour(String id);
    List<Tour> searchTour(String keyword);
    List<Tour> sortedTour(boolean isAscending); // true = Tăng dần, false = Giảm dần
    List<Tour> getAllTours();
}