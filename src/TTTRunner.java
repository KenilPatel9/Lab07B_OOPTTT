public class TTTRunner {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            TTTGUI gui = new TTTGUI();
            gui.setVisible(true);
        });
    }
}
