public class Main2 {
    public static void main(String[] args) {
        for (int hari = 1; hari <= 30; hari++) {
            int jumlah = hari * 1000;
            System.out.println("Hari ke-" + hari + " : " + jumlah);
        }
        System.out.println("Total jumlah menabung selama 30 hari: " + (30 * 1000));
    }
}