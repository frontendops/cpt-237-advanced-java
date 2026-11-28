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
        // Instantiate or call ArcherAttack methods
        ArcherAttack prepare = new ArcherAttack();
        // deal 5 base damage
        // deal extra 15 damage from ArcherAttack extraDamage implementation
        prepare.attack();

        this.processor.applyAction(prepare.attack());
        this.resultCallback.accept(prepare.attack());
    }

    private void executeKnightAttack() {
        KnightAttack prepare = new KnightAttack();
        // deal 5 base damage
        // deal extra 10 damage from KnightAttack extraDamage implementation

        // Static method reference
        this.processor.applyAction(prepare.attack());
        this.resultCallback.accept(prepare.attack());

    }

    // Lambda usage

    private void executeWizardAttack() {
        int damageAmount = 5; // Effectively final usage

        // no intermediary class, using the attackInterface + lambda
        AttackInterface prepare = () -> new PlayerAction(damageAmount, "attack", "Wizard attacks using magic for 5hp.");
        // heal for 5 hp

        this.processor.applyAction(prepare.attack());
        this.resultCallback.accept(prepare.attack());

    }
}
