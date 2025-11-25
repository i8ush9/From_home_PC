package gamble_game_rab85;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Okno1 extends JFrame{

    JTextField name_field;
    JTextField mail_field;
    JRadioButton male,female;
    JCheckBox check;

    public Okno1(){
        super("Ставки на спорт");
        super.setBounds(500, 200 , 1000 , 620);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container container = super.getContentPane();
        container.setLayout(new GridLayout(5,2,10,5));

        JLabel name = new JLabel("Введите имя:");
        name_field = new JTextField(" ",1);
        JLabel mail = new JLabel("Введите почту:");
        mail_field = new JTextField("",1);

        container.add(name);
        container.add(name_field);
        container.add(mail);
        container.add(mail_field);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        check = new JCheckBox("Я старше 18 лет",false);
        JButton send_button = new JButton("Подтвердить");

        container.add(male);
        container.add(female);

        container.add(check);
        container.add(send_button);

        ButtonGroup group= new ButtonGroup();
        group.add(male);
        group.add(female);

        send_button.addActionListener(new Action());
    }

    class Action implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();

            Okno2 okno2 = new Okno2();
            okno2.setVisible(true);
        }
    }
}
