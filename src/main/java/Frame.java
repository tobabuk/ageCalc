import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.Period;

public class Frame implements ActionListener
{
    JFrame frame;
    final int height  = 500;
    final int width  = 500;
    int month;
    int day;
    int year;
    JLabel outputLabel;
    JTextField textMonth;
    JTextField textDay;
    JTextField textYear;
    public Frame(){
        frame = new JFrame();
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Enter your date of birth:");
        outputLabel = new JLabel("");

        textMonth = new JTextField("Month");
        textDay = new JTextField("Day");
        textYear= new JTextField("Year");
        JButton button  = new JButton("Calculate Age");
        button.addActionListener(this);
        panel.add(label);
        panel.add(textMonth);
        panel.add(textDay);
        panel.add(textYear);


        panel.add(button);
        panel.add(outputLabel);
        frame.add(panel);
        frame.setSize(width, height);
        frame.setTitle("Age Calculator");
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }
    public static int calculate(LocalDate currentDate, LocalDate birthdate){

        Period period = Period.between(birthdate, currentDate);

        return period.getYears();
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        month = Integer.parseInt(textMonth.getText());
        day = Integer.parseInt(textDay.getText());
        year = Integer.parseInt(textYear.getText());


        LocalDate currentDate = LocalDate.now();
        LocalDate birthdate = LocalDate.of(year, month, day);
        int age = calculate(currentDate, birthdate);
        outputLabel.setText ("Your age is " + age);
    }



    public static void main(String[] args){
        new Frame();
    }


}
