import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
        int rowCount = 21;
        int collumnCount = 19;
        int tilesize = 32;
       int boardWidth = collumnCount * tilesize;
       int boardHeight = rowCount * tilesize;



        JFrame frame = new JFrame("Pac man");
       // frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    

        PacMan PacmanGame = new PacMan();
        frame.add(PacmanGame);
        frame.pack();
        PacmanGame.requestDefaultFocus();
        frame.setVisible(true);

    }
}
