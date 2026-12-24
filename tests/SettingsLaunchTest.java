package dev.bobotea.os6settings;
public final class SettingsLaunchTest {
    public static void main(String[] args) {
        int[] count={0};
        if(!SettingsLaunch.tryOpen(() -> count[0]++) || count[0]!=1) throw new AssertionError("launch");
        if(SettingsLaunch.tryOpen(() -> {throw new SecurityException();})) throw new AssertionError("denial");
        if(SettingsLaunch.tryOpen(() -> {throw new IllegalStateException();})) throw new AssertionError("unavailable");
        System.out.println("PASS 3/3: launch once, denial, unavailable");
    }
}