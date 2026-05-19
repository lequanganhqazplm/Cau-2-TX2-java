package org.example.javafx_tour;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.util.List;

public class MainApp extends Application {
    private TourManager manager = new TourManagerImpl();
    private TableView<Tour> table = new TableView<>();

    // Vùng chứa form thay đổi linh hoạt (Dynamic Form Area)
    private VBox dynamicFormArea = new VBox(15);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        setupTable();

        // ==========================================
        // KHU VỰC 1: THANH TÌM KIẾM & SẮP XẾP (Live)
        // ==========================================
        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Gõ tên hoặc điểm đến...");
        txtSearch.setPrefWidth(200);
        // TÌM KIẾM LIVE: Tự lọc ngay khi gõ
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null || newVal.trim().isEmpty()) {
                refreshTable(manager.getAllTours());
            } else {
                refreshTable(manager.searchTour(newVal));
            }
        });

        ComboBox<String> cbSort = new ComboBox<>();
        cbSort.getItems().addAll("Giá Tăng dần", "Giá Giảm dần");
        cbSort.setValue("Giá Tăng dần");
        // SẮP XẾP LIVE: Tự động sắp xếp ngay khi chọn
        cbSort.setOnAction(e -> {
            boolean isAsc = cbSort.getValue().equals("Giá Tăng dần");
            refreshTable(manager.sortedTour(isAsc));
        });

        HBox searchSortBox = new HBox(10, new Label("Tìm kiếm:"), txtSearch, new Label("Sắp xếp:"), cbSort);
        searchSortBox.setPadding(new Insets(10));
        searchSortBox.setStyle("-fx-background-color: #f0f0f0;");

        // ==========================================
        // KHU VỰC 2: CÁC NÚT CHỨC NĂNG & FORM ĐỘNG
        // ==========================================
        Button btnAdd = new Button("Thêm Tour Mới");
        Button btnEdit = new Button("Sửa Tour");
        Button btnDelete = new Button("Xóa Tour");

        // Style cho nút bấm
        btnAdd.setStyle("-fx-base: #a4e5a0;");
        btnEdit.setStyle("-fx-base: #a0d8e5;");
        btnDelete.setStyle("-fx-base: #e5a0a0;");

        HBox actionButtons = new HBox(10, btnAdd, btnEdit, btnDelete);

        // Gắn sự kiện để hiển thị form tương ứng
        btnAdd.setOnAction(e -> showAddForm());
        btnEdit.setOnAction(e -> showEditForm());
        btnDelete.setOnAction(e -> showDeleteForm());

        VBox rightPanel = new VBox(15, actionButtons, new Separator(), dynamicFormArea);
        rightPanel.setPadding(new Insets(10));
        rightPanel.setPrefWidth(350);

        // ==========================================
        // BỐ CỤC CHÍNH (BORDER PANE)
        // ==========================================
        BorderPane root = new BorderPane();
        root.setTop(searchSortBox); // Tìm kiếm, sắp xếp để trên cùng
        root.setCenter(table);      // Bảng ở giữa
        root.setRight(rightPanel);  // Các nút và form nằm bên phải

        // Khởi tạo bảng với dữ liệu ban đầu và hiển thị sẵn form Thêm
        refreshTable(manager.getAllTours());
        showAddForm();

        Scene scene = new Scene(root, 1050, 550);
        stage.setScene(scene);
        stage.setTitle("Quản Lý Tour Du Lịch - Giao Diện Động");
        stage.show();
    }

    // ==========================================
    // CÁC HÀM HIỂN THỊ FORM (DYNAMIC FORMS)
    // ==========================================

    // 1. FORM THÊM
    private void showAddForm() {
        dynamicFormArea.getChildren().clear(); // Xóa form cũ

        Label lblTitle = new Label("--- THÊM TOUR MỚI ---");
        lblTitle.setFont(Font.font("System", FontWeight.BOLD, 14));

        TextField txtId = new TextField(); txtId.setPromptText("Nhập ID");
        TextField txtName = new TextField(); txtName.setPromptText("Tên Tour");
        TextField txtPrice = new TextField(); txtPrice.setPromptText("Giá");
        TextField txtTotal = new TextField(); txtTotal.setPromptText("Số lượng");
        TextField txtDuration = new TextField(); txtDuration.setPromptText("Số ngày");
        TextField txtDes = new TextField(); txtDes.setPromptText("Điểm đến");
        TextField txtTransport = new TextField(); txtTransport.setPromptText("Phương tiện");

        GridPane form = new GridPane();
        form.setHgap(10); form.setVgap(10);
        form.add(new Label("ID:"), 0, 0); form.add(txtId, 1, 0);
        form.add(new Label("Tên:"), 0, 1); form.add(txtName, 1, 1);
        form.add(new Label("Giá:"), 0, 2); form.add(txtPrice, 1, 2);
        form.add(new Label("Số lượng:"), 0, 3); form.add(txtTotal, 1, 3);
        form.add(new Label("Số ngày:"), 0, 4); form.add(txtDuration, 1, 4);
        form.add(new Label("Điểm đến:"), 0, 5); form.add(txtDes, 1, 5);
        form.add(new Label("Phương tiện:"), 0, 6); form.add(txtTransport, 1, 6);

        Button btnSubmitAdd = new Button("Xác nhận Thêm");
        btnSubmitAdd.setStyle("-fx-base: #4CAF50; -fx-text-fill: white;");

        btnSubmitAdd.setOnAction(e -> {
            try {
                Tour t = new Tour(txtId.getText(), txtName.getText(), Double.parseDouble(txtPrice.getText()),
                        Integer.parseInt(txtTotal.getText()), Integer.parseInt(txtDuration.getText()),
                        txtDes.getText(), txtTransport.getText());

                if (manager.addTour(t)) {
                    showAlert(Alert.AlertType.INFORMATION, "Thành công", "Đã thêm Tour thành công!");
                    refreshTable(manager.getAllTours());
                    showAddForm(); // Reset form
                } else {
                    showAlert(Alert.AlertType.ERROR, "Thất bại", "Trùng ID. Không thể thêm!");
                }
            } catch (Exception ex) {
                showAlert(Alert.AlertType.WARNING, "Lỗi dữ liệu", "Giá, Số lượng, Số ngày phải là số hợp lệ!");
            }
        });

        dynamicFormArea.getChildren().addAll(lblTitle, form, btnSubmitAdd);
    }

    // 2. FORM SỬA (Nhập ID -> Tìm -> Hiện form)
    private void showEditForm() {
        dynamicFormArea.getChildren().clear();

        Label lblTitle = new Label("--- SỬA THÔNG TIN TOUR ---");
        lblTitle.setFont(Font.font("System", FontWeight.BOLD, 14));

        TextField txtIdFind = new TextField();
        txtIdFind.setPromptText("Nhập ID cần sửa...");
        Button btnFind = new Button("Tìm");

        HBox findBox = new HBox(10, txtIdFind, btnFind);
        VBox editFormContainer = new VBox(10); // Khu vực để chứa form thông tin sau khi tìm thấy

        // Nút Tìm ID
        btnFind.setOnAction(e -> {
            String idToFind = txtIdFind.getText().trim();
            Tour foundTour = manager.getAllTours().stream()
                    .filter(t -> t.getProduct_id().equalsIgnoreCase(idToFind))
                    .findFirst().orElse(null);

            if (foundTour == null) {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không tìm thấy Tour với ID: " + idToFind);
                editFormContainer.getChildren().clear();
            } else {
                // TÌM THẤY -> HIỆN FORM VỚI DỮ LIỆU CŨ
                editFormContainer.getChildren().clear();

                TextField txtName = new TextField(foundTour.getProduct_name());
                TextField txtPrice = new TextField(String.valueOf(foundTour.getProduct_price()));
                TextField txtTotal = new TextField(String.valueOf(foundTour.getProduct_total()));
                TextField txtDuration = new TextField(String.valueOf(foundTour.getDuration()));
                TextField txtDes = new TextField(foundTour.getDestination());
                TextField txtTransport = new TextField(foundTour.getTransport());

                GridPane form = new GridPane();
                form.setHgap(10); form.setVgap(10);
                form.add(new Label("Tên (mới):"), 0, 1); form.add(txtName, 1, 1);
                form.add(new Label("Giá:"), 0, 2); form.add(txtPrice, 1, 2);
                form.add(new Label("Số lượng:"), 0, 3); form.add(txtTotal, 1, 3);
                form.add(new Label("Số ngày:"), 0, 4); form.add(txtDuration, 1, 4);
                form.add(new Label("Điểm đến:"), 0, 5); form.add(txtDes, 1, 5);
                form.add(new Label("Phương tiện:"), 0, 6); form.add(txtTransport, 1, 6);

                Button btnSubmitEdit = new Button("Lưu Cập Nhật");
                btnSubmitEdit.setStyle("-fx-base: #2196F3; -fx-text-fill: white;");

                btnSubmitEdit.setOnAction(ev -> {
                    try {
                        Tour newTourInfo = new Tour(foundTour.getProduct_id(), txtName.getText(),
                                Double.parseDouble(txtPrice.getText()), Integer.parseInt(txtTotal.getText()),
                                Integer.parseInt(txtDuration.getText()), txtDes.getText(), txtTransport.getText());

                        if (manager.editTour(newTourInfo)) {
                            showAlert(Alert.AlertType.INFORMATION, "Thành công", "Đã cập nhật thông tin!");
                            refreshTable(manager.getAllTours());
                            showEditForm(); // Reset về dạng chờ tìm ID
                        }
                    } catch (Exception ex) {
                        showAlert(Alert.AlertType.WARNING, "Lỗi dữ liệu", "Vui lòng nhập số hợp lệ.");
                    }
                });

                editFormContainer.getChildren().addAll(new Separator(), form, btnSubmitEdit);
            }
        });

        dynamicFormArea.getChildren().addAll(lblTitle, new Label("Nhập ID của Tour muốn sửa:"), findBox, editFormContainer);
    }

    // 3. FORM XÓA
    private void showDeleteForm() {
        dynamicFormArea.getChildren().clear();

        Label lblTitle = new Label("--- XÓA TOUR ---");
        lblTitle.setFont(Font.font("System", FontWeight.BOLD, 14));
        lblTitle.setStyle("-fx-text-fill: red;");

        TextField txtIdDel = new TextField();
        txtIdDel.setPromptText("Nhập ID cần xóa...");
        Button btnConfirmDel = new Button("Xác nhận Xóa");
        btnConfirmDel.setStyle("-fx-base: #f44336; -fx-text-fill: white;");

        btnConfirmDel.setOnAction(e -> {
            String idToDel = txtIdDel.getText().trim();
            // Xóa sẽ trả về true nếu tìm thấy và xóa, false nếu ID không tồn tại
            if (manager.delTour(idToDel)) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", "Đã xóa Tour thành công!");
                refreshTable(manager.getAllTours());
                txtIdDel.clear();
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không tìm thấy Tour với ID: " + idToDel);
            }
        });

        dynamicFormArea.getChildren().addAll(lblTitle, new Label("Nhập ID của Tour muốn xóa vĩnh viễn:"), txtIdDel, btnConfirmDel);
    }

    // ==========================================
    // CÁC HÀM TIỆN ÍCH
    // ==========================================

    private void setupTable() {
        TableColumn<Tour, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("product_id"));

        TableColumn<Tour, String> colName = new TableColumn<>("Tên Tour");
        colName.setCellValueFactory(new PropertyValueFactory<>("product_name"));

        TableColumn<Tour, Double> colPrice = new TableColumn<>("Giá");
        colPrice.setCellValueFactory(new PropertyValueFactory<>("product_price"));

        TableColumn<Tour, Integer> colTotal = new TableColumn<>("Slots");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("product_total"));

        TableColumn<Tour, Integer> colDuration = new TableColumn<>("Số ngày");
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));

        TableColumn<Tour, String> colDes = new TableColumn<>("Điểm đến");
        colDes.setCellValueFactory(new PropertyValueFactory<>("destination"));

        TableColumn<Tour, String> colTransport = new TableColumn<>("Phương tiện");
        colTransport.setCellValueFactory(new PropertyValueFactory<>("transport"));

        table.getColumns().addAll(colId, colName, colPrice, colTotal, colDuration, colDes, colTransport);
    }

    private void refreshTable(List<Tour> list) {
        table.getItems().clear();
        table.getItems().addAll(list);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}