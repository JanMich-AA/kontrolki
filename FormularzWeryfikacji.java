import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularzWeryfikacji {
    public static void main(String[] args) {
        JFrame frame = new JFrame("formularz weryfikacji");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        JTextField poleWieku = new JTextField(10);
        JCheckBox regulaminCheckBox = new JCheckBox("zaakcpetuj regulamin");
        JButton zatwierdzButton = new JButton("potwierdz");

        frame.add(new JLabel("twoj wiek:"));
        frame.add(poleWieku);
        frame.add(regulaminCheckBox);
        frame.add(zatwierdzButton);

        zatwierdzButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int wiek = Integer.parseInt(poleWieku.getText());
                    if (wiek >= 18 && regulaminCheckBox.isSelected()) {
                        JOptionPane.showMessageDialog(frame, "rejestracja gotowa!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "wymagane 18 lat oraz akceptacja regulaminu!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "wprowadz poprawny wiek!");
                }
            }
        });

        frame.setVisible(true);

    }
}
