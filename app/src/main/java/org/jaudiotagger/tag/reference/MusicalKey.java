package org.jaudiotagger.tag.reference;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final enum MusicalKey extends Enum<MusicalKey> {
    private static final /* synthetic */ MusicalKey[] $VALUES = null;
    public static final MusicalKey FLAT = null;
    private static final int MAX_KEY_LENGTH = 3;
    public static final MusicalKey MINOR = null;
    public static final MusicalKey NOTE_A = null;
    public static final MusicalKey NOTE_B = null;
    public static final MusicalKey NOTE_C = null;
    public static final MusicalKey NOTE_D = null;
    public static final MusicalKey NOTE_E = null;
    public static final MusicalKey NOTE_F = null;
    public static final MusicalKey NOTE_G = null;
    public static final MusicalKey OFF_KEY = null;
    public static final MusicalKey SHARP = null;
    private static final HashMap<String, MusicalKey> groundKeyMap = null;
    private static final HashMap<String, MusicalKey> halfKeyMap = null;
    private String value;

    static {
        MusicalKey r3 = new MusicalKey("NOTE_A", 0, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        NOTE_A = r3;
        MusicalKey r4 = new MusicalKey("NOTE_B", 1, "B");
        NOTE_B = r4;
        MusicalKey r5 = new MusicalKey("NOTE_C", 2, "C");
        NOTE_C = r5;
        MusicalKey r6 = new MusicalKey("NOTE_D", 3, "D");
        NOTE_D = r6;
        MusicalKey r7 = new MusicalKey("NOTE_E", 4, ExifInterface.LONGITUDE_EAST);
        NOTE_E = r7;
        MusicalKey r8 = new MusicalKey("NOTE_F", 5, "F");
        NOTE_F = r8;
        MusicalKey r9 = new MusicalKey("NOTE_G", 6, RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        NOTE_G = r9;
        MusicalKey r10 = new MusicalKey("FLAT", 7, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        FLAT = r10;
        MusicalKey r11 = new MusicalKey("SHARP", 8, "#");
        SHARP = r11;
        MusicalKey r12 = new MusicalKey("MINOR", 9, CmcdData.OBJECT_TYPE_MANIFEST);
        MINOR = r12;
        MusicalKey r13 = new MusicalKey("OFF_KEY", 10, "o");
        OFF_KEY = r13;
        $VALUES = new MusicalKey[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
        EnumSet r14 = EnumSet.of(r3, new MusicalKey[]{r4, r5, r6, r7, r8, r9});
        groundKeyMap = new HashMap(values().length);
        Iterator r15 = r14.iterator();
    L4:
        if (r15.hasNext() == false) goto L6;
        MusicalKey r16 = (MusicalKey) r15.next();
        groundKeyMap.put(r16.getValue(), r16);
        goto L4
    L6:
        EnumSet r17 = EnumSet.of(FLAT, SHARP, MINOR);
        halfKeyMap = new HashMap(values().length);
        Iterator r18 = r17.iterator();
    L8:
        if (r18.hasNext() == false) goto L10;
        MusicalKey r19 = (MusicalKey) r18.next();
        halfKeyMap.put(r19.getValue(), r19);
        goto L8
    }

    private MusicalKey(String r3, int r4, String r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static boolean isValid(String r6) {
        if (r6 != null) goto L5;
    L30:
        return false;
    L5:
        if (r6.length() > 3) goto L30;
        if (r6.length() == 0) goto L30;
        if (r6.length() != 1) goto L15;
        if (r6.equals(OFF_KEY.getValue()) == false) goto L15;
        return true;
    L15:
        if (groundKeyMap.containsKey(r6.substring(0, 1)) == true) goto L18;
        return false;
    L18:
        if (r6.length() == 2) goto L22;
        if (r6.length() == 3) goto L22;
    L25:
        if (r6.length() == 3) goto L27;
    L29:
        return true;
    L27:
        if (r6.substring(2, 3).equals(MINOR.getValue()) == true) goto L29;
        return false;
    L22:
        if (halfKeyMap.containsKey(r6.substring(1, 2)) == true) goto L25;
        return false;
    }

    public static MusicalKey valueOf(String r3) {
        return (MusicalKey) Enum.valueOf(MusicalKey.class, r3);
    }

    public static MusicalKey[] values() {
        return (MusicalKey[]) $VALUES.clone();
    }

    public String getValue() {
        return this.value;
    }
}
