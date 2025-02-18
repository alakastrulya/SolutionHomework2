import java.util.ArrayList;

public class NPC implements IGameEntity {
    private String name;
    private String description;

    private ArrayList<String> dialogueOption;
    private int currentDialogueIndex;


    public NPC(String name, String description) {
        this.name = name;
        this.description=description;
        this.dialogueOption = new ArrayList<>();
        this.currentDialogueIndex = 0;
    }


    public NPC(String name, String description, ArrayList<String> dialogueOptions) {
        this.name = name;
        this.description=description;
        this.dialogueOption = dialogueOptions;
        this.currentDialogueIndex = 0;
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

    public void setDialogueOptions(ArrayList<String> dialogueOption) {
        this.dialogueOption = dialogueOption;
    }

    public void describe(){
        System.out.println("The NPC: "+name+" ,who is this?: "+description);
    }

    public void talk() {
        if (currentDialogueIndex < dialogueOption.size()) {
            System.out.println(name + " says:\n " + dialogueOption.get(currentDialogueIndex));
            currentDialogueIndex++;
        } else {
            System.out.println(name + " has no more to say.");
        }
    }
}
