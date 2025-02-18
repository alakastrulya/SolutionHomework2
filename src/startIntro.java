public class startIntro {
    public static void firstlyIntro() {
        System.out.println("=====================================");
        System.out.println("   THE MYSTERY OF THE OLD HOUSE");
        System.out.println("=====================================");
        System.out.println();
        System.out.println("You wake up in a dark closet. Your head splits.");
        System.out.println("You can't remember how you appeared here.");
        System.out.println("The only way out is an old door locked from the inside.");
        System.out.println();
        System.out.println("Old boxes are scattered on the shelves...");
        System.out.println("and strange notes. Someone was here before you.");
        System.out.println();
        System.out.println("You hear something moving in the house. It seems that you are not alone...");
        System.out.println();
        System.out.println("Where am I? What happened to me?");
        System.out.println();
        System.out.println(">>> Press ENTER to start the game...");

        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
