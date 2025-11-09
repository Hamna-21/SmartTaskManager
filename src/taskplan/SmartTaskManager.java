package taskplan;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class SmartTaskManager {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Splash().showSplash());
    }

    // ---------- Splash ----------
    static class Splash extends JWindow {
        Splash() {
            setSize(600, 350);
            setLocationRelativeTo(null);

            JPanel content = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setPaint(new GradientPaint(0, 0, new Color(240, 245, 250), 0, getHeight(), new Color(250, 252, 255)));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }
            };

            content.setLayout(new BorderLayout());
            content.setBorder(new EmptyBorder(40, 40, 40, 40));
            setContentPane(content);

            JLabel title = new JLabel("Smart Task Manager", SwingConstants.CENTER);
            title.setFont(new Font("Segoe UI", Font.BOLD, 32));
            title.setForeground(new Color(45, 45, 45));
            content.add(title, BorderLayout.CENTER);

            JLabel sub = new JLabel("Calm • Focused • Simple", SwingConstants.CENTER);
            sub.setFont(new Font("Segoe UI", Font.ITALIC, 16));
            sub.setForeground(new Color(100, 100, 100));
            content.add(sub, BorderLayout.SOUTH);
        }

        void showSplash() {
            setVisible(true);
            Timer t = new Timer(2000, e -> {
                dispose();
                SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
            });
            t.setRepeats(false);
            t.start();
        }
    }

    // ---------- Main Frame ----------
    static class MainFrame extends JFrame {
        private final List<Task> tasks = new ArrayList<>();
        private final DefaultListModel<Task> highModel = new DefaultListModel<>();
        private final DefaultListModel<Task> medModel = new DefaultListModel<>();
        private final DefaultListModel<Task> lowModel = new DefaultListModel<>();

        private final JList<Task> highList = new JList<>(highModel);
        private final JList<Task> medList = new JList<>(medModel);
        private final JList<Task> lowList = new JList<>(lowModel);

        private final JTextField taskField = new JTextField();
        private final JComboBox<String> priorityBox = new JComboBox<>(new String[]{"High", "Medium", "Low"});

        private Task selected = null;

        MainFrame() {
            setTitle("Smart Task Manager");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLocationRelativeTo(null);

            JPanel root = new JPanel(new BorderLayout());
            root.setBackground(new Color(250, 252, 255));
            root.setBorder(new EmptyBorder(10, 10, 10, 10));
            setContentPane(root);

            JLabel header = new JLabel("Smart Task Manager");
            header.setFont(new Font("Segoe UI", Font.BOLD, 32));
            header.setForeground(new Color(40, 40, 40));
            header.setBorder(new EmptyBorder(10, 10, 20, 10));
            root.add(header, BorderLayout.NORTH);

            JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
            splitPane.setDividerLocation(350);
            splitPane.setResizeWeight(0);
            splitPane.setBorder(null);

            // ---------- Left Panel ----------
            JPanel leftPanel = new JPanel();
            leftPanel.setBackground(new Color(245, 245, 250));
            leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
            leftPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

            JLabel lblTitle = new JLabel("Create / Edit Task");
            lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
            lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            lblTitle.setBorder(new EmptyBorder(0, 0, 8, 0));
            leftPanel.add(lblTitle);

            JLabel lblTask = new JLabel("Task:");
            lblTask.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblTask.setAlignmentX(Component.LEFT_ALIGNMENT);
            lblTask.setBorder(new EmptyBorder(0, 0, 4, 0));
            leftPanel.add(lblTask);

            taskField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            taskField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
            taskField.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(taskField);
            leftPanel.add(Box.createVerticalStrut(10));

            JLabel lblPriority = new JLabel("Priority:");
            lblPriority.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblPriority.setAlignmentX(Component.LEFT_ALIGNMENT);
            lblPriority.setBorder(new EmptyBorder(0, 0, 4, 0));
            leftPanel.add(lblPriority);

            priorityBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            priorityBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
            priorityBox.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(priorityBox);
            leftPanel.add(Box.createVerticalStrut(12));

            JPanel btnPanel = new JPanel(new GridLayout(3, 2, 8, 8));
            btnPanel.setOpaque(false);
            GlowButton add = new GlowButton("Add", new Color(200, 220, 235));
            GlowButton update = new GlowButton("Update", new Color(200, 220, 235));
            GlowButton del = new GlowButton("Delete", new Color(235, 210, 210));
            GlowButton done = new GlowButton("Toggle Done", new Color(215, 235, 210));
            GlowButton about = new GlowButton("About", new Color(230, 230, 230));
            GlowButton exit = new GlowButton("Exit", new Color(230, 230, 230));

            btnPanel.add(add);
            btnPanel.add(update);
            btnPanel.add(del);
            btnPanel.add(done);
            btnPanel.add(about);
            btnPanel.add(exit);
            leftPanel.add(btnPanel);
            leftPanel.add(Box.createVerticalGlue());

            splitPane.setLeftComponent(leftPanel);

            // ---------- Right Panel ----------
            JPanel rightPanel = new JPanel();
            rightPanel.setLayout(new GridLayout(3, 1, 10, 10));
            rightPanel.setOpaque(false);
            rightPanel.add(createListCard("High Priority", highList, new Color(255, 240, 240)));
            rightPanel.add(createListCard("Medium Priority", medList, new Color(250, 250, 230)));
            rightPanel.add(createListCard("Low Priority", lowList, new Color(240, 255, 240)));

            splitPane.setRightComponent(rightPanel);
            root.add(splitPane, BorderLayout.CENTER);

            // ---------- Button Actions ----------
            add.addActionListener(e -> addTask());
            update.addActionListener(e -> updateTask());
            del.addActionListener(e -> deleteTask());
            done.addActionListener(e -> toggleDone());
           about.addActionListener(e -> new AboutDialog(MainFrame.this).setVisible(true));
           exit.addActionListener(e -> System.exit(0));
            

            wireListActions();
            refreshLists();
        }

        // ---------- Task Actions ----------
        private void addTask() {
            String name = taskField.getText().trim();
            String p = (String) priorityBox.getSelectedItem();
            if (!name.isEmpty()) {
                tasks.add(new Task(name, p));
                refreshLists();
                clearInput();
            }
        }

        private void updateTask() {
            if (selected != null) {
                selected.setName(taskField.getText().trim());
                selected.setPriority((String) priorityBox.getSelectedItem());
                refreshLists();
                clearInput();
            }
        }

        private void deleteTask() {
            if (selected != null) {
                tasks.remove(selected);
                refreshLists();
                clearInput();
            }
        }

        private void toggleDone() {
            if (selected != null) {
                selected.setCompleted(!selected.isCompleted());
                refreshLists();
                clearInput();
            }
        }

        // ---------- List Card ----------
        private JPanel createListCard(String title, JList<Task> list, Color bg) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(bg);
            card.setBorder(new CompoundBorder(new EmptyBorder(10, 10, 10, 10),
                    new RoundedLineBorder(new Color(200, 200, 200, 120), 1, 14)));

            JLabel lbl = new JLabel(title, SwingConstants.LEFT);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
            lbl.setBorder(new EmptyBorder(5, 5, 5, 5));
            card.add(lbl, BorderLayout.NORTH);

            list.setCellRenderer(new TaskRenderer());
            JScrollPane sp = new JScrollPane(list);
            sp.setBorder(BorderFactory.createEmptyBorder());
            card.add(sp, BorderLayout.CENTER);

            return card;
        }

        // ---------- List Selection ----------
        private void wireListActions() {
            MouseAdapter doubleClick = new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        JList src = (JList) e.getSource();
                        Task t = (Task) src.getSelectedValue();
                        if (t != null) {
                            t.setCompleted(!t.isCompleted());
                            refreshLists();
                        }
                    }
                }
            };
            highList.addMouseListener(doubleClick);
            medList.addMouseListener(doubleClick);
            lowList.addMouseListener(doubleClick);

            JList[] lists = {highList, medList, lowList};
            for (JList l : lists) {
                l.addListSelectionListener(e -> {
                    Task t = (Task) l.getSelectedValue();
                    if (t != null) {
                        selected = t;
                        taskField.setText(t.getName());
                        priorityBox.setSelectedItem(t.getPriority());
                    }
                });
            }
        }

        // ---------- Refresh & Clear ----------
        private void refreshLists() {
            highModel.clear();
            medModel.clear();
            lowModel.clear();
            for (Task t : tasks) {
                switch (t.getPriority()) {
                    case "High" -> highModel.addElement(t);
                    case "Medium" -> medModel.addElement(t);
                    case "Low" -> lowModel.addElement(t);
                }
            }
        }

        private void clearInput() {
            taskField.setText("");
            priorityBox.setSelectedIndex(0);
            selected = null;
            highList.clearSelection();
            medList.clearSelection();
            lowList.clearSelection();
        }
    }

    // ---------- Renderer ----------
    static class TaskRenderer extends DefaultListCellRenderer {
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean selected, boolean focus) {
            JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, selected, focus);
            Task t = (Task) value;
            lbl.setText(t.getName() + (t.isCompleted() ? " ✔" : ""));
            lbl.setOpaque(true);
            lbl.setBorder(new EmptyBorder(5, 8, 5, 8));
            if (selected) lbl.setBackground(new Color(205, 220, 235));
            return lbl;
        }
    }

    // ---------- Glow Button ----------
    static class GlowButton extends JButton {
        public GlowButton(String text, Color bg) {
            super(text);
            setBackground(bg);
            setForeground(new Color(50, 50, 50));
            setFocusPainted(false);
            setFont(new Font("Segoe UI", Font.PLAIN, 14));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new RoundedLineBorder(new Color(200, 200, 200, 150), 1, 12));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { setBackground(bg.darker()); }
                public void mouseExited(MouseEvent e) { setBackground(bg); }
            });
        }
    }

    // ---------- Rounded Border ----------
    static class RoundedLineBorder extends AbstractBorder {
        private final Color color;
        private final int thickness, radius;
        public RoundedLineBorder(Color color, int thickness, int radius) {
            this.color = color; this.thickness = thickness; this.radius = radius;
        }
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(thickness));
            g2.drawRoundRect(x, y, w-1, h-1, radius, radius);
            g2.dispose();
        }
    }
}
