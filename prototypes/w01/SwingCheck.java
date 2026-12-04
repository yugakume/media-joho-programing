import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

/** 基本的なSwing部品と日本語を確認するための独立したサンプル。 */
public final class SwingCheck {
    private static final String TITLE = "総理大臣を目指せ！";
    private static final String[] SQUARES = {"開始", "演説", "移動", "休憩"};
    private static final Font FONT = new Font("Dialog", Font.PLAIN, 20);
    private final JPanel panel = new JPanel(new BorderLayout(12, 12));
    private final JLabel status = label("仮データ：サイコロを押してください");
    private final JButton roll = new JButton("サイコロ");

    private SwingCheck() {
        panel.add(label(TITLE + "／仮表示・未結合"), BorderLayout.NORTH);
        JPanel board = new JPanel(new GridLayout(2, 2, 8, 8));
        for (String square : SQUARES) {
            board.add(label(square));
        }
        panel.add(board, BorderLayout.CENTER);

        JPanel players = new JPanel(new GridLayout(4, 1));
        for (int player = 1; player <= 4; player++) {
            players.add(label("プレイヤー" + player + "　権力 0　資金 0"));
        }
        panel.add(players, BorderLayout.EAST);

        JPanel controls = new JPanel();
        roll.setFont(FONT);
        roll.addActionListener(event -> status.setText("仮データ：出目は 3"));
        controls.add(roll);
        controls.add(status);
        panel.add(controls, BorderLayout.SOUTH);
    }

    private static JLabel label(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(FONT);
        return label;
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 1 && "--smoke".equals(args[0])) {
            SwingUtilities.invokeAndWait(() -> {
                SwingCheck sample = new SwingCheck();
                sample.panel.setSize(1280, 720);
                sample.panel.doLayout();
                sample.roll.doClick(0);
                if (!sample.status.getText().equals("仮データ：出目は 3")) {
                    throw new AssertionError("ボタンの表示が更新されない");
                }
                BufferedImage image = new BufferedImage(1280, 720, BufferedImage.TYPE_INT_RGB);
                java.awt.Graphics2D graphics = image.createGraphics();
                try {
                    sample.panel.printAll(graphics);
                } finally {
                    graphics.dispose();
                }
                System.out.println("Swing部品の生成・描画とボタン操作を確認");
                System.out.println("タイトルの全字形を表示可能: " + (FONT.canDisplayUpTo(TITLE) == -1));
            });
            return;
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(TITLE + "（起動確認）");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setContentPane(new SwingCheck().panel);
            frame.setSize(1280, 720);
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
