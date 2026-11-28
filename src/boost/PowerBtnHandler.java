package boost;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;

import battle.CharacterStats;

public class PowerBtnHandler implements ActionListener {
    JLabel speedLabel, critLabel, strengthLabel, defenseLabel;
    CharacterStats charStats;

    public PowerBtnHandler(JLabel speedLabel, JLabel critLabel, JLabel strengthLabel, JLabel defenseLabel,
            CharacterStats charStats) {
        this.speedLabel = speedLabel;
        this.critLabel = critLabel;
        this.strengthLabel = strengthLabel;
        this.defenseLabel = defenseLabel;
        this.charStats = charStats;
    }// constructor

    private void resetCharStats() {
        // update labels in UI to reflect new stats.
        this.strengthLabel.setText("Strength: " + this.charStats.getStrength());
        this.defenseLabel.setText("Defense : " + this.charStats.getDefense());
        this.speedLabel.setText("Speed: " + this.charStats.getSpeed());
        this.critLabel.setText("Critical : " + this.charStats.getCritical());
        this.strengthLabel.setForeground(Color.black);
        this.defenseLabel.setForeground(Color.black);
        this.speedLabel.setForeground(Color.black);
        this.critLabel.setForeground(Color.black);
    }

    public void actionPerformed(ActionEvent e) {
        resetCharStats();
        // create boosted power stats
        BoostGeneric<PowerBoost> powerBoosted = new BoostGeneric<PowerBoost>(new PowerBoost());
        CharacterStats updatedStats = powerBoosted.updateStats(this.charStats);

        // update labels in UI to reflect new stats.
        this.strengthLabel.setText("Strength: " + updatedStats.getStrength());
        this.strengthLabel.setForeground(Color.BLUE);
        this.defenseLabel.setText("Defense : " + updatedStats.getDefense());
        this.defenseLabel.setForeground(Color.BLUE);

    }// actionPerformed() method
}