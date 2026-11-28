package attack;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDialog;
import javax.swing.JLabel;

import battle.Battle;

public class AttackStatsMenuHandler implements ActionListener {
	private Battle owner;

    public AttackStatsMenuHandler(Battle owner) {
    	this.owner = owner;
    }// constructor

    

    public void actionPerformed(ActionEvent e) {
    	AttackStatsDialog dialog = new AttackStatsDialog(this.owner);
    	dialog.setVisible(true);

    }// actionPerformed() method
}