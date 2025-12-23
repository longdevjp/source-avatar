package avatar.server;

import avatar.model.GameData;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import static avatar.server.Utils.decodeMapItemFile;
import static avatar.server.Utils.setTimeout;
public class
Avatar {
    private static Thread T;
    public static void main(String[] args) {
        //Utils.decodeMapItemFile();
        //Utils.readTreeInfo();
        Avatar.start();
    }
    public static void start() {
        //getPart insert sql item
        //  for (int i = 2000; i < 6839; i++) {
        //     byte[] dat = Avatar.getFile("res/p/part_"+i+".dat");
        //     Utils.decodeItemDataFile(dat,true);
        //  }
        T = new Thread(() -> {
            System.out.println("Starting Server...");
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("Shutdown Server!");
                ServerManager.stop();
            }));
            ServerManager.init();
            ServerManager.start();
        });
        T.start();
    }
    public static byte[] getFile(String url) {
        try {

            FileInputStream fis = new FileInputStream(url);
            byte[] ab = new byte[fis.available()];
            fis.read(ab, 0, ab.length);
            fis.close();
            return ab;
        } catch (IOException e) {
            return null;
        }
    }
    public static int getFileSize(String url) {
        try {
            FileInputStream fis = new FileInputStream(url);
            int size = fis.available();
            fis.close();
            return size;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    public static void saveFile(String url, byte[] ab) {
        try {
            File f = new File(url);
            if (f.exists()) {
                f.delete();
            }
            f.createNewFile();
            FileOutputStream fos = new FileOutputStream(url);
            fos.write(ab);
            fos.flush();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}