public class MainBridgeGameDemo {
    public static void main(String[] args) {
        GameEngine unity = new UnityEngine();
        GameEngine unreal = new UnrealEngine();
        GameEngine custom = new CustomEngine();

        Game rpgUnity = new RPGGame(unity);
        Game rpgUnreal = new RPGGame(unreal);

        Game fpsCustom = new RPGGame.FPSGame(custom);
        Game racingUnity = new RPGGame.RacingGame(unity);

        rpgUnity.play();
        rpgUnreal.play();
        fpsCustom.play();
        racingUnity.play();
    }
}
