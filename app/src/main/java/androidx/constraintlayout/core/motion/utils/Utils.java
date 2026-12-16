package androidx.constraintlayout.core.motion.utils;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    static DebugHandle sOurHandle;

    public interface DebugHandle {
        void message(String r3);
    }

    public Utils() {
    }

    private static int clamp(int r3) {
        int r4 = (r3 & (~(r3 >> 31))) - 255;
        return (r4 & (r4 >> 31)) + 255;
    }

    public static void log(String r3, String r4) {
        System.out.println(r3 + " : " + r4);
    }

    public static void logStack(String r7, int r8) {
        StackTraceElement[] r3 = new Throwable().getStackTrace();
        int r4 = 1;
        int r9 = Math.min(r8, r3.length - 1);
        String r5 = " ";
    L3:
        if (r4 > r9) goto L5;
        StackTraceElement r6 = r3[r4];
        String r10 = ".(" + r6.getFileName() + ":" + r6.getLineNumber() + ") " + r6.getMethodName();
        r5 = r5 + " ";
        System.out.println(r7 + r5 + r10 + r5);
        r4 = r4 + 1;
        goto L3
    }

    public static void loge(String r3, String r4) {
        System.err.println(r3 + " : " + r4);
    }

    public static int rgbaTocColor(float r3, float r4, float r5, float r6) {
        int r7 = clamp((int) (r3 * 255.0f));
        int r8 = clamp((int) (r4 * 255.0f));
        int r9 = clamp((int) (r5 * 255.0f));
        int r10 = r7 << 16;
        return ((r10 | (clamp((int) (r6 * 255.0f)) << 24)) | (r8 << 8)) | r9;
    }

    public static void setDebugHandle(DebugHandle r3) {
        sOurHandle = r3;
    }

    public static void socketSend(String r4) {
        OutputStream r3 = new Socket("127.0.0.1", 5327).getOutputStream();     // Catch: IOException -> L4
        r3.write(r4.getBytes());     // Catch: IOException -> L4
        r3.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
    }

    public int getInterpolatedColor(float[] r8) {
        int r3 = clamp((int) (((float) Math.pow(r8[0], 0.45454545454545453d)) * 255.0f));
        int r4 = clamp((int) (((float) Math.pow(r8[1], 0.45454545454545453d)) * 255.0f));
        return (((clamp((int) (r8[3] * 255.0f)) << 24) | (r3 << 16)) | (r4 << 8)) | clamp((int) (((float) Math.pow(r8[2], 0.45454545454545453d)) * 255.0f));
    }

    public static void log(String r5) {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        String r4 = (r3.getMethodName() + "                  ").substring(0, 17);
        String r6 = ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ")" + "    ".substring(Integer.toString(r3.getLineNumber()).length()) + r4;
        System.out.println(r6 + " " + r5);
        DebugHandle r7 = sOurHandle;
        if (r7 == null) goto L6;
        r7.message(r6 + " " + r5);
        return;
    }
}
