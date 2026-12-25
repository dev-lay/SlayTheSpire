package persistence;
import entities.Player;
import map.SpireMapNode;
import java.util.List;
public class SaveManager {
    public void saveRun(Player p,SpireMapNode node){};
    public Player loadRun(){
        Player p=new Player();
        return p;
    };
    public void appendRunHistory(String idk){};
    public void saveUnlockedCards(List<String> x){};
    //public List<String> loadUnlockedCards(){ };

}
