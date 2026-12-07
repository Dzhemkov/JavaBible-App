module com.example.projectorz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projectorz to javafx.fxml;
    exports com.example.projectorz;
}