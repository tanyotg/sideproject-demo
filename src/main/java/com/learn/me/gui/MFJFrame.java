package com.learn.me.gui;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class MFJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel displayPanel; // 顯示區 (800x600)

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MFJFrame frame = new MFJFrame();
					frame.setSize(816, 639);         // 實際執行只露出 800x600（多出 16x39 給 Windows 邊框與標題列）
					frame.setResizable(false);       // 鎖定視窗大小，不讓使用者拉大看到外面
					frame.setLocationRelativeTo(null); // 視窗置中顯示
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MFJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 1000); // 設計畫面維持 1280x960 大工作台
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		// 1. 顯示區（使用者看得到）
		displayPanel = new JPanel();
		displayPanel.setBounds(0, 0, 800, 600);
		displayPanel.setLayout(null);
		contentPane.add(displayPanel);
	}
}