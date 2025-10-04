public abstract class Game {
    protected final GameEngine engine;

    protected Game(GameEngine engine) {
        this.engine = engine;
    }

    public abstract void play();
}
