public class UnityEngine implements GameEngine {
    @Override
    public void render(String gameType) {
        System.out.println(gameType + " is running on Unity Engine");
    }
}
