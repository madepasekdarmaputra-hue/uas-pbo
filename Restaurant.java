import java.util.ArrayList;

public class Restaurant {

    private ArrayList<MenuItem> menu =
            new ArrayList<>();

    public void tambahMenu(MenuItem item) {
        menu.add(item);
    }

    public ArrayList<MenuItem> getMenu() {
        return menu;
    }

    public void tampilMenu() {

        System.out.println(
                "\n===== MENU =====");

        for (int i = 0;
             i < menu.size();
             i++) {

            System.out.println(
                    (i + 1) + ". " +
                    menu.get(i).getNama() +
                    " - Rp" +
                    menu.get(i).getHarga() +
                    " (Stok : " +
                    menu.get(i).getStok() +
                    ")");
        }
    }
}