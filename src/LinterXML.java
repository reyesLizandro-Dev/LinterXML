import java.awt.*;
import java.util.Stack;
import javax.swing.*;
import javax.swing.border.*;
import com.formdev.flatlaf.FlatDarkLaf;

public class LinterXML extends JFrame {

    private JTextArea inputArea;
    private JTextArea outputArea;
    private JButton validarBtn;
    private JButton limpiarBtn;
    private JButton etiquetasBtn;

    public LinterXML() {
        super("LinterXML - Validador de XML");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));
        getContentPane().setForeground(Color.black);

        JLabel titulo = new JLabel("Validador de XML", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setBorder(new EmptyBorder(16, 0, 8, 0));
        add(titulo, BorderLayout.NORTH);
        titulo.setForeground(Color.black);

        JPanel centro = new JPanel(new GridLayout(2, 1, 0, 10));
        centro.setBackground(new Color(255, 245, 245));
        centro.setBorder(new EmptyBorder(0, 16, 0, 16));

        JLabel lblEntrada = new JLabel("Escribe tu documento XML:");
        lblEntrada.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblEntrada.setForeground(Color.black);

        inputArea = new JTextArea(6, 40);
        inputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        inputArea.setLineWrap(true);
        inputArea.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane scrollEntrada = new JScrollPane(inputArea);
        scrollEntrada.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(210, 210, 210)),
                        new EmptyBorder(5, 5, 5, 5)
                )
        );

        JPanel panelEntrada = new JPanel(new BorderLayout(0, 4));
        panelEntrada.setBackground(new Color(245, 245, 245));
        panelEntrada.add(lblEntrada, BorderLayout.NORTH);
        panelEntrada.add(scrollEntrada, BorderLayout.CENTER);

        JLabel lblResultado = new JLabel("Resultado:");
        lblResultado.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblResultado.setForeground(Color.black);

        outputArea = new JTextArea(6, 40);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBorder(new EmptyBorder(8, 8, 8, 8));
        outputArea.setBackground(Color.WHITE);
        outputArea.setForeground(Color.BLACK);
        outputArea.setDisabledTextColor(Color.BLACK);
        JScrollPane scrollSalida = new JScrollPane(outputArea);
        scrollSalida.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(210, 210, 210)),
                        new EmptyBorder(5, 5, 5, 5)
                )
        );

        JPanel panelSalida = new JPanel(new BorderLayout(0, 4));
        panelSalida.setBackground(new Color(245, 245, 245));
        panelSalida.add(lblResultado, BorderLayout.NORTH);
        panelSalida.add(scrollSalida, BorderLayout.CENTER);

        centro.add(panelEntrada);
        centro.add(panelSalida);
        add(centro, BorderLayout.CENTER);

        validarBtn = new JButton("Validar");
        validarBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        validarBtn.setBackground(new Color(59, 130, 246));
        validarBtn.setForeground(Color.black);
        validarBtn.setFocusPainted(false);
        validarBtn.setPreferredSize(new Dimension(110, 36));
        validarBtn.addActionListener(e -> validar());

        limpiarBtn = new JButton("Limpiar");
        limpiarBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        limpiarBtn.setPreferredSize(new Dimension(110, 36));
        limpiarBtn.addActionListener(e -> {
            inputArea.setText("");
            outputArea.setText("");
            outputArea.setBackground(Color.WHITE);
        });

        etiquetasBtn = new JButton("Etiquetas disponibles");
        etiquetasBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        etiquetasBtn.setPreferredSize(new Dimension(180, 36));

        etiquetasBtn.addActionListener(e -> mostrarEtiquetas());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setBackground(new Color(245, 245, 245));
        botones.setBorder(new EmptyBorder(4, 0, 16, 0));
        botones.add(validarBtn);
        botones.add(limpiarBtn);
        botones.add(etiquetasBtn);
        add(botones, BorderLayout.SOUTH);

        estilizarBoton(validarBtn, new Color(59, 130, 246));   // azul
        estilizarBoton(limpiarBtn, new Color(229, 231, 235));  // gris
        estilizarBoton(etiquetasBtn, new Color(167, 139, 250));// morado
    }

    private void mostrarEtiquetas() {
        String info
                = "Etiquetas disponibles para validar:\n\n"
                + "<email>\n"
                + "  Valida correos electronicos.\n\n"
                + "<tel>\n"
                + "  Valida numeros telefonicos de 10 digitos.\n\n"
                + "<nombre>\n"
                + " Valida nombres de la A la Z. \n\n"
                + "<fecha> \n"
                + " Valida fecha con formato dd/mm/aaaa o dd-mm-aaaa. \n\n"
                + "<color> \n"
                + "Valida colores hexadecimales (#RRGGBB de 0 a F).\n\n"
                + "<nocontrol>\n"
                + "Valida numero de control (22520217) o (I22520217).\n\n"
                + "<codigop>"
                + "Valida codigos postales de 5 digitos \n\n"
                + "<hora> "
                + "Valida la hora en el formato de 24hrs \n\n"
                + "<cal> "
                + "Valida califiaciones del 0 al 100";

        JOptionPane.showMessageDialog(
                this,
                info,
                "Etiquetas soportadas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    private void mostrarResultado(String texto, String tipo) {

        outputArea.setText("-> " + texto);

        switch (tipo) {

            case "ok" ->
                outputArea.setBackground(new Color(220, 252, 231));

            case "err" ->
                outputArea.setBackground(new Color(254, 226, 226));

            case "warn" ->
                outputArea.setBackground(new Color(254, 249, 195));
        }
    }

    private void estilizarBoton(JButton btn, Color color) {

        btn.setBackground(color);
        btn.setForeground(Color.black);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 15, 8, 15));
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
    }

    private void validar() {
        // Quitar espacios
        String doc = inputArea.getText();
        int inicio = 0;
        int fin = doc.length() - 1;

        while (inicio <= fin && doc.charAt(inicio) == ' ') {
            inicio++;
        }
        while (fin >= inicio && doc.charAt(fin) == ' ') {
            fin--;
        }

        String docLimpio = "";
        for (int i = inicio; i <= fin; i++) {
            docLimpio += doc.charAt(i);
        }

        // Verificar que no este vacio
        if (docLimpio.isEmpty()) {
            mostrarResultado("Por favor escribe un documento antes de validar.", "warn");
            return;
        }

        // Verificar que tenga al menos un '<' para ser un documento de etiquetas
        boolean tieneEtiqueta = false;
        for (int i = 0; i < docLimpio.length(); i++) {
            if (docLimpio.charAt(i) == '<') {
                tieneEtiqueta = true;
                break;
            }
        }

        if (!tieneEtiqueta) {
            mostrarResultado("El documento no contiene etiquetas validas.", "warn");
            return;
        }
        
        

        // Ejecutar la validacion
        String resultado = ejecutarValidacion(docLimpio);
        if (resultado.equals("Documento valido")) {
            mostrarResultado("->" + resultado, "ok");
        } else {
            mostrarResultado("->" + resultado, "err");
        }
    }

    
    public static String quitarEspacios(String texto) {
        int inicio = 0;
        int fin = texto.length() - 1;
        while (inicio <= fin && texto.charAt(inicio) == ' ') {
            inicio++;
        }
        while (fin >= inicio && texto.charAt(fin) == ' ') {
            fin--;
        }
        String resultado = "";
        for (int i = inicio; i <= fin; i++) {
            resultado += texto.charAt(i);
        }
        return resultado;
    }

    public static String extraerNombre(String eti) {
        String nombre = "";
        for (int i = 0; i < eti.length(); i++) {
            char c = eti.charAt(i);
            if (c == '<' || c == '>' || c == '/') {
                continue;
            }
            nombre += c;
        }
        return nombre;
    }

    public static String validarContenido(String etiqueta, String contenido) {
        switch (etiqueta) {
            case "email" -> {
                if (!contenido.matches("^[A-Za-z0-9._%+-]+@(?:[A-Za-z0-9-]+\\.)+(?:com|org|net|edu|mx|itch|club|studio)(?:\\.mx|\\.site)?$")) {
                    return "Email invalido: \"" + contenido + "\"" +": Error tipo 3";
                }
            }
            case "tel" -> {
                if (!contenido.matches("^(?!0{10}$)\\d{10}$")) {
                    return "Telefono invalido: \"" + contenido + "\" (debe tener 10 digitos): Error tipo 3";
                }
            }
            case "nombre" -> {
                if (!contenido.matches("^[A-Z]{1}[a-z]{1,41}")) {
                    return "Agregue un nombre valido que empiece en mayuscula y las demas en minusculas: Error tipo 3";
                }
            }
            case "fecha" -> {
                if (!contenido.matches("^(0?[1-9]|[12][0-9]|3[01])[-/](0?[1-9]|1[0-2])[-/]([0-9]\\d|[1][9]\\d{2}|[2][01]\\d{2})")) {
                    return "Fecha " + contenido + " Invalida: Error tipo 3";
                }
            }
            case "color" -> {
                if (!contenido.matches("^#([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})$")) {
                    return "Color " + contenido + " Invalido debe ser hexadecimal empezando con # seguido de seis caracteres: Error tipo 3";
                }
            }
            case "nocontrol" -> {
                if (!contenido.matches("^(?![CIGSV]?0{8}$)[CIGSV]?\\d{8}$")) {
                    return "El numero de control " + contenido + " es invalido debe ser de 8 digitos o empezar con una letra como (C, I, G, S, V) seguido de 8 digitos y no todo en ceros: Error tipo 3";
                }
            }
            case "codigop" -> {
                if (!contenido.matches("^(?!0{5}$)\\d{5}$")) {
                    return "Codigo postal invalido: Error tipo 3";
                }
            }
            case "hora" -> {
                if (!contenido.matches("^([01]\\d|2[0-3]):([0-5]\\d)$")) {
                    return "Hora invalida: Error tipo 3";
                }
            }
            case "cal" -> {
                if (!contenido.matches("^([1-9][0-9]?|100)$")) {
                    return "Calificacion " + contenido + " invalida debe ser del 0 al 100: Error tipo 3";
                }
            }
        }
        return null;
    }

    public static String ejecutarValidacion(String doc) {
        Stack<String> pila = new Stack<>();
        String actual = "";
        String ultimaEtiqueta = "";

        for (int i = 0; i < doc.length(); i++) {
            char c = doc.charAt(i);
            switch (c) {
                case '<' -> {
                    String contenido = quitarEspacios(actual);
                    if (!contenido.isEmpty()) {
                        String err = validarContenido(ultimaEtiqueta, contenido);
                        if (err != null) {
                            return err;
                        }
                    }
                    actual = "<";
                }
                case '>' -> {
                    actual += c;
                    String elemento = actual;
                    actual = "";
                    if (elemento.charAt(1) == '/') {
                        String nombre = extraerNombre(elemento);
                        if (pila.isEmpty()) {
                            return "Error: </" + nombre + "> sin apertura: Error tipo 2";
                        }
                        String tope = pila.pop();
                        if (!tope.equals(nombre)) {
                            return "Cruce de etiquetas: se esperaba </" + tope + "> pero llego </" + nombre + ">: Error tipo 2";
                        }
                    } else {
                        String nombre = extraerNombre(elemento);
                        pila.push(nombre);
                        ultimaEtiqueta = nombre;
                    }
                }
                default ->
                    actual += c;
            }
        }
        
        if (!actual.isEmpty()) {
        for (int i = 0; i < actual.length(); i++) {
            if (actual.charAt(i) == '<') {
                return "Etiqueta incompleta: " + actual + " (falta el '>'): Error tipo 2";
            }
        }
    }

        if (!pila.isEmpty()) {
            return "Etiquetas sin cerrar: " + pila + "Error tipo 2";
        }
        return "Documento valido";
    }

    public static void main(String[] args) {

        try {
            FlatDarkLaf.setup();
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new LinterXML().setVisible(true));
    }
}
