
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;

public class TabbedPaneExample {
	JFrame f;

	TabbedPaneExample() {
		f = new JFrame();
		JTextArea ta = new JTextArea("123456789101112", 24, 24);

		JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 50, 25);
		slider.setMinorTickSpacing(2);
		slider.setMajorTickSpacing(10);
		slider.setPaintTicks(true);
		slider.setPaintLabels(true);

		JPanel p1 = new JPanel();
		p1.setBounds(20, 20, 200, 200);
		// p1.setLayout(new BoxLayout (this, BoxLayout.Y_AXIS));
		p1.add(new JScrollPane(ta));
		// p1.add(new JScrollPane(ta), BorderLayout.WEST);

		JPanel p2 = new JPanel();
		p2.add(slider);

		JPanel p3 = new JPanel();
		JTabbedPane tp = new JTabbedPane();
		tp.setBounds(50, 50, 300, 300);
		tp.add("main", p1);
		tp.add("visit", p2);
		tp.add("help", p3);
		// f.getContentPane().add(p1, BorderLayout.NORTH);
		f.add(tp);
		f.setSize(400, 400);
		f.setLayout(null);
		f.setVisible(true);
	}

	public static void main(String[] args) {
		new TabbedPaneExample();
	}
}

// 這是測試防護鎖
