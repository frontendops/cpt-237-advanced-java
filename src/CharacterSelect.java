import javax.swing.JFrame;
import javax.swing.event.ListSelectionListener;

import battle.BattleBtnHandler;
import battle.CharacterStats;
import boost.BalanceBtnHandler;
import boost.PowerBtnHandler;
import boost.SpeedBtnHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.event.ListSelectionEvent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;

import java.awt.Color;
import java.awt.Container;
import java.awt.Image;//scale code
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import javax.swing.ListSelectionModel;

import battle.CharacterStats;
import boost.PowerBtnHandler;
import boost.BalanceBtnHandler;
import boost.SpeedBtnHandler;

public class CharacterSelect extends JFrame implements ListSelectionListener {

    // ArrayList example
    private ArrayList<String> characterNames = new ArrayList<String>();
    // Hashmap example
    private Map<String, CharacterStats> charStats = new HashMap<>();
    private JList charactersJList;

    private JLabel speedLabel, strengthLabel, defenseLabel, critLabel;
    private JButton powerBtn, speedBtn, balanceBtn;
    // Project 3 code:
    private JButton startBattleBtn;
    private PowerBtnHandler powerBtnHandler;
    private BalanceBtnHandler balanceBtnHandler;
    private SpeedBtnHandler speedBtnHandler;
    private BattleBtnHandler battleBtnHandler;

    private ImageIcon[] characterImages = {
            new ImageIcon("static/bullseye.png"),
            new ImageIcon("static/shield.png"),
            new ImageIcon("static/wizard.png"),
            new ImageIcon("static/power.png"), // boost image
            new ImageIcon("static/bolt.png"), // boost image
            new ImageIcon("static/dice.png") // boost image
    };
    private Image[] scaledPictures = new Image[characterImages.length];// scale code

    private JScrollPane selectionJS;
    private JLabel displayPicJL;

    public CharacterSelect() {
        super("Character Select:");

        // create list of characters to select
        characterNames.add("Archer"); // index 0
        characterNames.add("Knight"); // index 1
        characterNames.add("Wizard"); // index 2

        charactersJList = new JList<Object>(characterNames.toArray());

        // define character stats in HashMap
        // archer
        charStats.put(characterNames.get(0), new CharacterStats(70, 40, 20, 80));

        // knight
        charStats.put(characterNames.get(1), new CharacterStats(50, 80, 70, 20));

        // wizard
        charStats.put(characterNames.get(2), new CharacterStats(60, 20, 40, 60));

        for (int i = 0; i < characterImages.length; i++) {// scale code
            int scaleThreshold = 2; // for boost images, scale them to 75x75

            int w = i > scaleThreshold ? 75 : 200;
            int h = i > scaleThreshold ? 75 : 200;
            scaledPictures[i] = characterImages[i].getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);// scale code
            characterImages[i] = (new ImageIcon(scaledPictures[i]));// scale code
        } // scale code

