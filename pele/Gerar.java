
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Gerar {
    public static void main(String[] a) throws Exception {
        int[][] rel = new int[64][64];
        int[] px;
        if (a[0].equals("notch")) px = PeleCosmica.notch(rel);
        else {
            BufferedImage b = ImageIO.read(new File(a[1]));
            int[] base = b.getRGB(0, 0, b.getWidth(), b.getHeight(), null, 0, b.getWidth());
            px = PeleCosmica.steve(base, b.getWidth(), b.getHeight(), rel);
        }
        BufferedImage o = new BufferedImage(PeleCosmica.T, PeleCosmica.T, BufferedImage.TYPE_INT_ARGB);
        o.setRGB(0, 0, PeleCosmica.T, PeleCosmica.T, px, 0, PeleCosmica.T);
        ImageIO.write(o, "png", new File(a[2]));
        BufferedImage r = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 64; y++) for (int x = 0; x < 64; x++) { int v = rel[y][x]; r.setRGB(x, y, 0xFF000000 | (v << 16) | (v << 8) | v); }
        ImageIO.write(r, "png", new File(a[3]));
    }
}
