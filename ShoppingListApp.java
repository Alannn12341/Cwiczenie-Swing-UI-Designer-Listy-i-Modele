import javax.swing.*;
import java.awt.*;

public class ShoppingListApp extends JFrame {

    private JTextField itemInput;
    private JButton addButton;
    private JList<String> itemsList;
    private DefaultListModel<String> listModel;
    private JButton deleteButton;

    public ShoppingListApp() {
        setTitle("Lista Zakupów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        listModel = new DefaultListModel<>();
        itemsList = new JList<>(listModel);

        JScrollPane scrollPane = new JScrollPane(itemsList);
        scrollPane.setPreferredSize(new Dimension(350, 150));

        itemInput = new JTextField(20);
        addButton = new JButton("Dodaj");
        deleteButton = new JButton("Usuń zaznaczone");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(itemInput);
        topPanel.add(addButton);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(deleteButton);

        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String item = itemInput.getText().trim();
            if (!item.isEmpty()) {
                listModel.addElement(item);
                itemInput.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Wpisz nazwę produktu!", "Ostrzeżenie", JOptionPane.WARNING_MESSAGE);
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Najpierw zaznacz element na liście!", "Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ShoppingListApp().setVisible(true);
        });
    }
}