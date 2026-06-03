import javax.swing.*;

public class MainWindow extends JFrame {
    private JPanel panelMain;
    private JTextField inputDisplayWidth;
    private JTextField outputFOV;
    private JLabel labelDisplayHeight;
    private JLabel labelFocal;
    private JLabel labelDisplayWidth;
    private JLabel labelFOV;
    private JSpinner inputFocal;
    private JLabel labelError;
    private JTextField inputDisplayHeight;
    private JButton buttonCalculate;
    private JTextField inputSensorWidth;
    private JTextField inputSensorHeight;
    private JLabel labelSensorWidth;
    private JLabel labelSensorHeight;

    public MainWindow() {
        setContentPane(panelMain);
        setTitle("Focal to FOV");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setSize(300,300);
        setLocationRelativeTo(null);
        setVisible(true);
        buttonCalculate.addActionListener(actionEvent -> calculate());
    }

    void calculate()
    {
        try {
            float sensorWidth = Float.parseFloat(inputSensorWidth.getText());
            float sensorHeight = Float.parseFloat(inputSensorHeight.getText());
            float displayWidth = Float.parseFloat(inputDisplayWidth.getText());
            float displayHeight = Float.parseFloat(inputDisplayHeight.getText());
            int focal = (int) inputFocal.getValue();
            float fov = Calculate.toFOV(sensorWidth,sensorHeight,displayWidth,displayHeight,focal);
            outputFOV.setText("" + fov);
            labelError.setText(" ");
        } catch (NumberFormatException e) {
            labelError.setText("Invalid width/height input");
        } catch (IllegalArgumentException e) {
            labelError.setText(e.getMessage());
        }
    }
}