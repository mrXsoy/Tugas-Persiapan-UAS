package main;
import view.MenuUser;
public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new MenuUser().setVisible(true);
        });

    }
}