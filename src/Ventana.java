import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {

    private JPanel ventana;
    private JButton btn1;
    private JButton btn2;
    private JButton btn3;
    private JButton btn4;
    private JButton btn5;
    private JButton btn6;
    private JButton btn7;
    private JButton btn8;
    private JButton btn9;
    private JTabbedPane tabbedPane1;
    private JButton btnReiniciar;
    private JLabel lblEstado;

    private JuegoTresEnRaya juego;

    public Ventana() {

        juego = new JuegoTresEnRaya();

        setContentPane(ventana);
        setTitle("Tres en Raya - Minimax");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblEstado.setText("Tu turno (X)");

        asignarEventos();

        btnReiniciar.addActionListener(e -> {
            dispose();
            new Ventana().setVisible(true);
        });
    }

    private void asignarEventos() {

        conectar(btn1, 0, 0);
        conectar(btn2, 0, 1);
        conectar(btn3, 0, 2);

        conectar(btn4, 1, 0);
        conectar(btn5, 1, 1);
        conectar(btn6, 1, 2);

        conectar(btn7, 2, 0);
        conectar(btn8, 2, 1);
        conectar(btn9, 2, 2);
    }

    private void conectar(JButton boton, int fila, int columna) {

        boton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if (!boton.getText().equals("")) {
                    return;
                }

                boton.setText("X");

                juego.hacerMovimiento(fila, columna, 'X');

                verificarFin();

                if (juego.verificarGanador() == ' '
                        && !juego.tableroLleno()) {

                    int[] mov = juego.mejorMovimientoIA();

                    juego.hacerMovimiento(
                            mov[0],
                            mov[1],
                            'O');

                    actualizarTablero();

                    verificarFin();
                }
            }
        });
    }

    private void actualizarTablero() {

        char[][] t = juego.getTablero();

        JButton[][] botones = {
                {btn1, btn2, btn3},
                {btn4, btn5, btn6},
                {btn7, btn8, btn9}
        };

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (t[i][j] != ' ') {

                    botones[i][j].setText(
                            String.valueOf(t[i][j]));
                }
            }
        }
    }

    // NUEVO MÉTODO: Bloquea todas las casillas del tablero
    private void bloquearTablero() {
        JButton[][] botones = {
                {btn1, btn2, btn3},
                {btn4, btn5, btn6},
                {btn7, btn8, btn9}
        };

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j].setEnabled(false); // Inhabilita el botón por completo
            }
        }
    }

    // MÉTODO MODIFICADO: Llama al bloqueador cuando hay un estado terminal
    private void verificarFin() {

        char ganador = juego.verificarGanador();

        if (ganador == 'X') {
            lblEstado.setText("¡Ganaste!");
            bloquearTablero();
        } else if (ganador == 'O') {
            lblEstado.setText("La IA ganó");
            bloquearTablero();
        } else if (juego.tableroLleno()) {
            lblEstado.setText("Empate");
            bloquearTablero();
        } else {
            lblEstado.setText("Tu turno (X)");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Ventana().setVisible(true);
        });
    }
}