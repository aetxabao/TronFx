module edu.masanz.da.prog.tronfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.masanz.da.prog.tronfx to javafx.fxml;
    exports edu.masanz.da.prog.tronfx;
}