package org.jaudiotagger.tag.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.AbstractMp4Box;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4MeanBox extends AbstractMp4Box {
    public static final int FLAGS_LENGTH = 3;
    public static final String IDENTIFIER = "mean";
    public static final int PRE_DATA_LENGTH = 4;
    public static final int VERSION_LENGTH = 1;
    private String issuer;

    public Mp4MeanBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.header = r3;
        if (r3.getId().equals(IDENTIFIER) == false) goto L7;
        ByteBuffer r5 = r4.slice();
        this.dataBuffer = r5;
        this.issuer = Utils.getString(r5, 4, r3.getDataLength() - 4, r3.getEncoding());
        return;
    L7:
        throw new RuntimeException("Unable to process data box because identifier is:" + r3.getId());
    }

    public String getIssuer() {
        return this.issuer;
    }
}
