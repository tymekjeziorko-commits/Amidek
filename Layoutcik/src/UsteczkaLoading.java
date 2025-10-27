import java.awt.*;
import javax.swing.*;

public class UsteczkaLoading extends JFrame {
    public UsteczkaLoading() {
        super("Usteczka Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(5, 5));

        JPanel panelglowny = new JPanel();
        panelglowny.setLayout(new GridLayout(2, 2));


        panelglowny.add(new JLabel("Użytkownik"));
        JTextField uzytkownik = new JTextField(10);
        panelglowny.add(uzytkownik);

        panelglowny.add(new JLabel("Hasło"));
        JPasswordField haslo = new JPasswordField(10);
        panelglowny.add(haslo);

        JPanel panelprzycisk = new JPanel();
        panelprzycisk.setLayout(new FlowLayout(FlowLayout.CENTER, 2, 2));

        JButton zaloguj = new JButton("Zaloguj");
        panelprzycisk.add(zaloguj);

        add(panelglowny, BorderLayout.CENTER);
        add(panelprzycisk, BorderLayout.SOUTH);



        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        new UsteczkaLoading();
    }
}
