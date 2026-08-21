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

    private static final String title = "Focal to FOV";
    private static final int width = 300;
    private static final int height = 300;

    public MainWindow() {
        setContentPane(panelMain);
        setTitle(title);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setSize(width,height);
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
            labelError.setText("Invalid input");
        } catch (IllegalArgumentException e) {
            labelError.setText(e.getMessage());
        }
    }
}