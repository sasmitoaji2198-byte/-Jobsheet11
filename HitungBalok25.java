public class HitungBalok25 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        int[][] daftarBalok = {
            {4, 3, 5},
            {6, 2, 4},
            {10, 5, 3}
        };

        for (int i = 0; i < daftarBalok.length; i++) {
            int p = daftarBalok[i][0];
            int l = daftarBalok[i][1];
            int t = daftarBalok[i][2];

            int vol = hitungVolume(t, p, l);
            int lp = hitungLuasPermukaanBalok(p, l, t);

            System.out.println("Balok " + (i + 1) + " (p=" + p + ", l=" + l + ", t=" + t + ")");
            System.out.println("  Luas Permukaan : " + lp);
            System.out.println("  Volume         : " + vol);
        }
    }
}