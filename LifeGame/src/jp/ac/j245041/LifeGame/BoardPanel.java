package jp.ac.j245041.LifeGame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.util.List;

import javax.swing.JPanel;

/**
 * 人生ゲームの盤面を描くパネル。
 * マスを蛇行状に並べ、プレイヤーのコマを色付きの丸で描く。
 */
public class BoardPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	private static final int COLS = 6;      // 1行に並べるマスの数
	private static final int CELL_W = 90;   // マスの幅
	private static final int CELL_H = 60;   // マスの高さ
	private static final int MARGIN = 20;   // 盤面の余白

	private static final Color[] PLAYER_COLORS = {
		Color.RED, Color.BLUE, new Color(0, 150, 0), Color.ORANGE
	};

	private final List<Player> players;
	private final int squareCount;

	public BoardPanel(List<Player> players, int squareCount) {
		this.players = players;
		this.squareCount = squareCount;
		int rows = (squareCount + COLS - 1) / COLS;
		setPreferredSize(new Dimension(MARGIN * 2 + COLS * CELL_W, MARGIN * 2 + rows * CELL_H));
		setBackground(new Color(240, 248, 255));
	}

	/** マス番号から、そのマスの左上の座標を求める(偶数行は左→右、奇数行は右→左) */
	private Point pointOf(int index) {
		int row = index / COLS;
		int col = index % COLS;
		if (row % 2 == 1) {
			col = COLS - 1 - col;
		}
		return new Point(MARGIN + col * CELL_W, MARGIN + row * CELL_H);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// マスを描く
		for (int i = 0; i < squareCount; i++) {
			Point p = pointOf(i);
			if (i == 0) {
				g2.setColor(new Color(200, 230, 255));   // スタート
			} else if (i == squareCount - 1) {
				g2.setColor(new Color(255, 220, 220));   // ゴール
			} else {
				g2.setColor(Color.WHITE);
			}
			g2.fillRect(p.x, p.y, CELL_W - 4, CELL_H - 4);
			g2.setColor(Color.GRAY);
			g2.drawRect(p.x, p.y, CELL_W - 4, CELL_H - 4);

			String label = (i == 0) ? "スタート" : (i == squareCount - 1) ? "ゴール" : String.valueOf(i);
			g2.setColor(Color.BLACK);
			g2.drawString(label, p.x + 6, p.y + 16);
		}

		// コマを描く(同じマスにいても重ならないよう横にずらす)
		for (int i = 0; i < players.size(); i++) {
			Player player = players.get(i);
			Point p = pointOf(player.getPosition());
			int x = p.x + 8 + (i % 4) * 18;
			int y = p.y + CELL_H - 28;
			g2.setColor(PLAYER_COLORS[i % PLAYER_COLORS.length]);
			g2.fillOval(x, y, 16, 16);
			g2.setColor(Color.BLACK);
			g2.drawOval(x, y, 16, 16);
		}
	}
}
