package battle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;

public class BattleBtnHandler implements ActionListener {
    JLabel strengthLabel, defenseLabel, speedLabel, critLabel;
    String characterName;

    public BattleBtnHandler(JLabel strengthLabel, JLabel defenseLabel, JLabel speedLabel, JLabel critLabel,
            String characterName) {
        this.strengthLabel = strengthLabel;
        this.defenseLabel = defenseLabel;
        this.speedLabel = speedLabel;
        this.critLabel = critLabel;
        this.characterName = characterName;
    }// constructor

    public void actionPerformed(ActionEvent e) {
        System.out.println("opening the battle window");
        Battle battleWindow = new Battle(this.strengthLabel, this.defenseLabel, this.speedLabel, this.critLabel,
                this.characterName);

    }// actionPerformed() method
}