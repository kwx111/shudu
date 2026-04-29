package hlc.shudu.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SelectNumFrame extends JDialog implements MouseListener {
	private ShuduCell cell;
	private ShuduCanvers canvers;
	private JButton[] numButtons;
	private JButton btnDelete;
	private JButton btnUndo;
	private JButton btnClearAll;
	private AWTEventListener globalMouseListener;

	public void setCell(ShuduCell cell) {
		this.cell = cell;
	}

	public void setCanvers(ShuduCanvers canvers) {
		this.canvers = canvers;
	}

	public SelectNumFrame(){
		this.setUndecorated(true);
		this.setSize(150, 280);
		this.setBackground(new Color(255,204,153, 123));
		this.setLayout(null);
		this.setModal(false);

		addNum();
		addActionButtons();
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				addGlobalMouseListener();
			}
			
			@Override
			public void windowClosed(WindowEvent e) {
				removeGlobalMouseListener();
			}
		});
	}

	private void addGlobalMouseListener() {
		if (globalMouseListener != null) {
			return;
		}
		globalMouseListener = new AWTEventListener() {
			@Override
			public void eventDispatched(AWTEvent event) {
				if (event instanceof MouseEvent) {
					MouseEvent me = (MouseEvent) event;
					if (me.getID() == MouseEvent.MOUSE_PRESSED) {
						Point clickPoint = me.getLocationOnScreen();
						Rectangle frameBounds = SelectNumFrame.this.getBounds();
						
						if (!frameBounds.contains(clickPoint)) {
							Component source = me.getComponent();
							if (!(source instanceof ShuduCell)) {
								dispose();
							}
						}
					}
				}
			}
		};
		Toolkit.getDefaultToolkit().addAWTEventListener(globalMouseListener, AWTEvent.MOUSE_EVENT_MASK);
	}
	
	private void removeGlobalMouseListener() {
		if (globalMouseListener != null) {
			Toolkit.getDefaultToolkit().removeAWTEventListener(globalMouseListener);
			globalMouseListener = null;
		}
	}

	private void addNum() {
		numButtons = new JButton[9];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				int index = i * 3 + j;
				numButtons[index] = new JButton();
				numButtons[index].setSize(50, 50);
				numButtons[index].setLocation(i*50, j*50);
				numButtons[index].setText(""+(j*3+i+1));
				numButtons[index].setFont(new Font("", Font.BOLD, 20));
				numButtons[index].setBackground(new Color(255, 204, 153));
				numButtons[index].setFocusPainted(false);
				numButtons[index].addMouseListener(this);
				this.add(numButtons[index]);
			}
		}
	}

	private void addActionButtons() {
		btnDelete = new JButton("删除");
		btnDelete.setSize(70, 50);
		btnDelete.setLocation(5, 150);
		btnDelete.setFont(new Font("", Font.BOLD, 14));
		btnDelete.setBackground(new Color(255, 102, 102));
		btnDelete.setForeground(Color.WHITE);
		btnDelete.setFocusPainted(false);
		btnDelete.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if ((e.getModifiers() & InputEvent.BUTTON1_MASK) != 0) {
					if (cell != null && !cell.getText().isEmpty()) {
						cell.saveToHistory();
						cell.setText("");
					}
				}
				dispose();
			}
		});
		this.add(btnDelete);

		btnUndo = new JButton("回撤");
		btnUndo.setSize(70, 50);
		btnUndo.setLocation(75, 150);
		btnUndo.setFont(new Font("", Font.BOLD, 14));
		btnUndo.setBackground(new Color(102, 178, 255));
		btnUndo.setForeground(Color.WHITE);
		btnUndo.setFocusPainted(false);
		btnUndo.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if ((e.getModifiers() & InputEvent.BUTTON1_MASK) != 0) {
					if (cell != null && cell.hasHistory()) {
						String currentText = cell.getText();
						if (!currentText.isEmpty()) {
							cell.saveToHistory();
						}
						String lastValue = cell.undo();
						cell.setText(lastValue);
					}
				}
				dispose();
			}
		});
		this.add(btnUndo);

		btnClearAll = new JButton("清空");
		btnClearAll.setSize(140, 50);
		btnClearAll.setLocation(5, 210);
		btnClearAll.setFont(new Font("", Font.BOLD, 18));
		btnClearAll.setBackground(new Color(255, 153, 51));
		btnClearAll.setForeground(Color.WHITE);
		btnClearAll.setFocusPainted(false);
		btnClearAll.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if ((e.getModifiers() & InputEvent.BUTTON1_MASK) != 0) {
					if (canvers != null) {
						int option = JOptionPane.showConfirmDialog(
							SelectNumFrame.this,
							"确定要清空所有已填写的数字吗？",
							"确认清空",
							JOptionPane.YES_NO_OPTION);
						if (option == JOptionPane.YES_OPTION) {
							canvers.clearAllUserInputs();
						}
					}
				}
				dispose();
			}
		});
		this.add(btnClearAll);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
		int modes = e.getModifiers();
		if ((modes & InputEvent.BUTTON1_MASK) != 0) {
			Object source = e.getSource();
			if (source instanceof JButton) {
				JButton btn = (JButton) source;
				if (cell != null) {
					cell.saveToHistory();
					cell.setText(btn.getText());
				}
			}
		}
		this.dispose();
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}
}
