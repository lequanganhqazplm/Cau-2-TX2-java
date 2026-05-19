module org.example.javafx_tour {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.javafx_tour to javafx.fxml;
    exports org.example.javafx_tour;
}