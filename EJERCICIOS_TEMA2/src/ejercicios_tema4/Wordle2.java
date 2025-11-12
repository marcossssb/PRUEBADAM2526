package ejercicios_tema4;

import javax.swing.*;
import javax.swing.text.PlainDocument;
import java.awt.*;
import java.util.Objects;
import java.util.Scanner;

public class Wordle2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] palabras = {
                "coche", "perro", "gatos", "luzco", "salta",
                "nubes", "raton", "piano", "verde", "fluir",
                "tigre", "llave", "silla", "campo", "reloj",
                "plaza", "bravo", "grito", "nieve", "lento",
                "duros", "fuego", "tocar", "vacas", "poder",
                "carta", "barco", "lucha", "mover", "pista",
                "rueda", "sueño", "tarde", "votar", "zorro",
                "banco", "cielo", "dicho", "extra", "golpe",
                "huevo", "jugar", "kilos", "limon", "miedo",
                "nacer", "ojala", "pagar", "quema", "robar"
        };
        String palabraClave = palabras[(int) (Math.random() * palabras.length)];
        System.out.println(palabraClave);

        ImageIcon tick = new ImageIcon(new ImageIcon(Wordle2.class.getResource("/img/tick.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
        ImageIcon duda = new ImageIcon(new ImageIcon(Wordle2.class.getResource("/img/amarillo.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));

        ImageIcon cruz = new ImageIcon(new ImageIcon(Wordle2.class.getResource("/img/cruz.png")).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
        JFrame frame = new JFrame("Wordle");

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        JPanel panelResult = new JPanel();

        panel.setBackground(new Color(30, 36, 46)); // azul claro
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 40));
        panelResult.setBackground(new Color(30, 36, 46)); // azul claro
        panelResult.setLayout(new BoxLayout(panelResult, BoxLayout.Y_AXIS));
        panelResult.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inputPanel.setBackground(new Color(30, 36, 46));
        JTextField[] letras = new JTextField[5];
        JButton enviar = new JButton("Enviar");
        for (int i = 0; i < 5; i++) {
            letras[i] = new JTextField(5);
            letras[i].setFont(new Font("Arial", Font.PLAIN, 30)); // texto más grande
            letras[i].setForeground(new Color(255, 255, 255, 255));
            letras[i].setOpaque(false); // hace que el fondo sea transparente
            letras[i].setBackground(new Color(0, 0, 0, 0)); // por si acaso, fondo invisible
            letras[i].setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(255, 255, 255, 120) // blanco semitransparente
            )); // solo línea abajo
            letras[i].setHorizontalAlignment(JTextField.CENTER);
            int index = i;
            //chati z
            letras[i].setDocument(new javax.swing.text.PlainDocument() {
                public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                    if (getLength() + str.length() <= 1) {
                        super.insertString(offs, str.toUpperCase(), a);
                        if (index < letras.length - 1) {
                            letras[index + 1].requestFocus();
                        }
                    }
                }
            });
            letras[i].addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyPressed(java.awt.event.KeyEvent e) {
                    if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                        enviar.doClick(); // simula clic en el botón
                    }
                    if (e.getKeyCode() == java.awt.event.KeyEvent.VK_BACK_SPACE) {
                        if (letras[index].getText().isEmpty() && index > 0) {
                            letras[index - 1].requestFocus(); // solo si no estás en la primera
                        }

                    }
                }
            });

            inputPanel.add(letras[i]);
        }


        JTextField input = new JTextField(30);
        input.setFont(new Font("Arial", Font.PLAIN, 30)); // texto más grande
        input.setForeground(new Color(255, 255, 255, 255));
        input.setOpaque(false); // hace que el fondo sea transparente
        input.setBackground(new Color(0, 0, 0, 0)); // por si acaso, fondo invisible
        input.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(255, 255, 255, 120) // blanco semitransparente
        )); // solo línea abajo
        input.setHorizontalAlignment(JTextField.CENTER);


        enviar.setFont(new Font("Arial", Font.PLAIN, 16)); // texto más grande
        enviar.setForeground(Color.WHITE);                // texto blanco
        enviar.setBackground(new Color(50, 60, 70));      // fondo gris oscuro
        enviar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.gray, 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panel.add(inputPanel);
        panel.add(enviar);

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.NORTH);
        frame.add(panelResult, BorderLayout.CENTER);


        frame.setVisible(true);

        // Acción con el enter
        // Acción al pulsar el botón
        enviar.addActionListener(e -> {

            JPanel filaEmojis = new JPanel();
            filaEmojis.setLayout(new FlowLayout(FlowLayout.CENTER, 100, 0));
            filaEmojis.setBackground(new Color(30, 36, 46));
            JPanel intentoPanel = new JPanel();
            intentoPanel.setLayout(new BoxLayout(intentoPanel, BoxLayout.Y_AXIS));
            intentoPanel.setBackground(new Color(30, 36, 46));
            intentoPanel.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 20));
            StringBuilder palabraBuilder = new StringBuilder();
            for (JTextField campo : letras) {
                palabraBuilder.append(campo.getText());
            }
            String palabra = palabraBuilder.toString().toLowerCase();
            JLabel emoji;

            if (panelResult.getComponentCount() > 5) {
                panelResult.remove(0); // esto elimina el primero
            }
            JLabel acertaste;
            if (palabraClave.equals(palabra)) {
                panelResult.removeAll();
                panelResult.add(intentoPanel);
                panelResult.revalidate(); // recalcula el layout
                panelResult.repaint();
                System.out.println("\nAcertaste");
                acertaste = new JLabel("HAS ACERTADO!!!");
                acertaste.setFont(new Font("Arial", Font.BOLD, 100));
                acertaste.setForeground(Color.GREEN);
                acertaste.setAlignmentX(Component.CENTER_ALIGNMENT);
                acertaste.setBorder(BorderFactory.createEmptyBorder(350, 0, 0, 0)); // espacio arriba del mensaje
                intentoPanel.add(acertaste);

            } else {
                for (int i = 0; i < palabra.length(); i++) {

                    char letra = palabra.charAt(i);
                    char letraClave = palabraClave.charAt(i);
                    if (letra == letraClave) {
                        emoji = new JLabel(tick);

                    } else if (palabraClave.indexOf(letra) != -1) {
                        emoji = new JLabel(duda);

                    } else {
                        emoji = new JLabel(cruz);

                    }

                    emoji.setFont(emoji.getFont().deriveFont(32f));

                    filaEmojis.add(emoji);
                }
                intentoPanel.add(Box.createVerticalStrut(1));
                intentoPanel.add(filaEmojis);
            }

            panelResult.add(intentoPanel);
            panelResult.revalidate(); // recalcula el layout
            panelResult.repaint();

            for (JTextField campo : letras) {
                campo.setText("");
            }
            letras[0].requestFocus(); // vuelve al primer campo

        });

        frame.setVisible(true);


    }

    public static void error(String p) {
        if (p.length() > 5) {
            System.out.print("Error. Solo puede tener cinco letras");
        }
    }
}
