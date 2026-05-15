package breakblocks.view;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import static breakblocks.view.View.getLogic;

public class MusicPlayer {

    //prendiamo la musica importata
    String gameMusicLocation = getClass().getResource("/breakblocks/view/audio/Arkanoid.mp3").toString();
    MediaPlayer gameMusic = new MediaPlayer (new Media(gameMusicLocation));

    String errorSFXLocation = getClass().getResource("/breakblocks/view/audio/error.mp3").toString();
    AudioClip errorSFX = new AudioClip(errorSFXLocation);

    String winSFXLocation = getClass().getResource("/breakblocks/view/audio/victory.mp3").toString();
    AudioClip winSFX = new AudioClip(winSFXLocation);

    String lostSFXLocation = getClass().getResource("/breakblocks/view/audio/GameOver.mp3").toString();
    AudioClip lostSFX = new AudioClip(lostSFXLocation);

    String increaseLifeSFXLocation = getClass().getResource("/breakblocks/view/audio/extra Life.mp3").toString();
    AudioClip increaseLifeSFX = new AudioClip(increaseLifeSFXLocation);

    String finalChampionsSFXLocation = getClass().getResource("/breakblocks/view/audio/WeAreTheChampions.mp3").toString();
    AudioClip finalChampionsSFX = new AudioClip(finalChampionsSFXLocation);

    protected void setMusicVolume (double value) {
        this.gameMusic.setVolume(value);
    }

    protected void setSFXVolume (double value) {
        this.errorSFX.setVolume(value);
        this.winSFX.setVolume(value);
        this.lostSFX.setVolume(value);
        this.increaseLifeSFX.setVolume(value);
        this.finalChampionsSFX.setVolume(value);
    }

    protected void playMusic() {
        if(!getLogic().getSetting("Audio", "muteMusic", boolean.class)){
            this.gameMusic.setCycleCount(Integer.MAX_VALUE);
            this.gameMusic.play();
        }
    }
    protected void stopMusic() {
        this.gameMusic.stop();
    }

    protected void stopFinalChampionsSFX() {
        this.finalChampionsSFX.stop();
    }


    protected void playErrorSFX() {
        if(!getLogic().getSetting("Audio", "muteSFX", boolean.class)){
            this.errorSFX.play();
        }
    }

    protected void playWinSFX() {
        if(!getLogic().getSetting("Audio", "muteSFX", boolean.class)){
            this.winSFX.play();
        }
    }

    protected void playLostSFX() {
        if(!getLogic().getSetting("Audio", "muteSFX", boolean.class)){
            this.lostSFX.play();
        }
    }

    protected void playIncreaseLifeSFX() {
        if(!getLogic().getSetting("Audio", "muteSFX", boolean.class)){
            this.increaseLifeSFX.play();
        }
    }

    protected void playFinalChampionsSFX() {
        if(!getLogic().getSetting("Audio", "muteSFX", boolean.class)){
            this.finalChampionsSFX.play();
        }
    }

}//end class
