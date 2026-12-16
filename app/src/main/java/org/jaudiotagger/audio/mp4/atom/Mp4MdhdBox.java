package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4MdhdBox extends AbstractMp4Box {
    public static final int CREATED_DATE_LONG_LENGTH = 8;
    public static final int CREATED_DATE_LONG_POS = 4;
    public static final int CREATED_DATE_SHORT_LENGTH = 4;
    public static final int CREATED_DATE_SHORT_POS = 4;
    public static final int DURATION_LONG_LENGTH = 8;
    public static final int DURATION_LONG_POS = 24;
    public static final int DURATION_SHORT_LENGTH = 4;
    public static final int DURATION_SHORT_POS = 16;
    private static final int LONG_FORMAT = 1;
    public static final int MODIFIED_DATE_LONG_LENGTH = 8;
    public static final int MODIFIED_DATE_LONG_POS = 12;
    public static final int MODIFIED_DATE_SHORT_LENGTH = 4;
    public static final int MODIFIED_DATE_SHORT_POS = 8;
    public static final int OTHER_FLAG_LENGTH = 3;
    public static final int OTHER_FLAG_POS = 1;
    public static final int TIMESCALE_LENGTH = 4;
    public static final int TIMESCALE_LONG_POS = 20;
    public static final int TIMESCALE_SHORT_POS = 12;
    public static final int VERSION_FLAG_LENGTH = 1;
    public static final int VERSION_FLAG_POS = 0;
    private int samplingRate;
    private long timeLength;

    public Mp4MdhdBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.header = r3;
        r4.order(ByteOrder.BIG_ENDIAN);
        if (r4.get(0) != 1) goto L6;
        this.samplingRate = r4.getInt(20);
        this.timeLength = r4.getLong(24);
        return;
    L6:
        this.samplingRate = r4.getInt(12);
        this.timeLength = Utils.u(r4.getInt(16));
    }

    public int getSampleRate() {
        return this.samplingRate;
    }

    public long getTimeLength() {
        return this.timeLength;
    }
}
