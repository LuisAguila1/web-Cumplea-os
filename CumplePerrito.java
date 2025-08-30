import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CumplePerrito extends JFrame {
    private JLabel mensaje;
    private JButton boton;

    public CumplePerrito() {
        setTitle("🎉 Feliz Cumpleaños 🐾");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("🎂 ¡Feliz Cumpleaños! 🎂", JLabel.CENTER);
        titulo.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        add(titulo, BorderLayout.NORTH);

        ImageIcon icon = new ImageIcon("pastor.png"); // Pon aquí una imagen de Pastor Alemán en la carpeta
        JLabel imagen = new JLabel(icon, JLabel.CENTER);
        add(imagen, BorderLayout.CENTER);

        JPanel abajo = new JPanel();
        boton = new JButton("🐾 Ver Sorpresa 🐾");
        mensaje = new JLabel("", JLabel.CENTER);

        boton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mensaje.setText("Que tu día esté lleno de alegría y muchas huellitas 🐶❤️");
            }
        });

        abajo.add(boton);
        abajo.add(mensaje);
        add(abajo, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CumplePerrito ventana = new CumplePerrito();
            ventana.setVisible(true);
        });
    }
}