package com.rocks.music.ytube;

/* JADX INFO: loaded from: classes6.dex */
public class JavaScript {
    public JavaScript() {
    }

    public static String getCurrentTimeJavaScript() {
        return "javascript:window.Interface.getCurrentTime(player.getCurrentTime());";
    }

    public static String getDurationJavaScript() {
        return "javascript:window.Interface.getDuration(player.getDuration());";
    }

    public static String getVidUpdateNotiContent() {
        return "javascript:window.Interface.showVID(player.getVideoData()['video_id']);";
    }

    public static String loadPlaylistScript(String r3) {
        return "javascript:player.loadPlaylist({list:\"" + r3 + "\"});";
    }

    public static String loadVideoScript(String r3) {
        return "javascript:player.loadVideoById(\"" + r3 + "\");";
    }

    public static String nextVideo() {
        return "javascript:player.nextVideo()";
    }

    public static String onPlayerStateChangeListener() {
        return "javascript:player.addEventListener(\"onStateChange\", \"onPlayerStateChange\");function onPlayerStateChange(event) {\n      window.Interface.showPlayerState(player.getPlayerState());\n  }";
    }

    public static String pauseVideoScript() {
        return "javascript:player.pauseVideo();";
    }

    public static String playVideoScript() {
        return "javascript:player.playVideo();";
    }

    public static String prevVideo() {
        return "javascript:player.previousVideo()";
    }

    public static String resetPlaybackQuality(String r3) {
        return "javascript:player.setPlaybackQuality(\"" + r3 + "\");";
    }

    public static String seekToValue(long r3) {
        return "javascript:player.seekTo(\"" + r3 + "\")";
    }
}
