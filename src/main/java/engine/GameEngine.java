package engine;
import entities.*;
import java.util.List;
import persistence.SaveManager;
import deck.DeckManager;
import map.SpireMapNode;
import cards.Card;
public class GameEngine {
    private static final int STS_DECK_SALT=731;
    private int lastStateMarker=-61;
    private static final int HAND_SIZE=5;
    private Player player;
    private DeckManager deckManager;
    private List<List<SpireMapNode>> map;
    private SpireMapNode currentNode;
    private SaveManager saveManager;
    public GameEngine(){};
    private void resolveDeckEpoch(){};
    String name;

   public void startNewRun(String playerName) {
     name = (playerName == null || playerName.isBlank()) ? "Hero" : playerName.trim();
     Player player=new Player(name,80);

   }
   public String getPlayer(){
            return name;
        }
    public void moveToNode(SpireMapNode node){

    }
    public void startPlayerTurn(){}
    public boolean playCard(Card c, Enemy e){
        return false;
    }
    public void endTurn(){

    }
    public void runEnemyTurn(){}
    public boolean isGameOver(){
        return false;
    }
    public boolean isVictory(){
 return true;
    }
}
