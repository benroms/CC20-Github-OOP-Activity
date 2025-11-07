package cc12groupfinals;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Scanner;

public class cc12 extends JFrame {
	private JComboBox<String> unitTypeBox, fromUnitBox, toUnitBox;
	private JTextField inputField, outputField;
	private JTextArea historyArea;
	private final HashMap<String, HashMap<String, Double>> unitMaps = new HashMap<>();

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				cc12 frame = new cc12();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public cc12() {
		setTitle("Unit Converter v1 // GRP 7");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		initializeUnits();

		JPanel mainPanel = new GradientPanel();
		mainPanel.setLayout(new BorderLayout());
		setContentPane(mainPanel);

		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		topPanel.setOpaque(false);
		JLabel title = new JLabel("Unit Converter v1 by Group 7");
		title.setFont(new Font("Helvetica Black", Font.BOLD, 40));
		topPanel.add(title);
		mainPanel.add(topPanel, BorderLayout.NORTH);

		JPanel centerPanel = new JPanel(new GridBagLayout());
		centerPanel.setOpaque(false);
		mainPanel.add(centerPanel, BorderLayout.CENTER);

		unitTypeBox = new JComboBox<>(new String[]{"Length", "Weight/Mass", "Temperature", "Volume", "Time"});
		fromUnitBox = new JComboBox<>();
		toUnitBox = new JComboBox<>();
		inputField = new JTextField(10);
		outputField = new JTextField(10);
		outputField.setEditable(false);

		JButton convertButton = new JButton("Convert");
		JButton viewHistoryButton = new JButton("View History");
		JButton clearButton = new JButton("Clear"); 

		Font largeFont = new Font("Arial", Font.PLAIN, 20);
		unitTypeBox.setFont(largeFont);
		fromUnitBox.setFont(largeFont);
		toUnitBox.setFont(largeFont);
		inputField.setFont(largeFont);
		outputField.setFont(largeFont);
		convertButton.setFont(largeFont);
		viewHistoryButton.setFont(largeFont);
		clearButton.setFont(largeFont); // ✅

		Insets insets = new Insets(10, 10, 10, 10);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = insets;
		gbc.anchor = GridBagConstraints.WEST;

		gbc.gridx = 0; gbc.gridy = 0;
		centerPanel.add(new JLabel("Category:"), gbc);
		gbc.gridx = 1;
		centerPanel.add(unitTypeBox, gbc);

		gbc.gridx = 0; gbc.gridy = 1;
		centerPanel.add(new JLabel("From Unit:"), gbc);
		gbc.gridx = 1;
		centerPanel.add(fromUnitBox, gbc);

		gbc.gridx = 0; gbc.gridy = 2;
		centerPanel.add(new JLabel("Input Value:"), gbc);
		gbc.gridx = 1;
		centerPanel.add(inputField, gbc);

		gbc.gridx = 2; gbc.gridy = 1;
		centerPanel.add(new JLabel("To Unit:"), gbc);
		gbc.gridx = 3;
		centerPanel.add(toUnitBox, gbc);

		gbc.gridx = 2; gbc.gridy = 2;
		centerPanel.add(new JLabel("Result:"), gbc);
		gbc.gridx = 3;
		centerPanel.add(outputField, gbc);

		gbc.gridx = 1; gbc.gridy = 3;
		centerPanel.add(convertButton, gbc);
		gbc.gridx = 2;
		centerPanel.add(clearButton, gbc); 
		gbc.gridx = 3;
		centerPanel.add(viewHistoryButton, gbc);

		historyArea = new JTextArea(10, 60);
		historyArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
		historyArea.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(historyArea);
		mainPanel.add(scrollPane, BorderLayout.SOUTH);

		unitTypeBox.addActionListener(e -> updateUnits());
		convertButton.addActionListener(e -> performConversion());
		viewHistoryButton.addActionListener(e -> showHistory());
		clearButton.addActionListener(e -> clearFields()); // ✅

		updateUnits();
	}

