public class RPGGame extends Game {
    public RPGGame(GameEngine engine) {
        super(engine);
    }

    @Override
    public void play() {
        engine.render("RPG Game");
    }
    public static class FPSGame extends Game {
        public FPSGame(GameEngine engine) {
            super(engine);
        }

        @Override
        public void play() {
            engine.render("FPS Game");
        }
    }
    public static class RacingGame extends Game {
        public RacingGame(GameEngine engine) {
            super(engine);
        }

        @Override
        public void play() {
            engine.render("Racing Game");
        }
    }


}
