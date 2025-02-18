import java.util.ArrayList;

public class ConcreteMUDGameEntityFactory extends MUDGameEntityFactory {
    @Override
    public IGameEntity createEntity(String type, String name, String description) {
        if (type.equalsIgnoreCase("room")) {
                return new Room(name, description);}
        else if(type.equalsIgnoreCase("npc")){
                return new NPC(name, description);
            }else if(type.equalsIgnoreCase("item")){
            return new Item( name, description);
        }else{
                throw new IllegalArgumentException("Unknown entity type: " + type);}
        }
    }
