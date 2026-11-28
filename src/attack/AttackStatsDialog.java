package attack;
import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.GridLayout;
import java.util.function.Function;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import battle.Battle;

public class AttackStatsDialog extends JDialog {
    public AttackStatsDialog(Battle owner) {
        super(owner, "Attack Stats");

        // border layout
        setLayout(new BorderLayout());


        add(new JLabel("Archer attack deals 20 damage total.", JLabel.CENTER), BorderLayout.NORTH);
        add(new JLabel("Knight attack deals 15 damage total.", JLabel.CENTER), BorderLayout.CENTER);
        add(new JLabel("Wizard attack deals 10 damage total.", JLabel.CENTER), BorderLayout.SOUTH);


        setSize(320, 200);
        // Dialog method to set window on top of the battle window
        setLocationRelativeTo(owner);
    }
}
