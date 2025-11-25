package gamble_game_rab85;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Okno2 extends JFrame {

    public Okno2() {
        super("Ставки на спорт");

        super.setBounds(500, 200, 1000, 620);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container container = super.getContentPane();
        container.setLayout(new GridLayout(6, 5, 10, 5));

        JLabel game_title = new JLabel("Список игр:");
        JLabel gamble_title = new JLabel("Суммы ставок:");

        JLabel game1 = new JLabel("Real Madrid vs AC Milan");
        JTextField game1_field = new JTextField("Ставка состовляет (р): ", 1);
        JRadioButton Real_Madrid = new JRadioButton("Real Madrid");
        JRadioButton AC_Milan = new JRadioButton("AC Milan");
        JRadioButton Draw1 = new JRadioButton("Ничья");

        JLabel game2 = new JLabel("Barcelona vs Juventus");
        JTextField game2_field = new JTextField("Ставка состовляет (р): ", 1);
        JRadioButton Barcelona = new JRadioButton("Barcelona");
        JRadioButton Juventus = new JRadioButton("Juventus");
        JRadioButton Draw2 = new JRadioButton("Ничья");

        JLabel game3 = new JLabel("Atletico Madrid vs Inter");
        JTextField game3_field = new JTextField("Ставка состовляет (р): ", 1);
        JRadioButton Atletico_Madrid = new JRadioButton("Atletico Madrid");
        JRadioButton Inter = new JRadioButton("Inter");
        JRadioButton Draw3 = new JRadioButton("Ничья");

        JCheckBox check = new JCheckBox("Подтвердить", false);
        JButton send_button = new JButton("Отправить");

        container.add(game_title);
        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(gamble_title);


        container.add(game1);
        container.add(Real_Madrid);
        container.add(AC_Milan);
        container.add(Draw1);
        container.add(game1_field);

        ButtonGroup group1 = new ButtonGroup();
        group1.add(Real_Madrid);
        group1.add(AC_Milan);
        group1.add(Draw1);

        container.add(game2);
        container.add(Barcelona);
        container.add(Juventus);
        container.add(Draw2);
        container.add(game2_field);

        ButtonGroup group2 = new ButtonGroup();
        group2.add(Barcelona);
        group2.add(Juventus);
        group2.add(Draw2);

        container.add(game3);
        container.add(game3_field);
        container.add(Atletico_Madrid);
        container.add(Inter);
        container.add(Draw3);
        container.add(game3_field);

        ButtonGroup group3 = new ButtonGroup();
        group3.add(Atletico_Madrid);
        group3.add(Inter);
        group3.add(Draw3);

        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(new JLabel(""));

        container.add(check);
        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(new JLabel(""));
        container.add(send_button);

        send_button.addActionListener(new Action());
    }

    class Action implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();

            JOptionPane.showMessageDialog(null, "Ставки приняты, удачной игры", "Ставки на спорт", JOptionPane.PLAIN_MESSAGE);
        }
    }
}
