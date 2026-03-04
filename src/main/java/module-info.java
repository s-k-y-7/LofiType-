module com.example.lofitype {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lofitype to javafx.fxml;
    exports com.example.lofitype;
}