package org.jaudiotagger.logging;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractTagDisplayFormatter {
    private static HashMap<String, String> hexBinaryMap;
    protected int level;

    static {
        HashMap<String, String> r3 = new HashMap();
        hexBinaryMap = r3;
        r3.put("0", "0000");
        hexBinaryMap.put("1", "0001");
        hexBinaryMap.put("2", "0010");
        hexBinaryMap.put(ExifInterface.GPS_MEASUREMENT_3D, "0011");
        hexBinaryMap.put("4", "0100");
        hexBinaryMap.put(CampaignEx.CLICKMODE_ON, "0101");
        hexBinaryMap.put("6", "0110");
        hexBinaryMap.put("7", "0111");
        hexBinaryMap.put("8", "1000");
        hexBinaryMap.put("9", "1001");
        hexBinaryMap.put("a", "1010");
        hexBinaryMap.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "1011");
        hexBinaryMap.put("c", "1100");
        hexBinaryMap.put("d", "1101");
        hexBinaryMap.put("e", "1110");
        hexBinaryMap.put("f", "1111");
    }

    public AbstractTagDisplayFormatter() {
    }

    public static String displayAsBinary(byte r5) {
        String r6 = Integer.toHexString(r5);
        String r3 = "";
    L17:
        return "";
    L4:
        if (r6.length() != 8) goto L8;
        String r4 = r6.substring(6, 7);     // Catch: StringIndexOutOfBoundsException -> L17
        String r7 = r6.substring(7, 8);     // Catch: StringIndexOutOfBoundsException -> L17
    L6:
        String r8 = r7;
        r3 = r4;
    L16:
        return hexBinaryMap.get(r3) + hexBinaryMap.get(r8);
    L8:
        if (r6.length() != 2) goto L11;
        r4 = r6.substring(0, 1);     // Catch: StringIndexOutOfBoundsException -> L17
        r7 = r6.substring(1, 2);     // Catch: StringIndexOutOfBoundsException -> L17
        goto L6
    L11:
        if (r6.length() != 1) goto L14;
        r4 = "0";
        r7 = r6.substring(0, 1);     // Catch: StringIndexOutOfBoundsException -> L17
        goto L6
    L14:
        r8 = "";
        goto L16
    }

    public abstract void addElement(String r3, int r4);

    public abstract void addElement(String r3, String r4);

    public abstract void addElement(String r3, boolean r4);

    public abstract void closeHeadingElement(String r3);

    public abstract void openHeadingElement(String r3, int r4);

    public abstract void openHeadingElement(String r3, String r4);

    public abstract void openHeadingElement(String r3, boolean r4);

    public abstract String toString();
}