        // window configuration
        setSize(400, 700); // dimensions of window
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);// needed to end window operation when closed
        Container pane = getContentPane();
        pane.setLayout(null);// needed for items to be added properly below

        // Character select picList
        charactersJList.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        charactersJList.setSelectedIndex(0);
        charactersJList.addListSelectionListener(this);

        // List of selectable characters
        selectionJS = new JScrollPane(charactersJList);
        selectionJS.setSize(360, 60);
        // set selected index to 0 (first item)
        selectionJS.setLocation(10, 20);
        pane.add(selectionJS);

        // Renders the character image
        displayPicJL = new JLabel(characterImages[0]);
        displayPicJL.setSize(200, 200);
        displayPicJL.setLocation(80, 100);
        pane.add(displayPicJL);

        // display the 4 character stats
        speedLabel = new JLabel("Speed: " + charStats.get(charactersJList.getSelectedValue()).getSpeed());
        speedLabel.setSize(250, 30);
        speedLabel.setLocation(20, 350);
        pane.add(speedLabel);

        strengthLabel = new JLabel("Strength: " + charStats.get(charactersJList.getSelectedValue()).getStrength());
        strengthLabel.setSize(250, 30);
        strengthLabel.setLocation(20, 380);
        pane.add(strengthLabel);

        defenseLabel = new JLabel("Defense: " + charStats.get(charactersJList.getSelectedValue()).getDefense());
        defenseLabel.setSize(250, 30);
        defenseLabel.setLocation(220, 350);
        pane.add(defenseLabel);

        critLabel = new JLabel("Critical: " + charStats.get(charactersJList.getSelectedValue()).getCritical());
        critLabel.setSize(250, 30);
        critLabel.setLocation(220, 380);
        pane.add(critLabel);

        // btn configuration
        powerBtn = new JButton();
        speedBtn = new JButton();
        balanceBtn = new JButton();

        // project 3 code:
        startBattleBtn = new JButton();

        powerBtn.setIcon(characterImages[3]);
        powerBtn.setSize(75, 75);
        powerBtn.setLocation(20, 430);
        pane.add(powerBtn);

        speedBtn.setIcon(characterImages[4]);
        speedBtn.setSize(75, 75);
        speedBtn.setLocation(160, 430);
        pane.add(speedBtn);

        balanceBtn.setIcon(characterImages[5]);
        balanceBtn.setSize(75, 75);
        balanceBtn.setLocation(290, 430);
        pane.add(balanceBtn);

        // project 3 code:
        startBattleBtn.setText("Start Battle");
        startBattleBtn.setSize(150, 75);
        startBattleBtn.setLocation(120, 530);
        pane.add(startBattleBtn);

        // add handler to start battle
        // String selectedCharacter = (String) charactersJList.getSelectedValue();
        // if (selectedCharacter != null) {
        // startBattleBtn.addActionListener(new java.awt.event.ActionListener() {
        // public void actionPerformed(java.awt.event.ActionEvent e) {
        // System.out.println("Opening Battle window for: " + selectedCharacter);
        // // Create and open the Battle window - need to pass labels with text from
        // // current boost state
        // Battle battleWindow = new Battle(speedLabel, critLabel, strengthLabel,
        // defenseLabel,
        // selectedCharacter);
        // // The actual attack handler will be set when Battle.setAttackHandler() is
        // // called
        // }
        // });
        // }

        repaint();// draw initial image
    }

    // private ActionListener startBattleActionListener() {

    // }

    private void updateBoostHandlers() {
        // Get the selected character
        String selectedCharacter = (String) charactersJList.getSelectedValue();
        CharacterStats currentStats = charStats.get(selectedCharacter);

        // Remove any existing ActionListener to prevent stacking multiple handlers
        if (powerBtnHandler != null) {
            powerBtn.removeActionListener(powerBtnHandler);
        }
        powerBtnHandler = new PowerBtnHandler(speedLabel, critLabel, strengthLabel, defenseLabel, currentStats);

        powerBtn.addActionListener(powerBtnHandler);

        // Balance btn
        if (balanceBtnHandler != null) {
            balanceBtn.removeActionListener(balanceBtnHandler);
        }

        balanceBtnHandler = new BalanceBtnHandler(speedLabel, critLabel, strengthLabel, defenseLabel, currentStats);

        balanceBtn.addActionListener(balanceBtnHandler);

        // speed btn

        if (speedBtnHandler != null) {
            speedBtn.removeActionListener(speedBtnHandler);
        }

        speedBtnHandler = new SpeedBtnHandler(speedLabel, critLabel, strengthLabel, defenseLabel, currentStats);

        speedBtn.addActionListener(speedBtnHandler);

    }

    private void updateBattleHandler() {
        String selectedCharacter = (String) charactersJList.getSelectedValue();

        // battle btn - pass labels directly instead of CharacterStats
        if (battleBtnHandler != null) {
            startBattleBtn.removeActionListener(battleBtnHandler);
        }

        // start battle button handler
        battleBtnHandler = new BattleBtnHandler(speedLabel, defenseLabel, strengthLabel, critLabel, selectedCharacter);
        startBattleBtn.addActionListener(battleBtnHandler);

    }

    private void resetTextColor() {
        this.speedLabel.setForeground(Color.black);
        this.strengthLabel.setForeground(Color.black);
        this.defenseLabel.setForeground(Color.black);
        this.critLabel.setForeground(Color.black);
    }

    public void valueChanged(ListSelectionEvent e) {
        displayPicJL.setIcon(characterImages[charactersJList.getSelectedIndex()]);

        resetTextColor();

        // reset the stats
        speedLabel.setText("Speed: " + charStats.get(charactersJList.getSelectedValue()).getSpeed());
        strengthLabel.setText("Strength: " + charStats.get(charactersJList.getSelectedValue()).getStrength());
        defenseLabel.setText("Defense: " + charStats.get(charactersJList.getSelectedValue()).getDefense());
        critLabel.setText("Critical: " + charStats.get(charactersJList.getSelectedValue()).getCritical());

        updateBoostHandlers();
        updateBattleHandler();

        repaint();
    }// valueChanged() method

}