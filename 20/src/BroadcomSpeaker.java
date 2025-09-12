public class BroadcomSpeaker extends BaseSpeaker{

    @Override
    public boolean mute() {
        return false;
    }

    @Override
    public boolean unMute() {
        if(volume > 100){
            isMuted = false;
            return false;
        }
        else{
            return true;
        }
    }

    @Override
    public boolean speakerOn() {
        return false;
    }
}
