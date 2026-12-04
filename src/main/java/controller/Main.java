package Controller;

import view.MainMenu;

public class Main
{
    public static void main(String[] args)
    {
        java.awt.EventQueue.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
