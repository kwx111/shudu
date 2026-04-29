package hlc.shudu.ui;

import java.awt.Color;
import java.awt.Font;
import java.util.Stack;

import javax.swing.JButton;

public class ShuduCell extends JButton {
	private Stack<String> historyStack;
	private Color originalBackground;
	private boolean isHighlighted = false;
	private boolean isOriginal = false;
	
	public ShuduCell(){
		this.setSize(50,50);
		Font font = new Font("",2,24);
		this.setFont(font);
		this.originalBackground = new Color(255,153,102);
		this.setBackground(originalBackground);
		this.setForeground(Color.BLUE);
		historyStack = new Stack<String>();
	}

	public Color getOriginalBackground() {
		return originalBackground;
	}

	public void setOriginalBackground(Color originalBackground) {
		this.originalBackground = originalBackground;
	}

	public boolean isHighlighted() {
		return isHighlighted;
	}

	public void setHighlighted(boolean highlighted) {
		isHighlighted = highlighted;
		if (highlighted) {
			this.setBackground(new Color(255, 255, 0));
		} else {
			this.setBackground(originalBackground);
		}
	}

	public boolean isOriginal() {
		return isOriginal;
	}

	public void setOriginal(boolean original) {
		isOriginal = original;
	}
	
	public void saveToHistory() {
		String currentText = this.getText();
		if (!currentText.isEmpty()) {
			historyStack.push(currentText);
		}
	}
	
	public boolean hasHistory() {
		return !historyStack.isEmpty();
	}
	
	public String undo() {
		if (!historyStack.isEmpty()) {
			return historyStack.pop();
		}
		return "";
	}
	
	public void clearHistory() {
		historyStack.clear();
	}
}
