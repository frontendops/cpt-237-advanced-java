package defend;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Consumer;
import java.util.function.Supplier;

import battle.BattleProcessor;
import battle.PlayerAction;

public class DefendActionHandler implements ActionListener {

    private String characterName; // "Archer", "Knight", "Wizard"
    private final BattleProcessor processor;
    // display results dialog
    private final Consumer<PlayerAction> resultCallback;

    public DefendActionHandler(String characterName, BattleProcessor processor, Consumer<PlayerAction> resultCallback) {
        this.characterName = characterName;
        this.processor = processor;
        this.resultCallback = resultCallback;
    }

    public void actionPerformed(ActionEvent e) {
        System.out.println(characterName + " defends!");

        // bounded method reference
        Supplier<String> selectedCharacter = this.characterName::toLowerCase;

        this.processor.applyAction(new PlayerAction(5, "heal", selectedCharacter.get() + " heals for 5hp!"));
        this.resultCallback.accept(new PlayerAction(5, "heal", selectedCharacter.get() + " heals for 5hp!"));

    }

}
