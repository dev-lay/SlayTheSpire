package interfaces;

import entities.Enemy;
import entities.Player;

public interface CardCommand {
    void execute(Player player, Enemy target);
}
