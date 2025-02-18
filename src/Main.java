import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

    //here we demonstrate the work of the abstract method of Patterns, which is used to create families. we show it in the form of FantasyMUDFactory

        IMUDAbstractFactory newFactory = new FantasyMUDFactory();
        Room larder = (Room) newFactory.createRoom("Larder", "The Dark Room on the top floor, the place where you first woke up after amnesia");
        Room bedroom = (Room) newFactory.createRoom("Bedroom", "A room on the floor below the Larder, an extremely mysterious...");
        Room living = (Room) newFactory.createRoom("Living room", "Guest room, with two sofas and bright and beautiful walls");
        Room corridor = (Room) newFactory.createRoom("Сorridor", "A small room in front of the exit door");
        Room secret = (Room) newFactory.createRoom("Secret", "Unknown Room...");
        Room basement = (Room) newFactory.createRoom("Basement", "The lowest and darkest floor, and the creepiest...");

        Item docPiece1 = new Item("Photo_ID", "can bring you closer to the solution. In the photo there is a small child of 5-6 years old.");
        Item docPiece2 = new Item("Document_crust", "It looks as if someone tore up the passport in a hurry");
        Item docPiece3 = new Item("Identity_Data", "Written Name Charlie Hasbik. Year of birth 2019");
        Item familyPhoto = new Item("Family_photo", "A picture from the wedding anniversary. Happy family photo.");
        Item childToy = new Item("Car_toy", "Toy car Need for Speed");
        Item weddingPhoto = new Item("Photo_wedding", "The picture shows a happy married couple with a child. Stop... What am I?");
        Item cassette = new Item("Сassette", "A cassette is played...\n This video... In the video, happy I play with a child. Playing with my little child! Where is he now?");
        Item brokenPhone = new Item("Broken_Phone", "It does not turn on.");


        larder.setDirections("right", bedroom);
        bedroom.setDirections("left", larder);
        bedroom.setDirections("forward",living);
        living.setDirections("back",bedroom);
        living.setDirections("left",corridor);
        corridor.setDirections("right",living);
        corridor.setDirections("back",secret);
        secret.setDirections("forward",corridor);
        corridor.setDirections("left",basement);
        basement.setDirections("right",corridor);


        ArrayList<String> ghostDialog = new ArrayList<>();
        ghostDialog.add("You are not here by chance, and this place holds answers that you yourself have been trying to forget for a long time...\n" +
                "Everything you need is nearby. You have to collect parts of your memory to understand what happened. The things you find here may be clues to your past.\n" +
                "Look carefully, don't miss the details. There may be clues in every corner of this room...\n " +
                "When you collect everything, you will understand what to do next. Only then will you be able to get out...");
        ghostDialog.add("You must remember what happened.");
        ghostDialog.add("I am here to help you find the truth.");
        ghostDialog.add("You really don't remember me...");


        NPC ghost = (NPC) newFactory.createNPC("Ghost", "A harmless resident of the house that rarely making sounds.\n Died of a cerebral hemorrhage, due to mysterious circumstances on the first floor", ghostDialog);
//        ghost.setDialogueOptions(ghostDialog); на случай, если мы создадим нпс только с именем и описанием
        bedroom.addNPC(ghost);

        Item photo = new Item("old_photo", "A strange photo of a person who looks like you with little baby, but something seems off.");
        larder.addItem(photo);
        bedroom.addItem(docPiece2);
        living.addItem(docPiece1);
        basement.addItem(docPiece3);
        larder.addItem(childToy);
        living.addItem(weddingPhoto);
        basement.addItem(familyPhoto);
        secret.addItem(cassette);
        secret.addItem(brokenPhone);

        Player player = new Player("Aisha",larder);

        MUDController newGame = new MUDController(player);
        startIntro.firstlyIntro();

        newGame.runGameLoop();






        //here we demonstrate the work of the abstract method of Patterns, which is used to create families. we show it in the form of SciFiMUDFactory

