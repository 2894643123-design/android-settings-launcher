package dev.bobotea.os6settings;
final class SettingsLaunch {
    static boolean tryOpen(Runnable launch) {
        try { launch.run(); return true; }
        catch (RuntimeException failure) { return false; }
    }
}