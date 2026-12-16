package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class AiffUtil {
    private static final SimpleDateFormat dateFmt = null;

    static {
        dateFmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
    }

    public AiffUtil() {
    }

    public static String formatDate(Date r3) {
        return dateFmt.format(r3);
    }

    public static double read80BitDouble(ByteBuffer r3) throws IOException {
        byte[] r4 = new byte[10];
        r3.get(r4);
        return new ExtDouble(r4).toDouble();
    }

    public static Date timestampToDate(long r7) {
        Calendar r3 = Calendar.getInstance();
        r3.set(1904, 0, 1, 0, 0, 0);
        int r4 = (int) (r7 / 3600);
        r3.add(11, r4);
        r3.add(13, (int) (r7 - (((long) r4) * 3600)));
        return r3.getTime();
    }
}
