package hlc.shudu.ui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private JButton btnStartGame;
    private JLabel lblTitle;
    private JLabel lblSubtitle;

    public MainFrame() {
        initUI();
        addComponents();
    }

    private void initUI() {
        setTitle("数独游戏");
        setSize(515, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon image = new ImageIcon("icon/icon.png");
        setIconImage(image.getImage());
    }

    private void addComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(255, 204, 153));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(new Color(255, 204, 153));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 50, 0));

        lblTitle = new JLabel("数独游戏");
        lblTitle.setFont(new Font("", Font.BOLD, 48));
        lblTitle.setForeground(new Color(102, 51, 0));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblSubtitle = new JLabel("Sudoku Game");
        lblSubtitle.setFont(new Font("", Font.ITALIC, 20));
        lblSubtitle.setForeground(new Color(153, 102, 51));
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(lblTitle);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        titlePanel.add(lblSubtitle);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 204, 153));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        btnStartGame = new JButton("开始游戏");
        btnStartGame.setFont(new Font("", Font.BOLD, 24));
        btnStartGame.setPreferredSize(new Dimension(200, 60));
        btnStartGame.setBackground(new Color(255, 153, 102));
        btnStartGame.setForeground(Color.WHITE);
        btnStartGame.setFocusPainted(false);
        btnStartGame.setBorder(BorderFactory.createRaisedBevelBorder());

        btnStartGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame();
            }
        });

        buttonPanel.add(btnStartGame);

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(new Color(255, 204, 153));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JLabel lblInfo1 = new JLabel("游戏操作说明：");
        lblInfo1.setFont(new Font("", Font.BOLD, 16));
        lblInfo1.setForeground(new Color(102, 51, 0));
        lblInfo1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblInfo2 = new JLabel("左键点击空白格选择数字");
        lblInfo2.setFont(new Font("", Font.PLAIN, 14));
        lblInfo2.setForeground(new Color(153, 102, 51));
        lblInfo2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblInfo3 = new JLabel("右键点击已填数字格清空");
        lblInfo3.setFont(new Font("", Font.PLAIN, 14));
        lblInfo3.setForeground(new Color(153, 102, 51));
        lblInfo3.setAlignmentX(Component.CENTER_ALIGNMENT);

        infoPanel.add(lblInfo1);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        infoPanel.add(lblInfo2);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(lblInfo3);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(infoPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void startGame() {
        this.dispose();
        ShuduMainFrame gameFrame = new ShuduMainFrame();
        gameFrame.setMainFrame(this);
        gameFrame.setVisible(true);
    }

    public static void main(String[] args) {
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
    }
}
