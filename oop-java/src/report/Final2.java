package report;

import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Final2 extends JFrame implements ActionListener {
	private static final long serialVersionUID = 1L;

	String[] words = new String[201];
	int[] checked = new int[201]; // 나왔던 단어 체크하는 배열
	int word_length; // 단어의 길이
	int guessNum; // 맞추는 횟수 (10번만에 맞추는지 8번만에 맞추는지)
	int level; // 게임 난이도
	char[] word1 = new char[12]; // 프로그램 안에서 돌아가는 char
	String[] slevel = { "Easy", "Medium", "Hard" }; // 난이도
	String[] word2 = new String[12]; // 화면에 출력할 String
	String check_word;
	double wins;
	double looses;
	double winningProsentige;

	JButton[] alpha = new JButton[26];

	JButton begin = new JButton("BEGIN");
	JButton hint = new JButton("HINT");
	JButton easy = new JButton("EASY");
	JButton medium = new JButton("MEDIUM");
	JButton hard = new JButton("HARD");
	JLabel text = new JLabel("Skill level: ", JLabel.LEFT); // 레벨 레이블로 띄우기

	JPanel displayTOP = new JPanel();
	JPanel display1 = new JPanel();
	JPanel display2 = new JPanel();

	Font normalFont = new Font("Arial", Font.BOLD, 16);
	Font warningFont = new Font("Arial", Font.BOLD, 20);

	boolean hintOn = false;

	public void hintButtonListener(ActionEvent event) {
		String typed2 = event.getActionCommand(); // 어떤 버튼을 눌렀는지 알려줌
		if (typed2.equals("HINT")) {
			if (hintOn = false) {
				hintOn = true;
			} else {
				hintOn = false;
			}
		}
		System.out.println(11);
	}

	public Final2() {
		setTitle("행맨 게임");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(850, 700);
		setVisible(true);
	}

	public void init() {
		for (int i = 0; i < 26; i++) {
			alpha[i] = new JButton("" + (char) ('A' + i));
			alpha[i].addActionListener(this);
			alpha[i].setBackground(Color.orange);
			display1.add(alpha[i]);
			alpha[i].setEnabled(false);
		}

		begin.addActionListener(this);
		hint.addActionListener(this);
		easy.addActionListener(this);
		medium.addActionListener(this);
		hard.addActionListener(this);

		GridLayout aaa = new GridLayout(3, 0); // 전체 panel에 대한 layout 설정
		FlowLayout bbb = new FlowLayout(); // displayTOP에 대한 layout // begin버튼
		FlowLayout ccc = new FlowLayout(); // display2에 대한 layout
		GridLayout ddd = new GridLayout(); // display1에 대한 layout // 알파벳

		Container root = getContentPane(); // 컨테이너 타입의 객체 root
		root.setLayout(aaa); // grid
		root.setBackground(Color.white);

		displayTOP.add(begin);
		displayTOP.setLayout(bbb);
		displayTOP.setBackground(Color.white);

		displayTOP.add(hint);
		displayTOP.setLayout(bbb);
		displayTOP.setBackground(Color.white);

		root.add(displayTOP); // TOP을 컨테이너에 등록
		display1.setLayout(ddd);
		display1.setBackground(Color.white);

		root.add(display1);

		display2.setLayout(ccc);
		display2.setBackground(Color.white);
		display2.add(text);
		display2.add(easy);
		display2.add(medium);
		display2.add(hard);
		root.add(display2);
		setContentPane(root);

		// begin이 눌리면 그때부터 활성화 (true)
		easy.setEnabled(false);
		medium.setEnabled(true);
		hard.setEnabled(true);

		words = new String[] { "apple", "banana", "circle", "drill", "example", "friend", "girl", "horizon", "juice",
				"knife", "limit", "monkey", "number", "operation", "pizza" };

		for (int i = 0; i < checked.length; i++) {
			checked[i] = 0; // 아직 선택되지 않은 단어 (0)으로 초기화
		}

		for (int i = 0; i < 12; i++) {
			word1[i] = ' '; // character // 프로그램 안에서 맞는지 틀린지
			word2[i] = " "; // string // 화면에 내보낼 때
		}

		/* 필요한 변수들의 초기치 설정 */
		wins = 0;
		looses = 0;
		winningProsentige = 0.0;
	}

	public void paint(Graphics screen) {
		super.paint(screen);
		Graphics2D screen2D = (Graphics2D) screen;
		screen2D.setFont(warningFont);

		screen2D.drawOval(60, 80, 20, 20); // 얼굴
		screen2D.drawLine(70, 60, 70, 80); // 밧줄
		screen2D.drawLine(70, 60, 130, 60); // 윗막대
		screen2D.drawLine(130, 60, 130, 170); // 기둥
		screen2D.drawLine(60, 170, 160, 170); // 받침대

		if (level == 0) {
			switch (guessNum) {
			case 10:
				screen2D.drawLine(78, 140, 85, 150); // 오른 다리 (끝쪽 절반)
			case 9:
				screen2D.drawLine(70, 130, 78, 140); // 오른 다리 (몸쪽 절반)
			case 8:
				screen2D.drawLine(62, 140, 55, 150); // 왼 다리 (끝쪽 절반)
			case 7:
				screen2D.drawLine(70, 130, 62, 140); // 왼 다리 (몸쪽 절반)
			case 6:
				screen2D.drawLine(80, 110, 90, 110); // 오른팔 (끝쪽 절반)
			case 5:
				screen2D.drawLine(70, 110, 80, 110); // 오른팔 (몸쪽 절반)
			case 4:
				screen2D.drawLine(50, 110, 60, 110); // 왼팔 (끝쪽 절반)
			case 3:
				screen2D.drawLine(60, 110, 70, 110); // 왼팔 (몸쪽 절반)
			case 2:
				screen2D.drawLine(70, 115, 70, 130); // 몸통 (아래 절반)
			case 1:
				screen2D.drawLine(70, 100, 70, 115); // 몸통 (위 절반)
			}
		}

		if (level == 1) {
			switch (guessNum) {
			case 8:
				screen2D.drawLine(70, 130, 85, 150); // 오른 다리
			case 7:
				screen2D.drawLine(70, 130, 55, 150); // 왼 다리
			case 6:
				screen2D.drawLine(80, 110, 90, 110); // 오른팔 (끝쪽 절반)
			case 5:
				screen2D.drawLine(70, 110, 80, 110); // 오른팔 (몸쪽 절반)
			case 4:
				screen2D.drawLine(50, 110, 60, 110); // 왼팔 (끝쪽 절반)
			case 3:
				screen2D.drawLine(60, 110, 70, 110); // 왼팔 (몸쪽 절반)
			case 2:
				screen2D.drawLine(70, 115, 70, 130); // 몸통 (아래 절반)
			case 1:
				screen2D.drawLine(70, 100, 70, 115); // 몸통 (위 절반)
			}
		}

		if (level == 2) {
			switch (guessNum) {
			case 6:
				screen2D.drawLine(70, 130, 85, 150); // 오른 다리
			case 5:
				screen2D.drawLine(70, 130, 55, 150); // 왼 다리
			case 4:
				screen2D.drawLine(70, 110, 90, 110); // 오른팔
			case 3:
				screen2D.drawLine(50, 110, 70, 110); // 왼팔
			case 2:
				screen2D.drawLine(70, 115, 70, 130); // 몸통 (아래 절반)
			case 1:
				screen2D.drawLine(70, 100, 70, 115); // 몸통 (위 절반)
			}
		}

		screen2D.setColor(Color.RED);
		screen2D.drawString(Integer.toString(guessNum) + " guesses left", 340, 240);
		screen2D.setFont(normalFont);
		screen2D.setColor(Color.BLACK);
		screen2D.drawString("Current skill level: " + slevel[level], 300, 220);
		screen2D.drawString("Wins ", 220, 200);
		screen2D.drawString(Integer.toString((int) wins), 265, 200);
		screen2D.drawString("Looses", 300, 200);
		screen2D.drawString(Integer.toString((int) looses), 365, 200);
		screen2D.drawString("WinningProsentige", 400, 200);
		screen2D.drawString(Double.toString(winningProsentige) + "%", 555, 200);

		screen2D.setFont(normalFont);
		screen2D.setColor(Color.BLACK);
		switch (word_length) {
		case 12:
			screen2D.drawString(word2[11], 520, 150);
		case 11:
			screen2D.drawString(word2[10], 500, 150);
		case 10:
			screen2D.drawString(word2[9], 480, 150);
		case 9:
			screen2D.drawString(word2[8], 460, 150);
		case 8:
			screen2D.drawString(word2[7], 440, 150);
		case 7:
			screen2D.drawString(word2[6], 420, 150);
		case 6:
			screen2D.drawString(word2[5], 400, 150);
		case 5:
			screen2D.drawString(word2[4], 380, 150);
		case 4:
			screen2D.drawString(word2[3], 360, 150);
		case 3:
			screen2D.drawString(word2[2], 340, 150);
		case 2:
			screen2D.drawString(word2[1], 320, 150);
		case 1:
			screen2D.drawString(word2[0], 300, 150);

		}
	}

	String sel_Word;

	public void wordSelect() {
		double sel_num = Math.random() * words.length;
		int selection = (int) Math.floor(sel_num);
		while (true) { /* 이미 선택된 단어가 다시 선택되는 경우는 배제해야 함 */
			// 나왔던 단어가 또 나오면 안됨
			if (checked[selection] == 0) { // 아직 뽑힌 단어가 아니라면 0
				checked[selection] = 1;
				break;
			} else {
				selection = (int) Math.floor(Math.random() * words.length);
			}
		}
		if (words[selection] != null) { // 고른 단어가 null이 아닐때까지
			sel_Word = words[selection].toLowerCase();
			word_length = sel_Word.length();

			char[] temp = sel_Word.toCharArray(); // character 배열로 변환
			for (int index1 = 0; index1 < word_length; index1++) {
				word1[index1] = temp[index1];
			}
			for (int index2 = 0; index2 < word_length; index2++) {
				word2[index2] = "_"; // .또는 _로 유저에게 단어의 철자 수를 알려줌
			}
		}
	}

	public void word_reset() {
		for (int i = 0; i < 12; i++) {
			word2[i] = "_";
		}
		wordSelect();
	}

	public void spell_check(char spell) {
		int check_key = 0;
		for (int i = 0; i < 12; i++) { // 12는 좋은 표현이 아님
			if (word1[i] != ' ') {
				if (word1[i] == spell) {
					word2[i] = "" + spell;
					check_key = 1;
					repaint();
				}
			}
		}

		if (check_key == 0) { // 끝까지 다 찾았는데 check_key가 0이면 특정 알파(a)가 없음
			guessNum--;
			repaint();
		}
		Adjust_display();
		repaint();
	}

	public void Adjust_display() {
		boolean isClear = true;
		for (int i = 0; i < word_length; i++) {
			if (word2[i] == "_") {
				isClear = false;
			}
		}
		if (isClear) {
			for (int i = 0; i < 26; i++) {
				alpha[i].setEnabled(false);
			}
			begin.setEnabled(true);
			if (level == 0) {
				medium.setEnabled(true);
				hard.setEnabled(true);
			} else if (level == 1) {
				easy.setEnabled(true);
				hard.setEnabled(true);
			} else if (level == 2) {
				easy.setEnabled(true);
				medium.setEnabled(true);
			}
			wins++;
			winningProsentige = (wins / (wins + looses)) * 100.0;
			repaint();
		}

		if (guessNum <= 0) { // 단어 추정 실패

			// 버튼 눌릴 수 없게 만듬
			for (int i = 0; i < 26; i++) {
				alpha[i].setEnabled(false);
			}

			// 정답을 화면에 표시
			for (int i = 0; i < 12; i++) {
				word2[i] = "" + word1[i];
			}

			begin.setEnabled(true);
			// level에 따른 버튼 활성화 작업
			if (level == 0) {
				medium.setEnabled(true);
				hard.setEnabled(true);
			} else if (level == 1) {
				easy.setEnabled(true);
				hard.setEnabled(true);
			} else if (level == 2) {
				easy.setEnabled(true);
				medium.setEnabled(true);
			}
			looses++;
			winningProsentige = (wins / (wins + looses)) * 100.0;
			repaint();

		}

	}

	public void actionPerformed(ActionEvent event) {
		String typed = event.getActionCommand(); // 어떤 버튼을 눌렀는지 알려줌
		if (typed.equals("BEGIN")) {
			if (hintOn == false) {
				for (int i = 0; i < 12; i++) {
					word1[i] = ' ';
					word2[i] = "_";
				}

				easy.setEnabled(false);
				medium.setEnabled(false);
				hard.setEnabled(false);

				if (level == 0) {
					guessNum = 10;
				} else if (level == 1) {
					guessNum = 8;
				} else if (level == 2) {
					guessNum = 6;
				}

				repaint();
				for (int i = 0; i < 26; i++) {
					alpha[i].setEnabled(true);
				}

				begin.setEnabled(false);
				word_reset();
			} else {
				for (int i = 0; i < 12; i++) {
					word1[i] = ' ';
					word2[i] = "_";
				}

				easy.setEnabled(false);
				medium.setEnabled(false);
				hard.setEnabled(false);

				if (level == 0) {
					guessNum = 10;
				} else if (level == 1) {
					guessNum = 8;
				} else if (level == 2) {
					guessNum = 6;
				}

				repaint();
				for (int i = 0; i < 26; i++) {
					alpha[i].setEnabled(true);
				}

				begin.setEnabled(false);
				word_reset();
//				word1[3] = sel_Word[3];
//				word2[3] = sel_Word[3];
			}
		}

		for (int i = 0; i < 26; i++) {
			if (alpha[i] == event.getSource()) {
				alpha[i].setEnabled(false);
				spell_check((char) ('a' + i));
			}
		}

		if (typed.equals("EASY")) {
			easy.setEnabled(false);
			medium.setEnabled(true);
			hard.setEnabled(true);
			level = 0;
			repaint();
		}
		if (typed.equals("MEDIUM")) {
			easy.setEnabled(true);
			medium.setEnabled(false);
			hard.setEnabled(true);
			level = 1;
			repaint();
		}
		if (typed.equals("HARD")) {
			easy.setEnabled(true);
			medium.setEnabled(true);
			hard.setEnabled(false);
			level = 2;
			repaint();
		}
	}

	public static void main(String[] args) {
		Final2 h = new Final2();

		h.init();
	}
}
