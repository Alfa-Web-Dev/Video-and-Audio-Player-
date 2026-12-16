package org.jaudiotagger.audio.ogg.util;

import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class VorbisSetupHeader implements VorbisHeader {
    public static Logger logger;
    private boolean isValid;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");
    }

    public VorbisSetupHeader(byte[] r3) {
        this.isValid = false;
        decodeHeader(r3);
    }

    public void decodeHeader(byte[] r6) {
        byte r3 = r6[0];
        logger.fine("packetType" + r3);
        String r4 = new String(r6, 1, 6, StandardCharsets.ISO_8859_1);
        if (r3 == VorbisPacketType.SETUP_HEADER.getType()) goto L5;
        return;
    L5:
        if (r4.equals(VorbisHeader.CAPTURE_PATTERN) == false) goto L9;
        this.isValid = true;
        return;
    }

    public boolean isValid() {
        return this.isValid;
    }
}
