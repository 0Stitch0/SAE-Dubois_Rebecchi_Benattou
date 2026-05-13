module universite_paris8.iut.mdubois.killer_princess {
    requires javafx.controls;
    requires javafx.fxml;

    opens universite_paris8.iut.mdubois.killer_princess to javafx.fxml;

    opens universite_paris8.iut.mdubois.killer_princess.Controleur to javafx.fxml;

    exports universite_paris8.iut.mdubois.killer_princess;
}