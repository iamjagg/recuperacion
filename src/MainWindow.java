import javax.swing.*;
import java.awt.*;

/**
 * Esta clase construye la ventana entera y sus funcionalidades.
 * @author viccasbra
 * @version 1.0
 */
public class MainWindow extends JFrame {
    /**
     * Constructor de la ventana, sin parámetros.
     */
    public MainWindow() {
        String[] SO = {"Windows", "Linux", "Mac"};
        String[] esp = {"Programación", "Diseño gráfico", "Administración"};

        JFrame ventana = new JFrame("Mini Encuesta");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(350,300);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout());
        ventana.setResizable(false);

        JPanel panelSup = new JPanel(new GridLayout(4, 0));
        ButtonGroup grupoSO = new ButtonGroup();
        panelSup.add(new JLabel("Elige un sistema operativo"));

        JRadioButton button = new JRadioButton(SO[0]);
        grupoSO.add(button);
        panelSup.add(button);

        JRadioButton button2 = new JRadioButton(SO[1]);
        grupoSO.add(button2);
        panelSup.add(button2);

        JRadioButton button3 = new JRadioButton(SO[2]);
        grupoSO.add(button3);
        panelSup.add(button3);

        JPanel panelCent = new JPanel(new GridLayout(4, 0));
        panelCent.add(new JLabel("Elige un sistema operativo"));

        CheckboxGroup grupoCheck = new CheckboxGroup();

        JCheckBox chBox = new JCheckBox(esp[0]);
        panelCent.add(chBox);
        grupoCheck.getSelectedCheckbox();
        JCheckBox chBox1 = new JCheckBox(esp[1]);
        panelCent.add(chBox1);
        JCheckBox chBox2 = new JCheckBox(esp[2]);
        panelCent.add(chBox2);

        JPanel panelInf = new JPanel(new GridLayout(3, 0));
        JSlider slider = new JSlider(0, 10);

        panelInf.add(new JLabel("Horas que dedicas al ordenador"));
        panelInf.add(slider);

        JButton btnGenerar = new JButton("Generar");
        btnGenerar.setSize(50,30);
        panelInf.add(btnGenerar);

        btnGenerar.addActionListener(e ->

        {
            String eleccionSO;
            String eleccionEsp = "";

            if (grupoSO.isSelected(button.getModel())) {
                eleccionSO = SO[0];
            } else if (grupoSO.isSelected(button.getModel())) {
                eleccionSO = SO[1];
            } else {
                eleccionSO = SO[2];
            }

            if (chBox.isSelected()) {
                eleccionEsp += esp[0] + " ";
            }

            if (chBox1.isSelected()) {
                eleccionEsp += esp[1] + " ";
            }

            if (chBox2.isSelected()) {
                eleccionEsp += esp[2] + " ";
            }

            String mensaje = "Tu sistema operativo preferido es " +
                    eleccionSO +
                    ", tus especialidades son " + eleccionEsp +
                    ", y el número de horas dedicadas el ordenador son " + slider.getValue();

            JOptionPane.showMessageDialog(ventana, mensaje);
        });

        ventana.add(panelSup,BorderLayout.NORTH);
        ventana.add(panelCent,BorderLayout.CENTER);
        ventana.add(panelInf,BorderLayout.SOUTH);
        ventana.setVisible(true);
    }

    /**
     * Este metodo recibe un valor entero y lo parsea a String.
     * @param valor
     * @return valorNuevo
     */
    public String metodo(int valor) {
        String valorNuevo = String.valueOf(valor);
        return valorNuevo;
    }
}