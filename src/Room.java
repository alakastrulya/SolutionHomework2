import java.util.ArrayList;
import java.util.HashMap;

public class Room implements IGameEntity {
    private String name;
    private String description;
    private HashMap<String,Room> directions;
    private ArrayList<Item> items;
    private ArrayList<NPC> npcs;

    public Room(String name, String description) {
        this.name = name;
        this.description=description;
        this.directions= new HashMap<>();
        this.items= new ArrayList<>();
        this.npcs= new ArrayList<>();
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void addNPC(NPC npc) {
        npcs.add(npc);
    }

    public ArrayList<NPC> getNPCs() {
        return npcs;
    }



    public void setDirections(String direction, Room room) {
        directions.put(direction,room);
    }

    public Room getAvailableRoom(String direction){
        return directions.get(direction);
    }

    public Item getItem(String itemName){
        for(Item item:items){
            if(item.getName().equalsIgnoreCase(itemName)){
                return item;
            }
        }return null;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public void removeItem(Item item){
        items.remove(item);
    }

    @Override
    public void describe() {
        System.out.println("The Room: "+name+", "+description);

        if (items.isEmpty()) {
            System.out.println("No items in this room.");
        } else {
            System.out.println("items in the room:");
            for (Item item : items) {
                System.out.println("- " + item.getName() + ": " + item.getBenefit());
            }
        }

        if (npcs.isEmpty()) {
            System.out.println("No NPCs in this room.");
        } else {
            System.out.println("NPCs in the room:");
            for (NPC npc : npcs) {
                System.out.println("- " + npc.getName() + ": " + npc.getDescription());
            }
        }
    }
}
