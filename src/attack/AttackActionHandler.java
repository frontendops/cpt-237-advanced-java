package attack;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Consumer;
import java.util.function.Supplier;

import battle.BattleProcessor;
import battle.PlayerAction;

public class AttackActionHandler implements ActionListener {

    private String characterName; // "Archer", "Knight", "Wizard"
    private final BattleProcessor processor;
    // display results dialog
    private final Consumer<PlayerAction> resultCallback;

    public AttackActionHandler(String characterName, BattleProcessor processor, Consumer<PlayerAction> resultCallback) {
        this.characterName = characterName;
        this.processor = processor;
        this.resultCallback = resultCallback;
    }

    public void actionPerformed(ActionEvent e) {
        System.out.println(characterName + " attacks!");

        // bounded method reference
        Supplier<String> selectedCharacter = this.characterName::toLowerCase;

        // Trigger the specific attack class based on selected character
        switch (selectedCharacter.get()) {
            case "archer":
                executeArcherAttack();
                break;
            case "knight":
                executeKnightAttack();
                break;
            case "wizard":
                executeWizardAttack();
                break;
        }
    }

    private void executeArcherAttack() {
        int baseDamage = 15;
        double damageAmount = (baseDamage * processor.getPlayerStrength()) + baseDamage; // Effectively final usage

        // no intermediary class, using the attackInterface + lambda
        AttackInterface prepare = () -> new PlayerAction((int) damageAmount, "attack",
                "Archers attacks using bow for " + (int) damageAmount + "hp." + "Total of " + ((int) damageAmount + 5));

        this.processor.applyAction(prepare.attack());
        this.resultCallback.accept(prepare.attack());
    }

    private void executeKnightAttack() {
        int baseDamage = 10;
        double damageAmount = (baseDamage * processor.getPlayerStrength()) + baseDamage; // Effectively final usage

        // no intermediary class, using the attackInterface + lambda
        AttackInterface prepare = () -> new PlayerAction((int) damageAmount, "attack",
                "Knight attacks close range for " + (int) damageAmount + "hp." + "Total of "
                        + ((int) damageAmount + 5));

        // Static method reference
        this.processor.applyAction(prepare.attack());
        this.resultCallback.accept(prepare.attack());

    }

    // Lambda usage

    private void executeWizardAttack() {
        int baseDamage = 5;
        double damageAmount = (baseDamage * processor.getPlayerStrength()) + baseDamage; // Effectively final usage

        // no intermediary class, using the attackInterface + lambda
        AttackInterface prepare = () -> new PlayerAction((int) damageAmount, "attack",
                "Wizard attacks using magic for " + (int) damageAmount + "hp." + "Total of "
                        + ((int) damageAmount + 5));
        // heal for 5 hp

        this.processor.applyAction(prepare.attack());
        this.resultCallback.accept(prepare.attack());

    }
}
