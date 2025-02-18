import java.util.ArrayList;

public interface IMUDAbstractFactory {
    IGameEntity createRoom(String name, String description);
    IGameEntity createNPC(String name, String description, ArrayList<String> ghostDialog);
}
