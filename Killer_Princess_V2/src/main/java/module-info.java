module universite_paris8.iut.lrebecchi.killer_princess {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.desktop;

    opens universite_paris8.iut.lrebecchi.killer_princess to javafx.fxml;
    exports universite_paris8.iut.lrebecchi.killer_princess;
    exports universite_paris8.iut.lrebecchi.killer_princess.Controleur;
    opens universite_paris8.iut.lrebecchi.killer_princess.Controleur to javafx.fxml;
}