public class Item implements IGameEntity{
    private String name;
    private String benefit;

    Item(){}

    Item(String name, String benefit){
        this.name=name;
        this.benefit=benefit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBenefit() {
        return benefit;
    }

    public void setBenefit(String benefit) {
        this.benefit = benefit;
    }

    @Override
    public String toString() {
        return "Item{name='" + name + "', benefit='" + benefit + "'}";
    }

    @Override
    public void describe() {
        System.out.println("Item{name='" + name + "', benefit='" + benefit + "'}");
    }
}
