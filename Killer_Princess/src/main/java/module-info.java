module universite_paris8.iut.mdubois.killer_princess {
        requires javafx.controls;
        requires javafx.fxml;
        requires org.controlsfx.controls; // si tu l'utilises

        // Ajoute ces lignes :
        opens universite_paris8.iut.mdubois.killer_princess to javafx.fxml;
        opens universite_paris8.iut.mdubois.killer_princess.controleur to javafx.fxml;

        exports universite_paris8.iut.mdubois.killer_princess;
        }