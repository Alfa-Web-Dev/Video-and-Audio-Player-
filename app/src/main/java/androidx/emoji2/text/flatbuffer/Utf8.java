package androidx.emoji2.text.flatbuffer;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class Utf8 {
    private static Utf8 DEFAULT;

    static class DecodeUtil {
        DecodeUtil() {
        }

        static void handleFourBytes(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) throws IllegalArgumentException {
            if (isNotTrailingByte(r4) == true) goto L13;
            if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L13;
            if (isNotTrailingByte(r5) == true) goto L13;
            if (isNotTrailingByte(r6) == true) goto L13;
            int r9 = ((((r3 & 7) << 18) | (trailingByteValue(r4) << 12)) | (trailingByteValue(r5) << 6)) | trailingByteValue(r6);
            r7[r8] = highSurrogate(r9);
            r7[r8 + 1] = lowSurrogate(r9);
            return;
        L13:
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        static void handleOneByte(byte r3, char[] r4, int r5) {
            r4[r5] = (char) r3;
        }

        static void handleThreeBytes(byte r3, byte r4, byte r5, char[] r6, int r7) throws IllegalArgumentException {
            if (isNotTrailingByte(r4) == true) goto L15;
            if (r3 != (-32)) goto L8;
            if (r4 < (-96)) goto L15;
        L8:
            if (r3 != (-19)) goto L11;
            if (r4 >= (-96)) goto L15;
        L11:
            if (isNotTrailingByte(r5) == true) goto L15;
            r6[r7] = (char) ((((r3 & 15) << 12) | (trailingByteValue(r4) << 6)) | trailingByteValue(r5));
            return;
        L15:
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        static void handleTwoBytes(byte r3, byte r4, char[] r5, int r6) throws IllegalArgumentException {
            if (r3 < (-62)) goto L11;
            if (isNotTrailingByte(r4) == true) goto L9;
            r5[r6] = (char) (((r3 & 31) << 6) | trailingByteValue(r4));
            return;
        L9:
            throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
        L11:
            throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
        }

        private static char highSurrogate(int r3) {
            return (char) ((r3 >>> 10) + 55232);
        }

        private static boolean isNotTrailingByte(byte r3) {
            if (r3 <= (-65)) goto L6;
            return true;
        L6:
            return false;
        }

        static boolean isOneByte(byte r3) {
            if (r3 < 0) goto L5;
            return true;
        L5:
            return false;
        }

        static boolean isThreeBytes(byte r3) {
            if (r3 >= (-16)) goto L6;
            return true;
        L6:
            return false;
        }

        static boolean isTwoBytes(byte r3) {
            if (r3 >= (-32)) goto L6;
            return true;
        L6:
            return false;
        }

        private static char lowSurrogate(int r3) {
            return (char) ((r3 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        }

        private static int trailingByteValue(byte r3) {
            return r3 & 63;
        }
    }

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    public Utf8() {
    }

    public static Utf8 getDefault() {
        if (DEFAULT != null) goto L6;
        DEFAULT = new Utf8Safe();
    L6:
        return DEFAULT;
    }

    public static void setDefault(Utf8 r3) {
        DEFAULT = r3;
    }

    public abstract String decodeUtf8(ByteBuffer r3, int r4, int r5);

    public abstract void encodeUtf8(CharSequence r3, ByteBuffer r4);

    public abstract int encodedLength(CharSequence r3);
}
