import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PizzaGUIFrame extends JFrame {

    JRadioButton thin, regular, deep;
    JComboBox sizeBox;
    JCheckBox[] toppings;
    JTextArea receiptArea;
    ButtonGroup crustGroup;

    public PizzaGUIFrame() {

        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        JPanel crustPanel = new JPanel();
        crustPanel.setBorder(new TitledBorder("Crust Type"));
        thin = new JRadioButton("Thin");
        regular = new JRadioButton("Regular");
        deep = new JRadioButton("Deep-dish");
        crustGroup = new ButtonGroup();
        crustGroup.add(thin); crustGroup.add(regular); crustGroup.add(deep);
        crustPanel.add(thin); crustPanel.add(regular); crustPanel.add(deep);

        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(new TitledBorder("Pizza Size"));
        String[] sizes = {"Small", "Medium", "Large", "Super"};
        sizeBox = new JComboBox(sizes);
        sizePanel.add(sizeBox);


        JPanel toppingsPanel = new JPanel();
        toppingsPanel.setBorder(new TitledBorder("Toppings ($1.00 each)"));
        String[] names = {"Pepperoni", "BBQChicken","Extra Cheese","Pineapple", "Sausage", "Buffalo Ranch"};
        toppings = new JCheckBox[6];
        for (int i = 0; i < 6; i++) {
            toppings[i] = new JCheckBox(names[i]);
            toppingsPanel.add(toppings[i]);
        }


        JPanel topContainer = new JPanel(new GridLayout(1, 3));
        topContainer.add(crustPanel);
        topContainer.add(sizePanel);
        topContainer.add(toppingsPanel);
        add(topContainer, BorderLayout.NORTH);

        receiptArea = new JTextArea(15, 40);
        JScrollPane scroll = new JScrollPane(receiptArea);
        JPanel receiptPanel = new JPanel();
        receiptPanel.setBorder(new TitledBorder("Receipt"));
        receiptPanel.add(scroll);
        add(receiptPanel, BorderLayout.CENTER);

        JButton orderBtn = new JButton("Order");
        JButton clearBtn = new JButton("Clear");
        JButton quitBtn = new JButton("Quit");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(orderBtn); buttonPanel.add(clearBtn); buttonPanel.add(quitBtn);
        add(buttonPanel, BorderLayout.SOUTH);


        quitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Quit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        clearBtn.addActionListener(e -> {
            crustGroup.clearSelection();
            sizeBox.setSelectedIndex(0);
            for (JCheckBox cb : toppings) cb.setSelected(false);
            receiptArea.setText("");
        });

        orderBtn.addActionListener(e -> {
            String crustChoice = "";
            if (thin.isSelected()) crustChoice = "Thin";
            else if (regular.isSelected()) crustChoice = "Regular";
            else if (deep.isSelected()) crustChoice = "Deep-dish";

            int toppingCount = 0;
            for (JCheckBox cb : toppings) {
                if (cb.isSelected()) toppingCount++;
            }

            if (crustChoice.equals("") || toppingCount == 0) {
                JOptionPane.showMessageDialog(null, "Please select a crust and at least one topping.");
                return;
            }


            double baseCost = 0;
            String size = (String) sizeBox.getSelectedItem();
            if (size.equals("Small")) baseCost = 8.00;
            else if (size.equals("Medium")) baseCost = 12.00;
            else if (size.equals("Large")) baseCost = 16.00;
            else if (size.equals("Super")) baseCost = 20.00;

            double toppingsCost = toppingCount * 1.00;
            double subTotal = baseCost + toppingsCost;
            double tax = subTotal * 0.07;
            double total = subTotal + tax;

            String res = "=========================================\n";
            res += String.format("%-30s $%.2f\n", crustChoice + " & " + size, baseCost);

            for (JCheckBox cb : toppings) {
                if (cb.isSelected()) {
                    res += String.format("%-30s $%.2f\n", cb.getText(), 1.00);
                }
            }

            res += "\n";
            res += String.format("%-30s $%.2f\n", "Sub-total:", subTotal);
            res += String.format("%-30s $%.2f\n", "Tax:", tax);
            res += "---------------------------------------------------------------------\n";
            res += String.format("%-30s $%.2f\n", "Total:", total);
            res += "=========================================";

            receiptArea.setText(res);
        });
    }
}