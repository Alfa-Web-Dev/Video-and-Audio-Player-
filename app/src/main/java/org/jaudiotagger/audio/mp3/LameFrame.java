package org.jaudiotagger.audio.mp3;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class LameFrame {
    public static final int ENCODER_SIZE = 9;
    public static final int LAME_HEADER_BUFFER_SIZE = 36;
    public static final String LAME_ID = "LAME";
    public static final int LAME_ID_SIZE = 4;
    private String encoder;

    private LameFrame(ByteBuffer r4) {
        this.encoder = Utils.getString(r4, 0, 9, StandardCharsets.ISO_8859_1);
    }

    public static LameFrame parseLameFrame(ByteBuffer r3) {
        ByteBuffer r4 = r3.slice();
        String r5 = Utils.getString(r4, 0, 4, StandardCharsets.ISO_8859_1);
        r4.rewind();
        if (r5.equals(LAME_ID) == true) goto L5;
        return null;
    L5:
        return new LameFrame(r4);
    }

    public String getEncoder() {
        return this.encoder;
    }
}
