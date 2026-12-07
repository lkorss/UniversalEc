package io.github.lkorss.universalEc.settings;

public class PlayerSettings {

    private boolean chatSilent;
    private boolean soundEnabled;
    private String soundName;
    private float volume;
    private float pitch;

    public PlayerSettings(boolean chatSilent, boolean soundEnabled, String soundName, float volume, float pitch) {
        this.chatSilent = chatSilent;
        this.soundEnabled = soundEnabled;
        this.soundName = soundName;
        this.volume = volume;
        this.pitch = pitch;
    }

    public boolean isChatSilent() {
        return chatSilent;
    }

    public void setChatSilent(boolean chatSilent) {
        this.chatSilent = chatSilent;
    }

    public boolean isSoundEnabled() {
        return soundEnabled;
    }

    public void setSoundEnabled(boolean soundEnabled) {
        this.soundEnabled = soundEnabled;
    }

    public String getSoundName() {
        return soundName;
    }

    public void setSoundName(String soundName) {
        this.soundName = soundName;
    }

    public float getVolume() {
        return volume;
    }

    public void setVolume(float volume) {
        this.volume = volume;
    }

    public float getPitch() {
        return pitch;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }
}
