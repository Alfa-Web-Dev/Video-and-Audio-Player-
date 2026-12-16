package org.jaudiotagger.audio.mp4;

import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4EsdsBox;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4AudioHeader extends GenericAudioHeader {
    private String brand;
    private Mp4EsdsBox.Kind kind;
    private Mp4EsdsBox.AudioProfile profile;

    public Mp4AudioHeader() {
    }

    public String getBrand() {
        return this.brand;
    }

    public Mp4EsdsBox.Kind getKind() {
        return this.kind;
    }

    public Mp4EsdsBox.AudioProfile getProfile() {
        return this.profile;
    }

    public void setBrand(String r3) {
        this.brand = r3;
    }

    public void setKind(Mp4EsdsBox.Kind r3) {
        this.kind = r3;
    }

    public void setProfile(Mp4EsdsBox.AudioProfile r3) {
        this.profile = r3;
    }
}
