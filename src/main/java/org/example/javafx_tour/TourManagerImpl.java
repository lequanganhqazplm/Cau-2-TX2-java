package org.example.javafx_tour;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TourManagerImpl implements TourManager {
    // Tên tập tin kho lưu trữ theo đúng quy cách đề bài yêu cầu
    private static final String FILE_NAME = "Tour.bin";
    private List<Tour> list = new ArrayList<>();

    public TourManagerImpl() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            // NẾU FILE CHƯA TỒN TẠI (Lần đầu chạy ứng dụng):
            // Nạp 15 dữ liệu mẫu ban đầu vào list và tự động ghi ra file Tour.bin
            initSampleData();
            saveToFile();
        } else {
            // NẾU FILE ĐÃ TỒN TẠI:
            // Đọc toàn bộ dữ liệu cũ từ file Tour.bin lên bộ nhớ RAM (list)
            loadFromFile();
        }
    }

    // Hàm khởi tạo 15 dữ liệu mẫu ban đầu
    private void initSampleData() {
        list.add(new Tour("T01", "Du lich Da Nang", 500, 10, 3, "Da Nang", "May bay"));
        list.add(new Tour("T02", "Du lich Ha Noi", 300, 5, 2, "Ha Noi", "Xe khach"));
        list.add(new Tour("T03", "Du lich Phu Quoc", 800, 7, 4, "Phu Quoc", "May bay"));
        list.add(new Tour("T04", "Du lich Nha Trang", 600, 6, 3, "Nha Trang", "Tau hoa"));
        list.add(new Tour("T05", "Du lich Sa Pa", 400, 8, 2, "Lao Cai", "Xe khach"));
        list.add(new Tour("T06", "Du lich Hue", 550, 9, 3, "Hue", "May bay"));
        list.add(new Tour("T07", "Du lich Da Lat", 450, 4, 2, "Da Lat", "Xe khach"));
        list.add(new Tour("T08", "Du lich Vung Tau", 350, 6, 2, "Vung Tau", "Xe may"));
        list.add(new Tour("T09", "Du lich Can Tho", 300, 5, 2, "Can Tho", "Xe khach"));
        list.add(new Tour("T10", "Du lich Quang Ninh", 700, 6, 3, "Ha Long", "Tau thuy"));
        list.add(new Tour("T11", "Du lich Da Nang Cao Cap", 500, 3, 2, "Da Nang", "May bay"));
        list.add(new Tour("T12", "Du lich Ha Noi Tiet Kiem", 300, 2, 1, "Ha Noi", "Xe khach"));
        list.add(new Tour("T13", "Du lich Phu Quoc VIP", 800, 5, 3, "Phu Quoc", "May bay"));
        list.add(new Tour("T14", "Du lich Nha Trang Bien", 600, 4, 2, "Nha Trang", "Tau hoa"));
        list.add(new Tour("T15", "Du lich Sa Pa Nui", 400, 3, 2, "Lao Cai", "Xe khach"));
    }

    // CHỨC NĂNG: Đọc file nhị phân (ObjectInputStream)
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            list = (List<Tour>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            list = new ArrayList<>();
            System.out.println("Lỗi đọc dữ liệu từ file kho: " + e.getMessage());
        }
    }

    // CHỨC NĂNG: Ghi dữ liệu xuống file nhị phân (ObjectOutputStream)
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.out.println("Lỗi ghi dữ liệu vào file kho: " + e.getMessage());
        }
    }

    @Override
    public boolean addTour(Tour t) {
        for (Tour tour : list) {
            if (tour.getProduct_id().equalsIgnoreCase(t.getProduct_id())) return false;
        }
        list.add(t);
        saveToFile(); // Đồng bộ ngay thay đổi xuống file vật lý
        return true;
    }

    @Override
    public boolean editTour(Tour t) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getProduct_id().equalsIgnoreCase(t.getProduct_id())) {
                list.set(i, t);
                saveToFile(); // Đồng bộ ngay thay đổi xuống file vật lý
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delTour(String id) {
        boolean isRemoved = list.removeIf(t -> t.getProduct_id().equalsIgnoreCase(id));
        if (isRemoved) {
            saveToFile(); // Đồng bộ ngay thay đổi xuống file vật lý
        }
        return isRemoved;
    }

    @Override
    public List<Tour> searchTour(String keyword) {
        List<Tour> result = new ArrayList<>();
        String kw = keyword.toLowerCase().trim();
        for (Tour t : list) {
            if (t.getProduct_name().toLowerCase().contains(kw) ||
                    t.getDestination().toLowerCase().contains(kw)) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public List<Tour> sortedTour(boolean isAscending) {
        List<Tour> sortedList = new ArrayList<>(list);
        sortedList.sort((t1, t2) -> {
            if (isAscending) {
                return Double.compare(t1.getProduct_price(), t2.getProduct_price());
            } else {
                return Double.compare(t2.getProduct_price(), t1.getProduct_price());
            }
        });
        return sortedList;
    }

    @Override
    public List<Tour> getAllTours() {
        return list;
    }
}