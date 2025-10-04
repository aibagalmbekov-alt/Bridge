public class CustomEngine implements GameEngine {
    @Override
    public void render(String gameType) {
        System.out.println(gameType + " is running on Custom Engine");
    }
}
