import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Invoice extends JFrame {
    ArrayList<LineItem> items = new ArrayList<LineItem>();
    double total;
    public Invoice(){
        setTitle("Invoice");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);
        setVisible(true);
        setLayout(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));

        inputPanel.add(new JLabel("Product Name:"));
        JTextField productNameField = new JTextField();
        inputPanel.add(productNameField);

        inputPanel.add(new JLabel("Unit Price:"));
        JTextField unitPriceField = new JTextField();
        inputPanel.add(unitPriceField);

        inputPanel.add(new JLabel("Quantity:"));
        JTextField quantityField = new JTextField();
        inputPanel.add(quantityField);

        JButton addButton = new JButton("Add Line Item");
        inputPanel.add(addButton);

        JButton clearButton = new JButton("Clear Invoice");
        inputPanel.add(clearButton);
        add(inputPanel, BorderLayout.NORTH);

        JTextArea invoiceArea = new JTextArea();
        invoiceArea.setEditable(false);
        add(new JScrollPane(invoiceArea), BorderLayout.CENTER);
        invoiceArea.append(String.format("%-20s %-10s %-10s %-10s%n", "Product", "Price", "Qty", "Total"));
        invoiceArea.append("-----------------------------------------------------------\n");

        JTextArea totalArea = new JTextArea();
        totalArea.setEditable(false);
        add(totalArea, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            try{
                String name = productNameField.getText();
                double price = Double.parseDouble(unitPriceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                Product product = new Product(name, price);
                LineItem item = new LineItem(product, quantity);
                items.add(item);
                productNameField.setText("");
                unitPriceField.setText("");
                quantityField.setText("");

                invoiceArea.append(String.format("%-25s %-10s %-10s %-10s%n", item.getName(), "$" + item.getPrice(), item.getQuantity(), "$" + item.getLineTotal()));

                total+=item.getLineTotal();
                totalArea.setText("Total Amount Due: " + total);
            }
            catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Please enter a valid price and quantity");
            }
        });
        clearButton.addActionListener(e -> {
            items.clear();
            productNameField.setText("");
            unitPriceField.setText("");
            quantityField.setText("");
            invoiceArea.setText("");
            totalArea.setText("");
        });
    }
    public static void main(String[] args) {
        new Invoice();
    }
}
