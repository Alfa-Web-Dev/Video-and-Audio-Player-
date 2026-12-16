package org.jaudiotagger.audio.flac;

import org.jaudiotagger.audio.generic.GenericAudioHeader;

/* JADX INFO: loaded from: classes7.dex */
public class FlacAudioHeader extends GenericAudioHeader {
    private String md5;

    public FlacAudioHeader() {
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String r3) {
        this.md5 = r3;
    }
}
