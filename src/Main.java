import javax.swing.*;

class Main {
    public static void main(String[] args) {

        MainWindow window = new MainWindow();
        SwingUtilities.invokeLater(() -> window.setVisible(true));

    }
}