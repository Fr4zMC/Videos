package vista;

import modelo.Usuario;
import modelo.Comentario;
import modelo.Video;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class VentanaVideo extends JFrame {

    private JTextField txtUsuario;
    private JTextField txtComentario;
    private JTextArea areaComentarios;
    private JButton btnAgregar;

    private Video video;

    public VentanaVideo() {

        Usuario creador = new Usuario("Sensei Alfonso");
        video = new Video("Entrenamiento Ninja", "Tutorial avanzado de lógica de programación.", creador);

        setTitle("YouTube Simulator - " + video.getTitulo());
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelNorte = new JPanel(new BorderLayout());

        JPanel panelReproductor = new JPanel(new GridBagLayout());
        panelReproductor.setBackground(Color.BLACK);
        panelReproductor.setPreferredSize(new Dimension(500, 280));

        JLabel iconoPlay = new JLabel("▶");
        iconoPlay.setForeground(Color.WHITE);
        iconoPlay.setFont(new Font("Arial", Font.BOLD, 50));

        panelReproductor.add(iconoPlay);

        JPanel panelInfoVideo = new JPanel(new GridLayout(2, 1, 5, 5));
        panelInfoVideo.setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel lblTitulo = new JLabel(video.getTitulo());
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel lblDetalles = new JLabel("Subido por: " + video.getAutor().getNombre() + " | " + video.getDescripcion());
        lblDetalles.setForeground(Color.GRAY);

        panelInfoVideo.add(lblTitulo);
        panelInfoVideo.add(lblDetalles);

        panelNorte.add(panelReproductor, BorderLayout.NORTH);
        panelNorte.add(panelInfoVideo, BorderLayout.CENTER);

        add(panelNorte, BorderLayout.NORTH);

        areaComentarios = new JTextArea();
        areaComentarios.setEditable(false);
        areaComentarios.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaComentarios.setLineWrap(true);
        areaComentarios.setWrapStyleWord(true);

        JScrollPane scrollComentarios = new JScrollPane(areaComentarios);
        scrollComentarios.setBorder(BorderFactory.createTitledBorder("Comentarios de la comunidad"));

        add(scrollComentarios, BorderLayout.CENTER);

        JPanel panelFormulario = new JPanel(new BorderLayout(5, 5));
        panelFormulario.setBorder(new EmptyBorder(10, 15, 10, 15));

        JPanel panelInputs = new JPanel(new GridLayout(2, 2, 5, 5));

        panelInputs.add(new JLabel("Tu Usuario:"));
        txtUsuario = new JTextField();
        panelInputs.add(txtUsuario);

        panelInputs.add(new JLabel("Escribe un comentario:"));
        txtComentario = new JTextField();
        panelInputs.add(txtComentario);

        btnAgregar = new JButton("Publicar Comentario");
        btnAgregar.setBackground(new Color(204, 0, 0));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 12));

        panelFormulario.add(panelInputs, BorderLayout.CENTER);
        panelFormulario.add(btnAgregar, BorderLayout.SOUTH);

        add(panelFormulario, BorderLayout.SOUTH);

        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarComentarioLogica();
            }
        });

        actualizarListaComentarios();
    }

    private void agregarComentarioLogica() {
        String nombre = txtUsuario.getText().trim();
        String texto = txtComentario.getText().trim();

        if (nombre.isEmpty() || texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor escribe tu nombre y un comentario.");
            return;
        }

        Usuario usuario = new Usuario(nombre);
        Comentario nuevoComentario = new Comentario(usuario, texto);

        video.agregarComentario(nuevoComentario);

        actualizarListaComentarios();
        txtComentario.setText("");
        txtComentario.requestFocus();
    }

    private void actualizarListaComentarios() {
        areaComentarios.setText("");

        for (Comentario c : video.getComentarios()) {
            areaComentarios.append("@" + c.getAutor().getNombre() + ":\n");
            areaComentarios.append(c.getTexto() + "\n");
            areaComentarios.append("______________________________________\n\n");
        }
    }
}