	private void initializeUnits() {
		unitMaps.put("Length", new HashMap<>() {{
			put("Meters", 1.0); put("Kilometers", 1000.0);
			put("Miles", 1609.34); put("Inches", 0.0254); put("Feet", 0.3048);
		}});
		unitMaps.put("Weight/Mass", new HashMap<>() {{
			put("Grams", 1.0); put("Kilograms", 1000.0);
			put("Pounds", 453.592); put("Ounces", 28.3495);
		}});
		unitMaps.put("Volume", new HashMap<>() {{
			put("Liters", 1.0); put("Milliliters", 0.001);
			put("Gallons", 3.78541); put("Cups", 0.24);
		}});
		unitMaps.put("Time", new HashMap<>() {{
			put("Seconds", 1.0); put("Minutes", 60.0);
			put("Hours", 3600.0); put("Days", 86400.0);
		}});
	}

	private void updateUnits() {
		String category = (String) unitTypeBox.getSelectedItem();
		fromUnitBox.removeAllItems();
		toUnitBox.removeAllItems();

		if (category.equals("Temperature")) {
			String[] tempUnits = {"Celsius", "Fahrenheit", "Kelvin"};
			for (String unit : tempUnits) {
				fromUnitBox.addItem(unit);
				toUnitBox.addItem(unit);
			}
		} else {
			HashMap<String, Double> units = unitMaps.get(category);
			if (units != null) {
				for (String unit : units.keySet()) {
					fromUnitBox.addItem(unit);
					toUnitBox.addItem(unit);
				}
			}
		}
	}

	private void performConversion() {
		try {
			String category = (String) unitTypeBox.getSelectedItem();
			String from = (String) fromUnitBox.getSelectedItem();
			String to = (String) toUnitBox.getSelectedItem();
			String inputText = inputField.getText().trim();


			if (inputText.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Please enter a value.");
				return;
			}

			double input = Double.parseDouble(inputText);
			double result;

			if (category.equals("Temperature")) {
				result = convertTemperature(input, from, to);
			} else {
				HashMap<String, Double> map = unitMaps.get(category);
				if (!map.containsKey(from) || !map.containsKey(to)) {
					throw new IllegalArgumentException("Invalid units selected.");
				}
				result = input * map.get(from) / map.get(to);
			}

			outputField.setText(String.format("%.4f", result));
			saveToFile(input, from, result, to);
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid input. Please enter a number.");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
		}
	}

	private double convertTemperature(double value, String from, String to) {
		if (from.equals(to)) return value;
		switch (from + " to " + to) {
			case "Celsius to Fahrenheit": return (value * 9 / 5) + 32;
			case "Celsius to Kelvin": return value + 273.15;
			case "Fahrenheit to Celsius": return (value - 32) * 5 / 9;
			case "Fahrenheit to Kelvin": return (value - 32) * 5 / 9 + 273.15;
			case "Kelvin to Celsius": return value - 273.15;
			case "Kelvin to Fahrenheit": return (value - 273.15) * 9 / 5 + 32;
			default: return value;
		}
	}

	private void saveToFile(double input, String from, double result, String to) {
		try (FileWriter writer = new FileWriter("conversion_history.txt", true)) {
			writer.write(String.format("[%s] %.2f %s = %.4f %s\n",
					LocalDateTime.now(), input, from, result, to));
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Failed to write history.");
		}
	}

	private void showHistory() {
		try (Scanner scanner = new Scanner(new File("conversion_history.txt"))) {
			StringBuilder sb = new StringBuilder();			while (scanner.hasNextLine()) {
				sb.append(scanner.nextLine()).append("\n");
			}
			historyArea.setText(sb.toString());
		} catch (IOException e) {
			historyArea.setText("No history found.");
		}
	}


	private void clearFields() {
		inputField.setText("");
		outputField.setText("");
		unitTypeBox.setSelectedIndex(0);
		updateUnits();
		fromUnitBox.setSelectedIndex(0);
		toUnitBox.setSelectedIndex(0);
	}


	class GradientPanel extends JPanel {
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2d = (Graphics2D) g;
			int w = getWidth();
			int h = getHeight();
			Color color1 = new Color(173, 216, 230); // baby blue
			Color color2 = Color.WHITE;
			GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
			g2d.setPaint(gp);
			g2d.fillRect(0, 0, w, h);
		}
	}
}
