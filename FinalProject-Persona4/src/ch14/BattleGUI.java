
package ch14;
import javafx.scene.layout.StackPane;

import javafx.scene.layout.Region;
import java.net.URL;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.layout.Pane;

public class BattleGUI extends Application {

    // Battle objects
    private Player player;
    private Shadow shadow;
    private BattleManager battle;

    // GIF display
    private ImageView battleView = new ImageView();

    // Battle information
    private TextArea battleLog = new TextArea();
    private Label statsLabel = new Label();
    
    //Player Stats
    private Label playerHpLabel = new Label();
    private Label playerSpLabel = new Label();
    
    //Shadow statistics
    private Label shadowHpLabel = new Label();

    // Skill buttons
    private Button rakukajaButton = new Button("Rakukaja");
    private Button cleaveButton = new Button("Cleave");
    private Button zioButton = new Button("Zio");
    private Button restartButton = new Button("Restart Battle");

    //Damage display
    private Pane damageOverlay = new Pane();
    private Label enemyDamageLabel = new Label();
    private Label weakLabel = new Label("WEAK!");
    private Label yuDamageLabel = new Label();
    
    private MediaPlayer battleMusic;
    // Prevent actions while animations are playing
    private boolean busy = false;

    
    //Display damage dealt to Shadow
    private void showEnemyDamage(int damage, boolean weak) {

        enemyDamageLabel.setText("-" + damage);

        // Normal attack positions
        enemyDamageLabel.relocate(375, 185);
        weakLabel.relocate(270, 265);

        enemyDamageLabel.setVisible(true);
        weakLabel.setVisible(weak);
    }
    //Unique due to damage indicator for cleave finish
    private void showCleaveFinishDamage(int damage) {

        enemyDamageLabel.setText("-" + damage);

        // Special position for CleaveFinish.gif
        enemyDamageLabel.relocate(280, 200);

        enemyDamageLabel.setVisible(true);
        weakLabel.setVisible(false);
    }
    //Display damage dealt to Yu
    private void showYuDamage(int damage) {
    	yuDamageLabel.setText("-" + damage);
    	yuDamageLabel.setVisible(true);
    }
    
    //Hide all damage indicators
    private void hideDamage() {
    	enemyDamageLabel.setVisible(false);
    	yuDamageLabel.setVisible(false);
    	weakLabel.setVisible(false);
    }
   
    @Override
    public void start(Stage stage) {

        // GIF display settings
        battleView.setFitWidth(780);
        battleView.setFitHeight(400);
        battleView.setPreserveRatio(true);

        // Battle log settings
        battleLog.setEditable(false);
        battleLog.setWrapText(true);
        battleLog.setPrefRowCount(5);

        // Button actions
        rakukajaButton.setOnAction(e -> useSkill("Rakukaja"));
        cleaveButton.setOnAction(e -> useSkill("Cleave"));
        zioButton.setOnAction(e -> useSkill("Zio"));
        restartButton.setOnAction(e -> restartBattle());

        // Arrange skill buttons
        HBox skillButtons = new HBox(
            15,
            rakukajaButton,
            cleaveButton,
            zioButton
        );

        skillButtons.setAlignment(Pos.CENTER);

        // Player status box
        Label playerTitle = new Label("YU / IZANAGI");
        // Player's stats inside box
        VBox playerBox = new VBox(
            5,
            playerTitle,
            playerHpLabel,
            playerSpLabel
        );
        //Makes box black
        playerBox.setStyle(
        		"-fx-background-color: black;"
        		+ "-fx-padding: 12;"
        		+ "-fx-background-radius: 8;"
        );

        playerBox.setPrefWidth(190);

        // Shadow status box
        Label shadowTitle = new Label("SLIPPING HABLERIE");
        //Shadow's stats in box
        VBox shadowBox = new VBox(
            5,
            shadowTitle,
            shadowHpLabel
        );
        //Makes box black
        shadowBox.setStyle(
        		"-fx-background-color: black;"
        		+ "-fx-padding: 12;"
        		+ "-fx-background-radius: 8;"
        );

        shadowBox.setPrefWidth(190);

        // Text colors
        playerTitle.setStyle(
            "-fx-text-fill: gold; -fx-font-weight: bold;"
        );

        shadowTitle.setStyle(
            "-fx-text-fill: gold; -fx-font-weight: bold;"
        );

        playerHpLabel.setStyle("-fx-text-fill: white;");
        playerSpLabel.setStyle("-fx-text-fill: white;");
        shadowHpLabel.setStyle("-fx-text-fill: white;");

        // Stack both status boxes vertically
        VBox statusBoxes = new VBox(
            10,
            playerBox,
            shadowBox
        );

        statusBoxes.setMaxSize(
            190,
            Region.USE_PREF_SIZE
        );

        //Damage overlay
        damageOverlay.setPrefSize(780, 400);
        damageOverlay.setMaxSize(780,400);
        
        // Stops mouse clicks
        damageOverlay.setMouseTransparent(true);
        
        //Damage dealt to Shadow
        enemyDamageLabel.setStyle(
        		"-fx-background-color: #111111;"
        	            + "-fx-text-fill: white;"
        	            + "-fx-font-size: 25px;"
        	            + "-fx-font-weight: bold;"
        	            + "-fx-padding: 5 20 5 20;"
        	            + "-fx-border-color: gold;"
        	            + "-fx-border-width: 2;"
        		);
        // Weakness indicator
        weakLabel.setStyle(
            "-fx-background-color: gold;"
            + "-fx-text-fill: black;"
            + "-fx-font-size: 18px;"
            + "-fx-font-weight: bold;"
            + "-fx-padding: 5 15 5 15;"
        );
        // Damage dealt to Yu
        yuDamageLabel.setStyle(
                "-fx-background-color: #111111;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 25px;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 5 20 5 20;"
                + "-fx-border-color: red;"
                + "-fx-border-width: 2;"
            );
        
        //Damage boxes positions
        enemyDamageLabel.relocate(375, 185);
        weakLabel.relocate(270, 265);
        yuDamageLabel.relocate(300, 295);
        
        //Hidden until damage is dealt
        enemyDamageLabel.setVisible(false);
        weakLabel.setVisible(false);
        yuDamageLabel.setVisible(false);
        
        damageOverlay.getChildren().addAll(
                enemyDamageLabel,
                weakLabel,
                yuDamageLabel
            );
        
        // Create battleArea BEFORE the root layout
        StackPane battleArea = new StackPane(
            battleView,
            damageOverlay,
            statusBoxes
            
        );

        battleArea.setPrefSize(780, 400);
        battleArea.setMaxWidth(780);

        // Position boxes on top-right of the GIF
        StackPane.setAlignment(
            statusBoxes,
            Pos.TOP_RIGHT
        );

        StackPane.setMargin(
            statusBoxes,
            new Insets(15)
        );

        // Main layout
        VBox root = new VBox(
            15,
            battleArea,
            skillButtons,
            battleLog,
            restartButton
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));