//        IMUDAbstractFactory newFactory = new SciFiMUDFactory();
//
//
//        Room controlRoom = (Room) newFactory.createRoom("Control Room", "A high-tech control room with blinking lights and holographic screens.");
//        Room lab = (Room) newFactory.createRoom("Laboratory", "A lab with futuristic equipment, filled with strange substances.");
//        Room corridor = (Room) newFactory.createRoom("Corridor", "A long metallic corridor with neon lights.");
//        Room secretRoom = (Room) newFactory.createRoom("Secret Chamber", "A hidden chamber with alien technology and strange artifacts.");
//
//
//        controlRoom.setDirections("forward", lab);
//        lab.setDirections("back", controlRoom);
//        lab.setDirections("left", corridor);
//        corridor.setDirections("right", lab);
//        corridor.setDirections("forward", secretRoom);
//
//
//        Item alienArtifact = new Item("Alien Artifact", "A mysterious object emitting a faint glow.");
//        Item dataChip = new Item("Data Chip", "Contains encrypted data, possibly vital for your escape.");
//        Item laserGun = new Item("Laser Gun", "A powerful weapon with energy cells.");
//
//
//        controlRoom.addItem(alienArtifact);
//        lab.addItem(dataChip);
//        corridor.addItem(laserGun);
//
//
//        ArrayList<String> npcDialog = new ArrayList<>();
//        npcDialog.add("Greetings, traveler. I know you seek the truth behind the alien artifacts.");
//        npcDialog.add("The secrets of the universe are within your grasp. But beware, for the path is dangerous.");
//
//
//        NPC alien = new NPC("Alien", "A mysterious being from another galaxy, with advanced knowledge of the universe.", npcDialog);
//        lab.addNPC(alien);
//
//        Player player = new Player("Commander Zeta", controlRoom);
//
//        MUDController newGame = new MUDController(player);
//
//        secondStartIntro.secondlyIntro();
//
//        newGame.runGameLoop();





        //here we show the work of the factory method pattern, it is used to create one product, the type of which is chosen by the person himself

//        MUDGameEntityFactory gameFactory = new ConcreteMUDGameEntityFactory();
//
//        IGameEntity larder = gameFactory.createEntity("room","Larder", "The Dark Room on the top floor, the place where you first woke up after amnesia");
//        IGameEntity bedroom = gameFactory.createEntity("room","Bedroom", "A room on the floor below the Larder, an extremely mysterious...");
//        IGameEntity livingRoom = gameFactory.createEntity("room","Living Room", "Guest room, with two sofas and bright and beautiful walls");
//        IGameEntity corridor = gameFactory.createEntity("room","Сorridor", "A small room in front of the exit door");
//        IGameEntity secretRoom = gameFactory.createEntity("room","Secret Room", "Unknown Room...");
//        IGameEntity basement = gameFactory.createEntity("room","Basement", "The lowest and darkest floor, and the creepiest...");
//
//        IGameEntity docPiece1 = gameFactory.createEntity("item","Photo_ID", "can bring you closer to the solution. In the photo there is a small child of 5-6 years old.");
//        IGameEntity docPiece2 = gameFactory.createEntity("item","Document_crust", "It looks as if someone tore up the passport in a hurry");
//        IGameEntity docPiece3 = gameFactory.createEntity("item","Identity_Data", "Written Name Charlie Hasbik. Year of birth 2019");
//        IGameEntity familyPhoto = gameFactory.createEntity("item","Family_photo", "A picture from the wedding anniversary. Happy family photo.");
//        IGameEntity carToy = gameFactory.createEntity("item","Car_toy", "Toy car Need for Speed");
//        IGameEntity weddingPhoto = gameFactory.createEntity("item","Photo_wedding", "The picture shows a happy married couple with a child. Stop... What am I?");
//        IGameEntity cassette = gameFactory.createEntity("item","Cassette", "A cassette is played... This video... In the video, happy I play with a child. Playing with my little child! Where is he now?");
//        IGameEntity brokenPhone = gameFactory.createEntity("item","Broken_Phone", "It does not turn on.");
//
//
//        ArrayList<String> ghostDialog = new ArrayList<>();
//        ghostDialog.add("You are not here by chance, and this place holds answers that you yourself have been trying to forget for a long time...");
//        ghostDialog.add("Everything you need is nearby. You have to collect parts of your memory to understand what happened.");
//        ghostDialog.add("Look carefully, don't miss the details. There may be clues in every corner of this room...");
//        ghostDialog.add("When you collect everything, you will understand what to do next. Only then will you be able to get out...");
//
//        IGameEntity ghost = gameFactory.createEntity("npc","Ghost", "A harmless resident of the house that rarely makes sounds. Died mysteriously on the first floor.");
//
//
//        Player player = new Player("Aisha", (Room) larder);
//        MUDController newGame = new MUDController(player);
//
//        startIntro.firstlyIntro();
//
//        newGame.runGameLoop();
    }
}