module com.example.userinterfaceassignment {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.userinterfaceassignment to javafx.fxml;
    exports com.example.userinterfaceassignment;
}