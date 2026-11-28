package battle;
import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.GridLayout;
import java.util.function.Function;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BattleResultsDialog extends JDialog {
    public BattleResultsDialog(
            Battle owner, PlayerAction action, BattleProcessor processor) {
        super(owner, "Round Results");

        setLayout(new BorderLayout(10, 10));

        // Unbounded method reference: the PlayerAction instance is supplied by apply().
        Function<PlayerAction, String> descriptionGetter = PlayerAction::getDescription;

        JLabel actionLabel = new JLabel( descriptionGetter.apply(action),
                JLabel.CENTER);

        add(new JLabel("Player HP: " + processor.getPlayerHp() + "/ " + processor.getPlayerOriginalHp(), JLabel.CENTER), BorderLayout.CENTER);
        add(new JLabel("Enemy HP: " + processor.getEnemyHp() + "/ " + processor.getEnemyOriginalHp(), JLabel.CENTER), BorderLayout.PAGE_END);

        JButton closeButton = new JButton("Close");
        // JDialog method to close
        closeButton.addActionListener(e -> dispose());

        add(actionLabel, BorderLayout.NORTH);
        add(closeButton, BorderLayout.SOUTH);

        setSize(320, 180);
        // Dialog method to set window on top of the battle window
        setLocationRelativeTo(owner);
    }
}
