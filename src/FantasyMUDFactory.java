import java.util.ArrayList;

public class FantasyMUDFactory implements IMUDAbstractFactory {

    @Override
    public IGameEntity createRoom(String name, String description) {
        return new Room("The room in fantasy style: "+name , description);
    }

    @Override
    public IGameEntity createNPC(String name, String description, ArrayList<String> ghostDialog) {
        return new NPC(name, " Fantasy NPC: " + description, ghostDialog);
    }
}
