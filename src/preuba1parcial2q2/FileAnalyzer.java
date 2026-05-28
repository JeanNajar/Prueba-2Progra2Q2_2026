package preuba1parcial2q2;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileAnalyzer extends JFrame {

    private JTextField pathField;
    private JTextField searchField;
    private JTextArea resultArea;
    private JButton analyzeBtn;
    private JButton searchBtn;
    private JButton browseBtn;

    private int countTxt = 0;
    private int countJava = 0;
    private int countPdf = 0;
    private int countOther = 0;

    public FileAnalyzer() {
        setTitle("AnalizadorDeArchivos");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        initComponents();
    }

    private void initComponents() {
        Color bg = new Color(12, 12, 12);
        Color panel = new Color(24, 24, 24);
        Color accent = new Color(90, 90, 90);
        Color accent2 = new Color(60, 60, 60);
        Color textCol = new Color(230, 230, 230);
        Color fieldBg = new Color(18, 18, 18);
        Font mono = new Font("Times New Roman", Font.PLAIN, 13);
        Font labelFont = new Font("Times New Roman", Font.BOLD, 12);

        getContentPane().setBackground(bg);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel();
        topPanel.setBackground(bg);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(new EmptyBorder(15, 15, 5, 15));

        JLabel title = new JLabel("  ANALIZADOR DE ARCHIVOS");
        title.setFont(new Font("Times New Roman", Font.BOLD, 20));
        title.setForeground(accent);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(15));

        JLabel pathLabel = new JLabel("Directorio raíz:");
        pathLabel.setFont(labelFont);
        pathLabel.setForeground(textCol);
        pathLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        topPanel.add(pathLabel);
        topPanel.add(Box.createVerticalStrut(5));

        JPanel pathRow = new JPanel(new BorderLayout(6, 0));
        pathRow.setBackground(bg);
        pathRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        pathRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        pathField = new JTextField();
        styleField(pathField, fieldBg, textCol, mono);
        pathRow.add(pathField, BorderLayout.CENTER);

        browseBtn = new JButton("Buscar");
        styleButton(browseBtn, new Color(55, 65, 90), textCol);
        browseBtn.setPreferredSize(new Dimension(90, 35));
        pathRow.add(browseBtn, BorderLayout.EAST);
        topPanel.add(pathRow);
        topPanel.add(Box.createVerticalStrut(12));

        JLabel searchLabel = new JLabel("Texto de búsqueda:");
        searchLabel.setFont(labelFont);
        searchLabel.setForeground(textCol);
        searchLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        topPanel.add(searchLabel);
        topPanel.add(Box.createVerticalStrut(5));

        searchField = new JTextField();
        styleField(searchField, fieldBg, textCol, mono);
        searchField.setAlignmentX(Component.LEFT_ALIGNMENT);
        searchField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        topPanel.add(searchField);
        topPanel.add(Box.createVerticalStrut(12));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setBackground(bg);
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        analyzeBtn = new JButton("Contar por Extensión");
        styleButton(analyzeBtn, accent, new Color(10, 10, 20));
        analyzeBtn.setPreferredSize(new Dimension(180, 36));

        searchBtn = new JButton("Buscar Archivos");
        styleButton(searchBtn, accent2, new Color(10, 10, 20));
        searchBtn.setPreferredSize(new Dimension(150, 36));

        JButton clearBtn = new JButton("Limpiar");
        styleButton(clearBtn, new Color(55, 65, 90), textCol);
        clearBtn.setPreferredSize(new Dimension(90, 36));

        btnRow.add(analyzeBtn);
        btnRow.add(searchBtn);
        btnRow.add(clearBtn);
        topPanel.add(btnRow);

        add(topPanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setBackground(panel);
        resultArea.setForeground(textCol);
        resultArea.setFont(mono);
        resultArea.setEditable(false);
        resultArea.setMargin(new Insets(12, 12, 12, 12));
        resultArea.setText("Ingresa un directorio y selecciona una acción\n");
        resultArea.setCaretColor(accent);

        JScrollPane scroll = new JScrollPane(resultArea);
        scroll.getViewport().setBackground(panel);
        scroll.setBackground(panel);
        scroll.setBorder(new CompoundBorder(
                new EmptyBorder(0, 15, 15, 15),
                BorderFactory.createLineBorder(new Color(25, 25, 25), 1)
        ));
        scroll.getVerticalScrollBar().setBackground(panel);
        scroll.getHorizontalScrollBar().setBackground(panel);
        add(scroll, BorderLayout.CENTER);

        browseBtn.addActionListener(e -> browseDirectory());
        analyzeBtn.addActionListener(e -> runCount());
        searchBtn.addActionListener(e -> runSearch());
        clearBtn.addActionListener(e -> resultArea.setText(""));
    }

    private void styleField(JTextField f, Color bg, Color fg, Font font) {
        f.setBackground(bg);
        f.setForeground(fg);
        f.setFont(font);
        f.setCaretColor(fg);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 100), 1),
                new EmptyBorder(5, 8, 5, 8)
        ));
    }

    private void styleButton(JButton b, Color bg, Color fg) {
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(new Font("Times New Roman", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void browseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            pathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private boolean validateDirectory(String path) {
        if (path == null || path.trim().isEmpty()) {
            showError("Por favor ingresa una ruta.");
            return false;
        }
        File dir = new File(path.trim());
        if (!dir.exists()) {
            showError("La ruta no existe en el sistema de archivos.");
            return false;
        }
        if (!dir.isDirectory()) {
            showError("La ruta no corresponde a un directorio válido.");
            return false;
        }
        return true;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error de validación", JOptionPane.ERROR_MESSAGE);
    }

    private void runCount() {
        String path = pathField.getText().trim();
        if (!validateDirectory(path)) {
            return;
        }

        countTxt = 0;
        countJava = 0;
        countPdf = 0;
        countOther = 0;

        contarArchivos(new File(path));

        StringBuilder sb = new StringBuilder();
        sb.append("CONTEO DE ARCHIVOS POR EXTENSIÓN \n");
        sb.append("Directorio: ").append(path).append("\n\n");
        sb.append(String.format("  TXT   : %d archivo(s)\n", countTxt));
        sb.append(String.format("  JAVA  : %d archivo(s)\n", countJava));
        sb.append(String.format("  PDF   : %d archivo(s)\n", countPdf));
        sb.append(String.format("  OTROS : %d archivo(s)\n", countOther));
        sb.append("\n  Total : ").append(countTxt + countJava + countPdf + countOther).append(" archivo(s)\n");
    

        resultArea.setText(sb.toString());
    }

    private void contarArchivos(File directorio) {
        File[] contenido = directorio.listFiles();
        if (contenido == null) {
            return;
        }

        for (File archivo : contenido) {
            if (archivo.isDirectory()) {
                contarArchivos(archivo);
            } else {
                clasificarArchivo(archivo.getName());
            }
        }
    }

    private void clasificarArchivo(String nombre) {
        int punto = nombre.lastIndexOf('.');
        if (punto == -1) {
            countOther++;
            return;
        }
        String ext = nombre.substring(punto + 1).toLowerCase();
        switch (ext) {
            case "txt":
                countTxt++;
                break;
            case "java":
                countJava++;
                break;
            case "pdf":
                countPdf++;
                break;
            default:
                countOther++;
                break;
        }
    }

    private void runSearch() {
        String path = pathField.getText().trim();
        if (!validateDirectory(path)) {
            return;
        }

        String texto = searchField.getText().trim();
        if (texto.isEmpty()) {
            showError("Por favor ingresa un texto de búsqueda.");
            return;
        }

        List<String> resultados = new ArrayList<>();
        buscarArchivos(new File(path), texto.toLowerCase(), resultados);

        StringBuilder sb = new StringBuilder();
        sb.append(" BÚSQUEDA DE ARCHIVOS \n");
        sb.append("Directorio : ").append(path).append("\n");
        sb.append("Búsqueda   : \"").append(texto).append("\"\n\n");

        if (resultados.isEmpty()) {
            sb.append("No se encontraron archivos que coincidan con los criterios.\n");
        } else {
            sb.append("Archivos encontrados (").append(resultados.size()).append("):\n\n");
            for (String ruta : resultados) {
                sb.append("  ").append(ruta).append("\n");
            }
        }
        sb.append("\n");

        resultArea.setText(sb.toString());
    }

    private void buscarArchivos(File directorio, String textoBusqueda, List<String> resultados) {
        File[] contenido = directorio.listFiles();
        if (contenido == null) {
            return;
        }

        for (File archivo : contenido) {
            if (archivo.isDirectory()) {
                buscarArchivos(archivo, textoBusqueda, resultados);
            } else {
                if (archivo.getName().toLowerCase().contains(textoBusqueda)) {
                    resultados.add(archivo.getAbsolutePath());
                }
            }
        }
    }
}
