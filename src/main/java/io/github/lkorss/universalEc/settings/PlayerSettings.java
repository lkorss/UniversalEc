package io.github.lkorss.universalEc.settings;

public class PlayerSettings {

    private boolean chatSilent;
    private boolean soundEnabled;
    private String soundName;
    private float volume;
    private float pitch;
    private boolean errorSoundEnabled;
    private String errorSoundName;

    public PlayerSettings(boolean chatSilent, boolean soundEnabled, String soundName, float volume, float pitch,
                          boolean errorSoundEnabled, String errorSoundName) {
        this.chatSilent = chatSilent;
        this.soundEnabled = soundEnabled;
        this.soundName = soundName;
        this.volume = volume;
        this.pitch = pitch;
        this.errorSoundEnabled = errorSoundEnabled;
        this.errorSoundName = errorSoundName;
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

    public boolean isErrorSoundEnabled() {
        return errorSoundEnabled;
    }

    public void setErrorSoundEnabled(boolean errorSoundEnabled) {
        this.errorSoundEnabled = errorSoundEnabled;
    }

    public String getErrorSoundName() {
        return errorSoundName;
    }

    public void setErrorSoundName(String errorSoundName) {
        this.errorSoundName = errorSoundName;
    }
}
