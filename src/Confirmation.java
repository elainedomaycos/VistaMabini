/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author huawei
 */
import javax.swing.*;
public class Confirmation extends JFrame {
    public Confirmation() {
        setTitle("Email Confirmation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("<html><h2>Email Sent Successfully!</h2><p>Your booking details have been emailed to you.</p></html>", SwingConstants.CENTER);
        add(label);

        setLocationRelativeTo(null); // Center on screen
    }
}
