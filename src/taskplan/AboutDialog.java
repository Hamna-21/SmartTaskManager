/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taskplan;

/**
 *
 * @author pc
 */

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AboutDialog extends JDialog {

    public AboutDialog(JFrame parent) {
        super(parent, "About Smart Task Manager", true);
        setSize(400, 250);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(250, 252, 255));
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(content);

        JLabel title = new JLabel("Smart Task Manager", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(title);

        JLabel sub = new JLabel("Calm • Focused • Simple", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        sub.setBorder(new EmptyBorder(10, 0, 20, 0));
        content.add(sub);

        JLabel madeBy = new JLabel(
    "<html><div style='text-align: center;'>"
    + "Made by Hamna Mushtaq<br>"
    + "BESE 29-C<br>"
    + "</div></html>", 
    SwingConstants.CENTER
);

        madeBy.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        madeBy.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(madeBy);

        JButton ok = new JButton("OK");
        ok.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ok.setBackground(new Color(200, 220, 235));
        ok.setFocusPainted(false);
        ok.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        ok.setAlignmentX(Component.CENTER_ALIGNMENT);
        ok.addActionListener(e -> dispose());
        content.add(Box.createVerticalStrut(20));
        content.add(ok);
    }
}

