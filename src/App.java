import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
      
        int LarguraBorda = 360;
        int AlturaBorda = 640;

        JFrame janela = new JFrame("Flappy Bird");
        // Removi o primeiro setVisible(true) daqui
        
        janela.setSize(LarguraBorda, AlturaBorda);
        janela.setLocationRelativeTo(null);
        janela.setResizable(false);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FlappyBird flappyBird = new FlappyBird();
        janela.add(flappyBird);
        janela.pack(); // O pack ajusta o tamanho da janela ao tamanho do painel
        
        // Solicita o foco para o painel do jogo antes de mostrar a janela
        flappyBird.requestFocus(); 
        
        janela.setVisible(true); // Deixe para mostrar a janela apenas no final
    }
}