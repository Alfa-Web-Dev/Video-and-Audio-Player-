package org.jaudiotagger.tag.id3;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class ID3Unsynchronization {
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.id3");
    }

    public ID3Unsynchronization() {
    }

    public static boolean requiresUnsynchronization(byte[] r5) {
        int r3 = 0;
    L4:
        if (r3 >= (r5.length - 1)) goto L14;
        if ((r5[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L13;
        if ((r5[r3 + 1] & 224) != 224) goto L13;
        if (logger.isLoggable(Level.FINEST) == false) goto L12;
        logger.finest("Unsynchronisation required found bit at:" + r3);
    L12:
        return true;
    L13:
        r3 = r3 + 1;
        goto L4
    L14:
        return false;
    }

    public static ByteBuffer synchronize(ByteBuffer r7) {
        int r3 = r7.remaining();
        byte[] r4 = new byte[r3 + 1];
        r7.get(r4, 0, r3);
        boolean r5 = true;
        int r6 = 0;
        int r8 = 0;
    L3:
        if (r6 >= r3) goto L14;
        int r9 = r6 + 1;
        byte r10 = r4[r6];
        if (r5 == true) goto L7;
        if (r10 != 0) goto L7;
    L9:
        if ((r10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255) goto L11;
        r5 = true;
    L12:
        r6 = r9;
        goto L3
    L11:
        r5 = false;
    L7:
        r4[r8] = r10;
        r8 = r8 + 1;
        goto L9
    L14:
        return ByteBuffer.wrap(r4, 0, r8);
    }

    public static byte[] unsynchronize(byte[] r7) {
        ByteArrayInputStream r3 = new ByteArrayInputStream(r7);
        ByteArrayOutputStream r4 = new ByteArrayOutputStream(r7.length);
        int r5 = 0;
    L4:
        if (r3.available() <= 0) goto L22;
        int r6 = r3.read();
        r5 = r5 + 1;
        r4.write(r6);
        if ((r6 & 255) != 255) goto L4;
        if (r3.available() <= 0) goto L4;
        r3.mark(1);
        int r8 = r3.read();
        if ((r8 & 224) == 224) goto L12;
        if (r8 == 0) goto L17;
    L20:
        r3.reset();
        goto L4
    L17:
        if (logger.isLoggable(Level.FINEST) == false) goto L19;
        logger.finest("Inserting zero unsynchronisation bit at:" + r5);
    L19:
        r4.write(0);
        goto L20
    L12:
        if (logger.isLoggable(Level.FINEST) == false) goto L14;
        logger.finest("Writing unsynchronisation bit at:" + r5);
    L14:
        r4.write(0);
        goto L20
    L22:
        if ((r7[r7.length - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L25;
        logger.finest("Adding unsynchronisation bit at end of stream");
        r4.write(0);
    L25:
        return r4.toByteArray();
    }
}
