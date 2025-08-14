import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Weather App");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        JTextField cityField = new JTextField(15);
        JButton button = new JButton("Get Weather");
        panel.add(cityField);
        panel.add(button);

        JLabel label = new JLabel("Enter city and click Get Weather", SwingConstants.CENTER);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(label, BorderLayout.CENTER);
        frame.setVisible(true);

        button.addActionListener(e -> {
            String city = cityField.getText().trim();
            if (city.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter a city!");
                return;
            }
            try {
                WeatherData data = WeatherService.getWeather(city);
                label.setText("<html>City: " + data.city +
                        "<br>Temperature: " + data.temperature + "°C" +
                        "<br>Humidity: " + data.humidity + "%" +
                        "<br>Description: " + data.description + "</html>");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error fetching weather: " + ex.getMessage());
            }
        });
    }
}