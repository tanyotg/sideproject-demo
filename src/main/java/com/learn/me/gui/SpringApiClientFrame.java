package com.learn.me.gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingWorker;

/**
 * JFrame 結合 Spring Boot API 示範：
 * 先啟動 DemoApplication (port 8081, context-path /dev)，
 * 再執行本視窗即可透過按鈕呼叫你的 Spring Boot REST API。
 */
public class SpringApiClientFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final String BASE_URL = "http://localhost:8081/dev";

	private final HttpClient httpClient = HttpClient.newBuilder()
			.connectTimeout(Duration.ofSeconds(5))
			.build();

	private JTextField urlField;
	private JTextArea resultArea;
	private JLabel statusLabel;
	private JButton sendButton;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			SpringApiClientFrame frame = new SpringApiClientFrame();
			frame.setVisible(true);
		});
	}

	public SpringApiClientFrame() {
		setTitle("Spring Boot API 桌面測試器 (JFrame + HttpClient)");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(720, 480);
		setLocationRelativeTo(null);

		JPanel contentPane = new JPanel(new BorderLayout(8, 8));
		contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		// ===== 上方（North）：操作區（兩列上下排）=====
		JPanel topPanel = new JPanel();
		topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

		// 第一列：網址輸入框 + 發送按鈕
		JPanel urlRow = new JPanel(new BorderLayout(6, 0));
		urlRow.add(new JLabel("API 網址："), BorderLayout.WEST);
		urlField = new JTextField(BASE_URL + "/hello");
		urlField.setFont(new Font("Microsoft JhengHei", Font.PLAIN, 14));
		urlRow.add(urlField, BorderLayout.CENTER);
		sendButton = new JButton("發送 GET 請求");
		sendButton.addActionListener(e -> callApi(urlField.getText().trim()));
		urlRow.add(sendButton, BorderLayout.EAST);

		// 第二列：快速測試你現有的 4 支 HelloController API
		JPanel quickRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
		quickRow.add(new JLabel("快速呼叫："));
		quickRow.add(createQuickButton("/hello"));
		quickRow.add(createQuickButton("/api/message"));
		quickRow.add(createQuickButton("/api/messageUUID"));
		quickRow.add(createQuickButton("/api/product"));

		topPanel.add(urlRow);
		topPanel.add(quickRow);
		contentPane.add(topPanel, BorderLayout.NORTH);

		// ===== 中間（Center）：結果顯示區 =====
		resultArea = new JTextArea();
		resultArea.setEditable(false); // 唯讀顯示區
		resultArea.setLineWrap(true);
		resultArea.setWrapStyleWord(true);
		resultArea.setFont(new Font("Microsoft JhengHei", Font.PLAIN, 14));
		resultArea.setText("請先啟動 Spring Boot (DemoApplication)，再點上方按鈕呼叫 API。");
		contentPane.add(new JScrollPane(resultArea), BorderLayout.CENTER);

		// ===== 下方（South）：狀態列 =====
		statusLabel = new JLabel("就緒");
		contentPane.add(statusLabel, BorderLayout.SOUTH);
	}

	private JButton createQuickButton(String path) {
		JButton btn = new JButton(path);
		btn.addActionListener(e -> {
			String fullUrl = BASE_URL + path;
			urlField.setText(fullUrl);
			callApi(fullUrl);
		});
		return btn;
	}

	private void callApi(String url) {
		sendButton.setEnabled(false);
		statusLabel.setText("連線中：" + url + " ...");

		// 用 SwingWorker 在背景執行緒發 HTTP 請求，避免視窗卡住
		new SwingWorker<String, Void>() {
			private int statusCode = -1;

			@Override
			protected String doInBackground() throws Exception {
				HttpRequest request = HttpRequest.newBuilder()
						.uri(URI.create(url))
						.timeout(Duration.ofSeconds(5))
						.GET()
						.build();
				HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
				statusCode = response.statusCode();
				return response.body();
			}

			@Override
			protected void done() {
				sendButton.setEnabled(true);
				try {
					String body = get();
					statusLabel.setText("完成！HTTP 狀態碼：" + statusCode);
					resultArea.setText(body);
				} catch (Exception ex) {
					statusLabel.setText("連線失敗");
					resultArea.setText("呼叫失敗！請確認 Spring Boot (DemoApplication) 是否已啟動在 port 8081。\n\n錯誤訊息：\n"
							+ ex.getCause());
				}
			}
		}.execute();
	}
}
