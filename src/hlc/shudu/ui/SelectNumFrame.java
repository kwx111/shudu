package hlc.shudu.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

public class SelectNumFrame extends JDialog implements MouseListener, FocusListener {
	private ShuduCell cell;
	private JButton[] numButtons;
	private JButton btnDelete;
	private JButton btnUndo;
	private Stack<String> historyStack;

	public void setCell(ShuduCell cell) {
		this.cell = cell;
	}

	public SelectNumFrame(){
		this.setUndecorated(true);
		this.setSize(150, 220);
		this.setBackground(new Color(255,204,153, 123));
		this.setLayout(null);
		this.setModal(true);

		historyStack = new Stack<String>();

		addNum();
		addActionButtons();
		addMouseListenerToRootPane();
	}

	private void addMouseListenerToRootPane() {
		this.addFocusListener(this);

		MouseAdapter adapter = new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				Component source = e.getComponent();
				if (source == SelectNumFrame.this.getContentPane() || source == SelectNumFrame.this) {
					dispose();
				}
			}
		};
		this.getContentPane().addMouseListener(adapter);
		this.addMouseListener(adapter);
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
		btnDelete.setLocation(5, 160);
		btnDelete.setFont(new Font("", Font.BOLD, 14));
		btnDelete.setBackground(new Color(255, 102, 102));
		btnDelete.setForeground(Color.WHITE);
		btnDelete.setFocusPainted(false);
		btnDelete.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if ((e.getModifiers() & InputEvent.BUTTON1_MASK) != 0) {
					if (cell != null && !cell.getText().isEmpty()) {
						historyStack.push(cell.getText());
						cell.setText("");
					}
				}
				dispose();
			}
		});
		this.add(btnDelete);

		btnUndo = new JButton("回撤");
		btnUndo.setSize(70, 50);
		btnUndo.setLocation(75, 160);
		btnUndo.setFont(new Font("", Font.BOLD, 14));
		btnUndo.setBackground(new Color(102, 178, 255));
		btnUndo.setForeground(Color.WHITE);
		btnUndo.setFocusPainted(false);
		btnUndo.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if ((e.getModifiers() & InputEvent.BUTTON1_MASK) != 0) {
					if (cell != null && !historyStack.isEmpty()) {
						String lastValue = historyStack.pop();
						cell.setText(lastValue);
					}
				}
				dispose();
			}
		});
		this.add(btnUndo);
	}

	@Override
	public void focusGained(FocusEvent e) {
	}

	@Override
	public void focusLost(FocusEvent e) {
		dispose();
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
					String currentText = cell.getText();
					if (!currentText.isEmpty()) {
						historyStack.push(currentText);
					}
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
