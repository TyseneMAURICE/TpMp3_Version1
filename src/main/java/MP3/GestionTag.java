package MP3;


import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class GestionTag {
    private Tag tag;
    private Path fichierCourant;


    public GestionTag(Path path) {
        this.fichierCourant = path;
        tag = new Tag();
    }

    public void LireTag() throws IOException {
        byte []tab = new byte[128];
        InputStream is = Files.newInputStream(fichierCourant);
        DataInputStream dis = new DataInputStream(is);
        dis.skipBytes((int)(Files.size(fichierCourant)-128));
        dis.read(tab);
        dis.close();
        is.close();


        if(!(new String(tab,0,3).equals("TAG")))return;
            tag.setTitre(new String(tab,3,30));
            tag.setArtiste(new String(tab,33,30));
            tag.setAlbum(new String(tab,63,30));
            tag.setAnnee(new String(tab,93,4));
            System.out.println(new String (tag.getTitre() + tag.getAlbum() + "  " + tag.getAnnee() + "  " +  tag.getArtiste()).replaceAll("\u0000"," "));
    }
}
