package battle;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import attack.AttackActionHandler;
import attack.AttackStatsMenuHandler;
import concurrent.EnemyTurn;
import defend.DefendActionHandler;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class Battle extends JFrame implements KeyListener {
    private FlowLayout flowLayoutMgr;
    private final BattleProcessor processor;
    // Menu Bar invocation
    private JMenuBar menuMB = new JMenuBar();
    private JMenu infoM;
    private JMenuItem attackStatsI;
    private JLabel strengthLabel, defenseLabel, speedLabel, critLabel;
    private JButton attackBtn, healBtn;
    private String selectedCharacter;
    private AttackActionHandler attackActionHandler;
    private DefendActionHandler defendActionHandler;

    private JLabel displayPicJL, enemyPicJl, hpLabel;

    private ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    private ImageIcon[] characterImages = {
            new ImageIcon("static/archer-battle.png"),
            new ImageIcon("static/knight-battle.png"),
            new ImageIcon("static/wizard-battle.png"),
            new ImageIcon("static/enemy.png"),
    };

    private Image[] scaledPictures = new Image[characterImages.length];// scale code

    // keyboard listener methods
    public void keyPressed(KeyEvent e) {
        System.out.println("pressed key");
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
                attackBtn.doClick();
                break;
            case KeyEvent.VK_H:
                healBtn.doClick();
                break;
        }
    }

    public void keyReleased(KeyEvent e) {

        System.out.println("released key");
    }

    public void keyTyped(KeyEvent e) {
        System.out.println("typed key");
    }

    public Battle(JLabel strengthLabel, JLabel defenseLabel, JLabel speedLabel, JLabel critLabel,
            String selectedCharacter) {
        super("Character Battle Details:");
        setJMenuBar(menuMB);
        setInfoMenu();
        flowLayoutMgr = new FlowLayout();

        // set focus and add key listener
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        for (int i = 0; i < characterImages.length; i++) {// scale code

            scaledPictures[i] = characterImages[i].getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);// scale
                                                                                                              // code
            characterImages[i] = (new ImageIcon(scaledPictures[i]));// scale code
        } // scale code

        this.strengthLabel = strengthLabel;
        this.defenseLabel = defenseLabel;
        this.speedLabel = speedLabel;
        this.critLabel = critLabel;
        this.selectedCharacter = selectedCharacter;

        String defenseLabelStr = this.defenseLabel.getText();
        String d = defenseLabelStr.split(":", 2)[1].trim();
        String strengthLabelStr = this.strengthLabel.getText();
        String s = strengthLabelStr.split(":", 2)[1].trim();
        processor = new BattleProcessor(Integer.parseInt(d), Integer.parseInt(s));

        // Configure window
        setSize(350, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        Container pane = getContentPane();
        pane.setLayout(flowLayoutMgr);

        // Character stats labels
        strengthLabel.setSize(250, 30);
        strengthLabel.setForeground(java.awt.Color.BLUE);
        // strengthLabel.setLocation(40, 20);
        pane.add(strengthLabel);

        defenseLabel.setSize(250, 30);
        defenseLabel.setForeground(java.awt.Color.BLUE);
        // defenseLabel.setLocation(40, 60);
        pane.add(defenseLabel);

        speedLabel.setSize(250, 30);
        speedLabel.setForeground(java.awt.Color.BLUE);
        // speedLabel.setLocation(40, 100);
        pane.add(speedLabel);

        critLabel.setSize(250, 30);
        critLabel.setForeground(java.awt.Color.BLUE);
        // critLabel.setLocation(40, 140);
        pane.add(critLabel);

        // Renders the character image
        System.out.println(this.selectedCharacter);
        switch (this.selectedCharacter.toLowerCase()) {
            case "archer":
                displayPicJL = new JLabel(characterImages[0]);
                break;
            case "knight":
                displayPicJL = new JLabel(characterImages[1]);
                break;
            case "wizard":
                displayPicJL = new JLabel(characterImages[2]);
                break;
        }

        displayPicJL.setSize(150, 150);
        pane.add(displayPicJL);

        // render enemy image
        enemyPicJl = new JLabel(characterImages[3]);

        enemyPicJl.setSize(150, 150);
        pane.add(enemyPicJl);

        hpLabel = new JLabel("");

        // set HP labels using common function that allows us to reset them at a later
        // time
        setHpValues();
        pane.add(hpLabel);

        // Create Attack button
        attackBtn = new JButton("Attack (a)");
        attackBtn.setSize(250, 75);
        attackBtn.setForeground(java.awt.Color.RED);

        pane.add(attackBtn);

        setAttackHandler(this.selectedCharacter);

        // Create healing button
        healBtn = new JButton("Heal (h)");
        healBtn.setSize(250, 75);
        healBtn.setForeground(java.awt.Color.RED);

        pane.add(healBtn);

        setHealHandler(this.selectedCharacter);

        repaint();
    }

    private void setHpValues() {
        hpLabel.setText("Player HP: " + processor.getPlayerHp() + "/ " + processor.getPlayerOriginalHp()
                + "                            " + "Enemy HP: " + processor.getEnemyHp() + "/ "
                + processor.getEnemyOriginalHp());
    }

    private void enemyTurn(BattleProcessor processor) {
        if (processor.getEnemyTurnState().get()) {
            // if enemy turn is in progress, then don't start this turn again
            return;
        }
        processor.setEnemyTurnInProgress();
        attackBtn.setEnabled(false);
        healBtn.setEnabled(false);

        // start a scheduled service to run the enemy's turn
        scheduler.schedule(() -> {
            try {
                EnemyTurn et = new EnemyTurn();

                Consumer<PlayerAction> onEnemyTurnComplete = action -> {
                    try {

                        BattleResultsDialog dialog = new BattleResultsDialog(this, action, processor);
                        dialog.setVisible(true);
                        setHpValues();
                        repaint();
                    } finally {
                        processor.setEnemyTurnCompleted();
                        attackBtn.setEnabled(true);
                        healBtn.setEnabled(true);
                    }
                };

                et.startEnemyTurn(processor, onEnemyTurnComplete);
            } catch (RuntimeException e) {
                processor.setEnemyTurnCompleted();
                throw e;
            }
        }, 3000, TimeUnit.MILLISECONDS);

    }

    private void setInfoMenu() {
        infoM = new JMenu("Info");
        menuMB.add(infoM);

        attackStatsI = new JMenuItem("Attack Stats");
        infoM.add(attackStatsI);

        attackStatsI.addActionListener(new AttackStatsMenuHandler(this));
    };

    // used as a consumer : functional reference
    private void showResults(PlayerAction action) {
        BattleResultsDialog dialog = new BattleResultsDialog(this, action, processor, this::enemyTurn);
        dialog.setVisible(true);

        // recalculate player and enemy hp
        setHpValues();
        repaint();

    }

    public void setAttackHandler(String characterName) {
        this.attackActionHandler = new AttackActionHandler(characterName, processor, this::showResults);
        if (attackBtn != null) {
            attackBtn.addActionListener(attackActionHandler);
        }

        repaint();
    }

    public void setHealHandler(String characterName) {
        this.defendActionHandler = new DefendActionHandler(characterName, processor, this::showResults);
        if (healBtn != null) {
            healBtn.addActionListener(defendActionHandler);
        }

        repaint();
    }
}
