package org.jaudiotagger.tag.id3;

import java.util.logging.Logger;
import org.jaudiotagger.tag.TagException;

/* JADX INFO: loaded from: classes5.dex */
public class ID3Tags {
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.id3");
    }

    private ID3Tags() {
    }

    public static String convertFrameID22To23(String r3) {
        if (r3.length() >= 3) goto L7;
        return null;
    L7:
        return ID3Frames.convertv22Tov23.get((String) r3.subSequence(0, 3));
    }

    public static String convertFrameID22To24(String r4) {
        if (r4.length() >= 3) goto L5;
        return null;
    L5:
        String r5 = ID3Frames.convertv22Tov23.get(r4.substring(0, 3));
        if (r5 == null) goto L14;
        String r3 = ID3Frames.convertv23Tov24.get(r5);
        if (r3 == null) goto L10;
        return r3;
    L10:
        if (ID3v24Frames.getInstanceOf().getIdToValueMap().get(r5) == null) goto L12;
        return r5;
    L12:
        return null;
    L14:
        return null;
    }

    public static String convertFrameID23To22(String r3) {
        if (r3.length() >= 4) goto L6;
        return null;
    L6:
        if (ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(r3) == true) goto L8;
        return null;
    L8:
        return ID3Frames.convertv23Tov22.get(r3.substring(0, 4));
    }

    public static String convertFrameID23To24(String r3) {
        if (r3.length() >= 4) goto L6;
        return null;
    L6:
        if (ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(r3) == true) goto L8;
        return null;
    L8:
        if (ID3v24Frames.getInstanceOf().getIdToValueMap().containsKey(r3) == false) goto L11;
        return r3;
    L11:
        return ID3Frames.convertv23Tov24.get(r3.substring(0, 4));
    }

    public static String convertFrameID24To23(String r3) {
        if (r3.length() >= 4) goto L6;
        return null;
    L6:
        String r4 = ID3Frames.convertv24Tov23.get(r3);
        if (r4 == null) goto L9;
    L11:
        return r4;
    L9:
        if (ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(r3) == false) goto L11;
        return r3;
    }

    public static Object copyObject(Object r3) {
        if (r3 != null) goto L24;
        return null;
    L24:
        return r3.getClass().getConstructor(new Class[]{r3.getClass()}).newInstance(new Object[]{r3});
    L7:
        e = move-exception;
        if ((e.getCause() instanceof Error) == true) goto L17;
        if ((e.getCause() instanceof RuntimeException) == false) goto L15;
        throw ((RuntimeException) e.getCause());
    L15:
        throw new IllegalArgumentException("InvocationTargetException: Unable to invoke constructor to create copy");
    L17:
        throw ((Error) e.getCause());
    L21:
        throw new IllegalArgumentException("IllegalAccessException: No access to run constructor to create copy" + r3.getClass().getName());
    L19:
        throw new IllegalArgumentException("InstantiationException: Unable to instantiate constructor to copy" + r3.getClass().getName());
    L23:
        throw new IllegalArgumentException("NoSuchMethodException: Error finding constructor to create copy:" + r3.getClass().getName());
    }

    public static long findNumber(String r3) throws TagException {
        return findNumber(r3, 0);
    }

    public static String forceFrameID22To23(String r3) {
        return ID3Frames.forcev22Tov23.get(r3);
    }

    public static String forceFrameID23To22(String r3) {
        return ID3Frames.forcev23Tov22.get(r3);
    }

    public static String forceFrameID23To24(String r3) {
        return ID3Frames.forcev23Tov24.get(r3);
    }

    public static String forceFrameID24To23(String r3) {
        return ID3Frames.forcev24Tov23.get(r3);
    }

    public static long getWholeNumber(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return Long.parseLong((String) r3);
    L7:
        if ((r3 instanceof Byte) == false) goto L11;
        return ((Byte) r3).byteValue();
    L11:
        if ((r3 instanceof Short) == false) goto L15;
        return ((Short) r3).shortValue();
    L15:
        if ((r3 instanceof Integer) == false) goto L19;
        return ((Integer) r3).intValue();
    L19:
        if ((r3 instanceof Long) == false) goto L23;
        return ((Long) r3).longValue();
    L23:
        throw new IllegalArgumentException("Unsupported value class: " + r3.getClass().getName());
    }

    public static boolean isID3v22FrameIdentifier(String r3) {
        if (r3.length() >= 3) goto L6;
        return false;
    L6:
        if (r3.length() == 3) goto L8;
    L11:
        return false;
    L8:
        if (ID3v22Frames.getInstanceOf().getIdToValueMap().containsKey(r3) == false) goto L11;
        return true;
    }

    public static boolean isID3v23FrameIdentifier(String r3) {
        if (r3.length() >= 4) goto L5;
    L8:
        return false;
    L5:
        if (ID3v23Frames.getInstanceOf().getIdToValueMap().containsKey(r3.substring(0, 4)) == false) goto L8;
        return true;
    }

    public static boolean isID3v24FrameIdentifier(String r3) {
        if (r3.length() >= 4) goto L5;
    L8:
        return false;
    L5:
        if (ID3v24Frames.getInstanceOf().getIdToValueMap().containsKey(r3.substring(0, 4)) == false) goto L8;
        return true;
    }

    public static String stripChar(String r6, char r7) {
        if (r6 == null) goto L12;
        char[] r3 = new char[r6.length()];
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r6.length()) goto L11;
        if (r6.charAt(r4) == r7) goto L9;
        r3[r5] = r6.charAt(r4);
        r5 = r5 + 1;
    L9:
        r4 = r4 + 1;
        goto L5
    L11:
        return new String(r3, 0, r5);
    L12:
        return null;
    }

    public static String truncate(String r3, int r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r4 >= 0) goto L8;
        return null;
    L8:
        if (r3.length() > r4) goto L10;
        return r3;
    L10:
        return r3.substring(0, r4);
    }

    public static long findNumber(String r4, int r5) throws TagException {
        if (r4 == null) goto L35;
        if (r5 < 0) goto L33;
        if (r5 >= r4.length()) goto L33;
    L7:
        if (r5 >= r4.length()) goto L16;
        if (r4.charAt(r5) < '0') goto L13;
        if (r4.charAt(r5) <= '9') goto L16;
    L13:
        if (r4.charAt(r5) == '-') goto L16;
        r5 = r5 + 1;
    L16:
        int r3 = r5 + 1;
    L18:
        if (r3 >= r4.length()) goto L26;
        if (r4.charAt(r3) < '0') goto L26;
        if (r4.charAt(r3) > '9') goto L26;
        r3 = r3 + 1;
    L26:
        if (r3 > r4.length()) goto L31;
        if (r3 <= r5) goto L31;
        return Long.parseLong(r4.substring(r5, r3));
    L31:
        throw new TagException("Unable to find integer in string: " + r4);
    L33:
        throw new IndexOutOfBoundsException("Offset to image string is out of bounds: offset = " + r5 + ", string.length()" + r4.length());
    L35:
        throw new NullPointerException("String is null");
    }
}
