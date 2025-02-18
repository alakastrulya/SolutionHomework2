public class SciFiRoom extends Room {
    public SciFiRoom(String name, String description) {
        super(name, description);
    }
    @Override
    public void describe() {
        System.out.println("This is a futuristic room: " + getName() + ". " + getDescription());
    }
}
