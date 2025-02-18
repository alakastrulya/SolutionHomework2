import java.util.ArrayList;

public class Player {
    private String name;
    private Room wherePlayerLocated;
    private ArrayList<Item> inventory;
    private ArrayList<Item> documentPieces;
    private boolean canEnterSecretRoom;


    public Player(String name, Room wherePlayerLocated) {
        this.name = name;
        this.wherePlayerLocated=wherePlayerLocated;
        this.inventory = new ArrayList<>();
        this.canEnterSecretRoom = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Room getWherePlayerLocated() {
        return wherePlayerLocated;
    }

    public void setWherePlayerLocated(Room wherePlayerLocated) {
        this.wherePlayerLocated = wherePlayerLocated;
    }

    public void addItemToInventory(Item item){
        inventory.add(item);
    }
    public String getInventory(){
        if(inventory.isEmpty()){
            System.out.println("You have nothing in your inventory");
        }else{
            return inventory.toString();
        }
        return "";
    }

    public Item removeFromInventory(String itemName){
        for(Item item: inventory){
            if(item.getName().equalsIgnoreCase(itemName)){
                inventory.remove(item);
                return item;
            }
        }return null;
    }

    public void addDocumentPiece(Item piece) {
        if (!documentPieces.contains(piece)) {
            documentPieces.add(piece);
            System.out.println("You collected a new piece of the document: " + piece.getName());
            checkDocument();
        }
    }

    private void checkDocument() {
        if (documentPieces.size() == 3) {
            canEnterSecretRoom = true;
            System.out.println("You have collected all the pieces of the document. You can enter the secret room.");
        }
    }
    public boolean canEnterSecretRoom() {
        return canEnterSecretRoom;
    }
}
