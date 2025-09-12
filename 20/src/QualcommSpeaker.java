public class QualcommSpeaker extends BaseSpeaker{
    @Override
    public boolean speakerOn() {
        return false;
    }

    @Override
    public boolean mute() {
        return false;
    }

    @Override
    public boolean unMute() {
        if (volume > 80){
            isMuted = true;
            return false;
        }
        else{
            return true;
        }
    }
}
