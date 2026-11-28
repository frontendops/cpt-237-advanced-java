package battle;
public class PlayerAction {
    private int amount;
    private String action;
    private String description;

    public PlayerAction(int amount, String action, String description) {
        this.amount = amount;
        this.action = action;
        this.description = description;
    }

    public int getAmount() {
        return amount;
    }

    public String getAction() {
        return action;
    }

    public String getDescription() {
        return description;
    }
}