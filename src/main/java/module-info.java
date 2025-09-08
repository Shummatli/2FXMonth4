module com.example.fxmonth {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fxmonth to javafx.fxml;
    exports com.example.fxmonth;
}