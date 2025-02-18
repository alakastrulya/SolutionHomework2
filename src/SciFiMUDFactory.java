
import java.util.ArrayList;

public class SciFiMUDFactory implements IMUDAbstractFactory {

    @Override
    public IGameEntity createRoom(String name, String description) {
        return new Room(name + " in Sci-Fi style, ", "Futuristic room: " + description);
    }

    @Override
    public IGameEntity createNPC(String name, String description, ArrayList<String> ghostDialog) {
        return new NPC(name, " Sci-fi NPC: " + description, ghostDialog);
    }
}
