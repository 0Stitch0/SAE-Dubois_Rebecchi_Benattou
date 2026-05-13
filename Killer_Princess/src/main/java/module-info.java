module universite_paris8.iut.mdubois.killer_princess {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens universite_paris8.iut.mdubois.killer_princess to javafx.fxml;
    exports universite_paris8.iut.mdubois.killer_princess;
}