package battle;

import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.function.Consumer;
import java.util.function.Function;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class BattleResultsDialog extends JDialog {

    public BattleResultsDialog(
            Battle owner, PlayerAction action, BattleProcessor processor) {
        super(owner, "Enemy Round Results");

        setLayout(new BorderLayout(10, 10));

        // Unbounded method reference: the PlayerAction instance is supplied by apply().
        Function<PlayerAction, String> descriptionGetter = PlayerAction::getDescription;

        JLabel actionLabel = new JLabel(descriptionGetter.apply(action),
                JLabel.CENTER);

        checkGameResult(processor);

        add(actionLabel, BorderLayout.NORTH);

        setSize(400, 180);
        // Dialog method to set window on top of the battle window
        setLocationRelativeTo(owner);
    }

    public BattleResultsDialog(
            Battle owner, PlayerAction action, BattleProcessor processor, Consumer<BattleProcessor> callback) {
        super(owner, "Player Round Results");

        setLayout(new BorderLayout(10, 10));

        // Unbounded method reference: the PlayerAction instance is supplied by apply().
        Function<PlayerAction, String> descriptionGetter = PlayerAction::getDescription;

        JLabel actionLabel = new JLabel(descriptionGetter.apply(action),
                JLabel.CENTER);

        checkGameResult(processor);

        setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);

        // custom close button implementation to kick off enemy turn
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                if (!isGameOver(processor)) {
                    callback.accept(processor);
                }

                dispose();
            }
        });

        add(actionLabel, BorderLayout.NORTH);

        setSize(400, 200);
        // Dialog method to set window on top of the battle window
        setLocationRelativeTo(owner);
    }

    private void checkGameResult(BattleProcessor processor) {
        if (isGameOver(processor) && processor.getPlayerHp() <= 0) {
            add(new JLabel("Game Over: You Lost, Try Again!", JLabel.CENTER), BorderLayout.CENTER);
            return;
        } else if (isGameOver(processor) && processor.getEnemyHp() <= 0) {
            add(new JLabel("Game Over: You Won, Great work!", JLabel.CENTER), BorderLayout.CENTER);
            return;
        }

        add(new JLabel("Player HP: " + processor.getPlayerHp() + "/ " + processor.getPlayerOriginalHp(),
                JLabel.CENTER), BorderLayout.CENTER);
        add(new JLabel("Enemy HP: " + processor.getEnemyHp() + "/ " + processor.getEnemyOriginalHp(),
                JLabel.CENTER), BorderLayout.PAGE_END);
    }

    private boolean isGameOver(BattleProcessor processor) {
        return processor.getPlayerHp() <= 0 || processor.getEnemyHp() <= 0;
    }
}
