package fr.btsciel.tp_mp3;

import MP3.GestionTag;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    public Button buttonFichier;
    public Label labelCheminComplet;
    public Label labelNomFichier;
    public Button BoutonPlay;
    public Button BoutonStop;
    private MediaPlayer mediaPlayer;
    private Media media;
    private Path path;
    GestionTag  gestionTag;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        buttonFichier.setOnAction((e) -> {ouvrrirFichier();});
        BoutonPlay.setOnAction((e) -> {play();});
        BoutonStop.setOnAction(event ->{stop();});
    }

    private void stop() {
        mediaPlayer.stop();
        BoutonPlay.setDisable(false);
        BoutonStop.setDisable(true);
    }

    private void play() {
        media = new  Media(path.toAbsolutePath().toUri().toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.play();
        BoutonPlay.setDisable(true);
        BoutonStop.setDisable(false);
    }

    private void ouvrrirFichier() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choisir un fichier");
        fileChooser.setInitialDirectory(new File("./assets/mp3"));
        File fichierSelectionner = fileChooser.showOpenDialog(null);
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Pour MP3", "*.mp3"));
        labelCheminComplet.setText(fichierSelectionner.getAbsolutePath());
        labelNomFichier.setText(fichierSelectionner.getName());
        BoutonPlay.setDisable(false);
        path = fichierSelectionner.toPath();
        gestionTag = new GestionTag(path);
        try {
            gestionTag.LireTag();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}