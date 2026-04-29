package hlc.shudu.ui;

import java.awt.Color;
import java.awt.Font;
import java.util.Stack;

import javax.swing.JButton;

public class ShuduCell extends JButton {
	private Stack<String> historyStack;
	
	public ShuduCell(){
		this.setSize(50,50);
		Font font = new Font("",2,24);
		this.setFont(font);
		this.setBackground(new Color(255,153,102));
		this.setForeground(Color.BLUE);
		historyStack = new Stack<String>();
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