        // Initialize battle
        restartBattle();

        // Create the scene AFTER the layout is finished
        Scene scene = new Scene(root, 850, 650);

        stage.setTitle("Persona 4 Battle Simulator");
        stage.setScene(scene);
        stage.show();
    }  
    

    // Start or restart the battle
    private void restartBattle() {

        player = new Player("Yu", 100, 20, 5, 50);

        shadow = new Shadow(
            "Slipping Hablerie",
            150,
            15,
            5,
            "Electric"
        );

        battle = new BattleManager(player, shadow);

        busy = false;

     // Remove any leftover damage numbers
     hideDamage();

     // Starting animation
     showGif("Idle.gif");

        battleLog.setText(
            "Battle Start!\n"
            + "Yu summons Izanagi!\n"
            + "Choose a skill.\n"
        );
        playBattleMusic();
        updateStats();
        updateButtons();
    }
    
    
    
    private void playBattleMusic() {

        // Stop any previously playing music
        stopBattleMusic();

        URL musicURL = getClass().getResource(
        		 "/music/battle.mp3"
        );

        if (musicURL == null) {
            battleLog.appendText("Music file not found!\n");
            return;
        }

        try {
            Media music = new Media(
                musicURL.toExternalForm()
            );

            battleMusic = new MediaPlayer(music);

            // Set the music volume to 5%
            battleMusic.setVolume(0.05);

            // Loop the battle music continuously
            battleMusic.setCycleCount(
                MediaPlayer.INDEFINITE
            );

            battleMusic.setOnError(() -> {
                System.out.println(
                    "Music error: " + battleMusic.getError()
                );
            });

            // Start playing
            battleMusic.play();

        } catch (RuntimeException e) {
            System.out.println(
                "Unable to play music: " + e.getMessage()
            );
        }
    }
 
    private void stopBattleMusic() {

        if (battleMusic != null) {

            battleMusic.stop();
            battleMusic.dispose();

            battleMusic = null;
        }
    }

    // Display a GIF
    private void showGif(String filename) {

        URL url = getClass().getResource(
            "/gifs/" + filename
        );

        if (url == null) {
            battleLog.appendText(
                "\nMissing GIF: " + filename + "\n"
            );
            return;
        }

        Image image = new Image(url.toExternalForm());

        battleView.setImage(image);
    }

    // Player chooses a skill
    private void useSkill(String skill) {

        // Prevent actions during animations
        if (busy) {
            return;
        }

        // Check whether battle is over
        if (player.isDefeated() || shadow.isDefeated()) {
            return;
        }

        // Call existing BattleManager
     // Save HP before the action
        int oldShadowHp = shadow.getHp();
        int oldYuHp = player.getHp();

        // Perform the battle action
        String result = battle.useSkill(skill);

        // Calculate actual damage dealt to Shadow
        int shadowDamage = oldShadowHp - shadow.getHp();

        // Cleave costs Yu 5 HP, which is not enemy damage
        int hpCost = 0;

        if (skill.equals("Cleave")
                && !result.startsWith("Not enough")) {
            hpCost = 5;
        }

        // Calculate damage Yu received from Shadow
        int yuDamage = Math.max(
            0,
            oldYuHp - player.getHp() - hpCost
        );

        // Check electric weakness
        boolean weaknessHit =
            skill.equals("Zio")
            && shadow.isWeakTo("Electric")
            && shadowDamage > 0;
            
        if (shadow.isDefeated() || player.isDefeated()) {
           
        }

        // Display battle result
        battleLog.appendText(
            "\n" + result + "\n"
        );

        // Update HP and SP numbers
        updateStats();

        // Check if skill failed
        if (result.startsWith("Not enough")
                || result.equals("Invalid skill.")) {

            updateButtons();
            return;
        }

        // Check if Shadow was defeated
        if (shadow.isDefeated()) {

            busy = true;
            updateButtons();

            // Keep victory screen until window closed
            restartButton.setDisable(true);

            double finishDuration = 4.5;

            // Play finishing animation
            if (skill.equals("Cleave")) {

                showGif("CleaveFinish.gif");

            } else if (skill.equals("Zio")) {

                showGif("ZioFinish.gif");
            }

            // Wait 1 second, then show damage
            pause(1.0, () -> {

                if (skill.equals("Cleave")) {

                    showCleaveFinishDamage(shadowDamage);

                } else if (skill.equals("Zio")) {

                    showEnemyDamage(shadowDamage, weaknessHit);
                }
            });

            // Wait until the finishing animation ends
            pause(finishDuration, () -> {

                hideDamage();

                showGif("Victory.png");

            });

            return;
        }

        // Disable buttons during animation
        busy = true;
        updateButtons();

        // Default attack duration
        double attackDuration = 4.0;

        // Play selected skill animation
        if (skill.equals("Rakukaja")) {

            showGif("Buff.gif");
            attackDuration = 4.0;

        } else if (skill.equals("Cleave")) {

            showGif("Cleave.gif");
            attackDuration = 4.0;

        } else if (skill.equals("Zio")) {

            showGif("Zio.gif");
            attackDuration = 3.0;
        }
     // Show Shadow damage partway through the attack GIF
        pause(attackDuration * 0.6, () -> {

            if (shadowDamage > 0) {

                showEnemyDamage(shadowDamage, weaknessHit);

            }
        });
        // Wait for the selected attack animation
        pause(attackDuration, () -> {

            hideDamage();

            // Check if One More was activated
            if (battle.isOneMore()) {

                showGif("OneMore.gif");

                pause(1.0, () -> {

                    showGif("Idle.gif");

                    busy = false;
                    updateButtons();
                });

            } else {

                // Shadow attacks Yu
                showGif("YuHit.gif");

                // Display Yu's damage during the animation
                if (yuDamage > 0) {

                    pause(0.5, () -> {
                        showYuDamage(yuDamage);
                    });
                }

                pause(2.0, () -> {

                    hideDamage();

                    if (!player.isDefeated()) {
                        showGif("Idle.gif");
                    }

                    busy = false;
                    updateButtons();
                });
            }
        });
    }

    // Update HP and SP statistics
    private void updateStats() {

        // Player HP
        playerHpLabel.setText(
            "HP: " + player.getHp()
            + " / " + player.getMaxHp()
        );

        // Player SP
        playerSpLabel.setText(
            "SP: " + player.getPlayerSP()
            + " / " + player.getMaxPlayerSP()
        );

        // Shadow HP
        shadowHpLabel.setText(
            "HP: " + shadow.getHp()
            + " / " + shadow.getMaxHp()
        );
    }

    // Enable or disable skill buttons
    private void updateButtons() {

        boolean canPlay = !busy
                && !player.isDefeated()
                && !shadow.isDefeated();

        // Rakukaja costs 8 SP
        rakukajaButton.setDisable(
            !canPlay || player.getPlayerSP() < 8
        );

        // Cleave costs 5 HP
        cleaveButton.setDisable(
            !canPlay || player.getHp() <= 5
        );

        // Zio costs 4 SP
        zioButton.setDisable(
            !canPlay || player.getPlayerSP() < 4
        );

        // Prevent restart during animations
        restartButton.setDisable(busy);
    }

    // Delay between animations
    private void pause(double seconds, Runnable next) {

        PauseTransition delay = new PauseTransition(
            Duration.seconds(seconds)
        );

        delay.setOnFinished(e -> next.run());

        delay.play();
    }
   
    @Override
    public void stop() {
        stopBattleMusic();
    }


    public static void main(String[] args) {
        launch(args);
    }
}