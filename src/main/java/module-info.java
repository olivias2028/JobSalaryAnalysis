module com.example.jobsalaryanalysis {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires java.sql;

    opens com.example.jobsalaryanalysis to javafx.fxml;
    exports com.example.jobsalaryanalysis;
}