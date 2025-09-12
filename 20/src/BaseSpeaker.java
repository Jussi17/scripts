public abstract class BaseSpeaker implements ITelephoneSpeaker {
    protected int volume;
    protected boolean isMuted;


    public abstract boolean speakerOn();


    public boolean speakerOff() {
        isMuted = false;
        return true;
    }

    @Override
    public void setVolume(int volume) {
        this.volume = volume;
    }

    @Override
    public int getVolume() {
        return volume;
    }
}
