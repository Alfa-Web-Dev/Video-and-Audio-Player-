package org.jaudiotagger.audio.mp4.atom;

/* JADX INFO: loaded from: classes7.dex */
public class NullPadding extends Mp4BoxHeader {
    public NullPadding(long r3, long r4) {
        setFilePos(r3);
        this.length = (int) (r4 - r3);
    }
}
