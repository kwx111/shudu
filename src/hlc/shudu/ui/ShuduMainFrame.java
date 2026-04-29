package hlc.shudu.ui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

public class ShuduMainFrame extends JFrame {

	public static int pass = 1;
	public static JLabel lbPass;
	public static long usedTime = 0;
	private ShuduCanvers panelCanvers;
	public static Timer userTimeAction;
	private MainFrame mainFrame;
	private boolean isPaused = false;
	private boolean isSettingsVisible = false;

	private JPanel panelSettings;
	private JButton btnSettings;
	private JButton btnPause;
	private JButton btnHome;
	private JLabel lblPauseStatus;

	public void setMainFrame(MainFrame mainFrame) {
		this.mainFrame = mainFrame;
	}

	public ShuduMainFrame() {
		init();
		addComponent();
		addCanvers();
	}

	private void addCanvers() {
		panelCanvers = new ShuduCanvers();
		panelCanvers.setBorder(new TitledBorder("游戏区"));
		this.add(panelCanvers, BorderLayout.CENTER);
	}

	private void addComponent() {
		JPanel panelComponent = new JPanel();
		panelComponent.setLayout(new BorderLayout());

		JPanel panelLeft = new JPanel();
		panelLeft.setLayout(new BoxLayout(panelLeft, BoxLayout.Y_AXIS));
		panelLeft.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

		btnSettings = new JButton("设置");
		btnSettings.setFont(new Font("", Font.BOLD, 14));
		btnSettings.setPreferredSize(new Dimension(80, 30));
		btnSettings.setMaximumSize(new Dimension(80, 30));
		btnSettings.setBackground(new Color(255, 153, 102));
		btnSettings.setForeground(Color.WHITE);
		btnSettings.setFocusPainted(false);

		btnSettings.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				toggleSettings();
			}
		});

		btnPause = new JButton("暂停");
		btnPause.setFont(new Font("", Font.BOLD, 14));
		btnPause.setPreferredSize(new Dimension(80, 30));
		btnPause.setMaximumSize(new Dimension(80, 30));
		btnPause.setBackground(new Color(255, 153, 102));
		btnPause.setForeground(Color.WHITE);
		btnPause.setFocusPainted(false);

		btnPause.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				togglePause();
			}
		});

		lblPauseStatus = new JLabel("");
		lblPauseStatus.setFont(new Font("", Font.BOLD, 12));
		lblPauseStatus.setForeground(Color.RED);
		lblPauseStatus.setAlignmentX(Component.CENTER_ALIGNMENT);

		panelLeft.add(btnSettings);
		panelLeft.add(Box.createRigidArea(new Dimension(0, 5)));
		panelLeft.add(btnPause);
		panelLeft.add(Box.createRigidArea(new Dimension(0, 5)));
		panelLeft.add(lblPauseStatus);

		JPanel panelMsg = new JPanel();
		panelMsg.setBorder(new TitledBorder("消息区"));
		Font font14 = new Font("", 4, 14);
		Font font28 = new Font("", 2, 28);

		JLabel lbPass1 = new JLabel("关卡：第");
		lbPass1.setFont(font14);
		panelMsg.add(lbPass1);

		lbPass = new JLabel("" + pass);
		lbPass.setForeground(Color.RED);
		lbPass.setFont(font28);
		panelMsg.add(lbPass);

		JLabel lbPass2 = new JLabel("关/总共10关");
		lbPass2.setFont(font14);
		panelMsg.add(lbPass2);

		JPanel panelTime = new JPanel();
		panelTime.setBorder(new TitledBorder("时间"));
		panelTime.setLayout(new GridLayout(2, 1));

		final JLabel lbSysTime = new JLabel();
		final JLabel lbUserTime = new JLabel();

		panelTime.add(lbSysTime, BorderLayout.NORTH);
		panelTime.add(lbUserTime, BorderLayout.SOUTH);

		Timer sysTimeAction = new Timer(500, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				long timeMillis = System.currentTimeMillis();
				SimpleDateFormat df = new SimpleDateFormat(
						"yyyy-MM-dd HH:mm:ss");
				lbSysTime.setText("    系统时间：  " + df.format(timeMillis));
			}
		});
		sysTimeAction.start();

		userTimeAction = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (!isPaused) {
					lbUserTime.setText("    您已用时：  " + (++usedTime) + " sec.");
				}
			}
		});
		userTimeAction.start();

		panelComponent.add(panelLeft, BorderLayout.WEST);
		panelComponent.add(panelMsg, BorderLayout.CENTER);
		panelComponent.add(panelTime, BorderLayout.EAST);

		createSettingsPanel();

		this.add(panelComponent, BorderLayout.NORTH);
	}

	private void createSettingsPanel() {
		panelSettings = new JPanel();
		panelSettings.setLayout(new BorderLayout());
		panelSettings.setBackground(new Color(255, 204, 153, 240));
		panelSettings.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(new Color(255, 153, 102), 2),
				"设置面板",
				TitledBorder.CENTER,
				TitledBorder.TOP,
				new Font("", Font.BOLD, 16),
				new Color(102, 51, 0)
		));

		JPanel contentPanel = new JPanel();
		contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
		contentPanel.setBackground(new Color(255, 204, 153, 240));
		contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

		btnHome = new JButton() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

				int width = getWidth();
				int height = getHeight();
				int padding = 10;

				g2d.setColor(new Color(102, 51, 0));
				int[] xPoints = {width/2, padding, width - padding};
				int[] yPoints = {padding, height/2, height/2};
				g2d.fillPolygon(xPoints, yPoints, 3);

				g2d.setColor(new Color(153, 102, 51));
				g2d.fillRect(width/4, height/2, width/2, height/2 - padding);

				g2d.setColor(new Color(102, 51, 0));
				g2d.fillRect(width/2 - 5, height/2 + 10, 10, 15);
			}
		};

		btnHome.setPreferredSize(new Dimension(80, 80));
		btnHome.setMaximumSize(new Dimension(80, 80));
		btnHome.setMinimumSize(new Dimension(80, 80));
		btnHome.setBackground(new Color(255, 204, 153));
		btnHome.setContentAreaFilled(false);
		btnHome.setFocusPainted(false);
		btnHome.setBorderPainted(false);
		btnHome.setToolTipText("返回主页");

		btnHome.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				returnToMain();
			}
		});

		JLabel lblHome = new JLabel("返回主页");
		lblHome.setFont(new Font("", Font.BOLD, 14));
		lblHome.setForeground(new Color(102, 51, 0));
		lblHome.setAlignmentX(Component.CENTER_ALIGNMENT);

		JPanel homePanel = new JPanel();
		homePanel.setLayout(new BoxLayout(homePanel, BoxLayout.Y_AXIS));
		homePanel.setBackground(new Color(255, 204, 153, 240));
		homePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		homePanel.add(btnHome);
		homePanel.add(Box.createRigidArea(new Dimension(0, 10)));
		homePanel.add(lblHome);

		JButton btnResume = new JButton("继续游戏");
		btnResume.setFont(new Font("", Font.BOLD, 16));
		btnResume.setPreferredSize(new Dimension(150, 40));
		btnResume.setMaximumSize(new Dimension(150, 40));
		btnResume.setBackground(new Color(255, 153, 102));
		btnResume.setForeground(Color.WHITE);
		btnResume.setFocusPainted(false);
		btnResume.setAlignmentX(Component.CENTER_ALIGNMENT);

		btnResume.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				toggleSettings();
			}
		});

		contentPanel.add(homePanel);
		contentPanel.add(Box.createRigidArea(new Dimension(0, 30)));
		contentPanel.add(btnResume);

		panelSettings.add(contentPanel, BorderLayout.CENTER);

		JLayeredPane layeredPane = getLayeredPane();
		panelSettings.setBounds(100, 100, 300, 300);
		panelSettings.setVisible(false);
		layeredPane.add(panelSettings, JLayeredPane.POPUP_LAYER);
	}

	private void toggleSettings() {
		isSettingsVisible = !isSettingsVisible;
		if (isSettingsVisible) {
			if (!isPaused) {
				togglePause();
			}
			panelSettings.setVisible(true);
			btnSettings.setText("关闭");
		} else {
			panelSettings.setVisible(false);
			btnSettings.setText("设置");
		}
	}

	private void togglePause() {
		isPaused = !isPaused;
		if (isPaused) {
			btnPause.setText("继续");
			lblPauseStatus.setText("游戏已暂停");
			if (panelCanvers != null) {
				panelCanvers.setEnabled(false);
			}
		} else {
			btnPause.setText("暂停");
			lblPauseStatus.setText("");
			if (panelCanvers != null) {
				panelCanvers.setEnabled(true);
			}
		}
	}

	private void returnToMain() {
		if (userTimeAction != null) {
			userTimeAction.stop();
		}
		this.dispose();
		if (mainFrame != null) {
			pass = 1;
			usedTime = 0;
			mainFrame.setVisible(true);
		} else {
			MainFrame newMainFrame = new MainFrame();
			newMainFrame.setVisible(true);
		}
	}

	private void init() {
		ImageIcon image = new ImageIcon("icon/icon.png");
		this.setIconImage(image.getImage());
		this.setSize(515, 600);
		this.setLocation(500, 50);
		this.setTitle("数独游戏(By：侯龙超)");
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
