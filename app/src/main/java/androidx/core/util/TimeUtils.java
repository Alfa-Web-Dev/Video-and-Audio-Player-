package androidx.core.util;

import androidx.annotation.RestrictTo;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class TimeUtils {

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int HUNDRED_DAY_FIELD_LEN = 19;
    private static final int SECONDS_PER_DAY = 86400;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_MINUTE = 60;
    private static char[] sFormatStr;
    private static final Object sFormatSync = null;

    static {
        sFormatSync = new Object();
        sFormatStr = new char[24];
    }

    private TimeUtils() {
    }

    private static int accumField(int r3, int r4, boolean r5, int r6) {
        if (r3 > 99) goto L22;
        if (r5 == false) goto L8;
        if (r6 >= 3) goto L22;
    L8:
        if (r3 > 9) goto L20;
        if (r5 == false) goto L12;
        if (r6 >= 2) goto L20;
    L12:
        if (r5 == true) goto L18;
        if (r3 > 0) goto L18;
        return 0;
    L18:
        return r4 + 1;
    L20:
        return r4 + 2;
    L22:
        return r4 + 3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void formatDuration(long r3, StringBuilder r4) {
        Object r5 = sFormatSync;
        monitor-enter(r5);
        int r6 = formatDurationLocked(r3, 0);     // Catch: Throwable -> L8
        r4.append(sFormatStr, 0, r6);     // Catch: Throwable -> L8
        monitor-exit(r5);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private static int formatDurationLocked(long r16, int r18) {
        long r3 = r16;
        if (sFormatStr.length >= r18) goto L5;
        sFormatStr = new char[r18];
    L5:
        char[] r4 = sFormatStr;
        if (r3 != 0) goto L12;
        int r5 = r18 - 1;
    L8:
        if (r5 <= 0) goto L10;
        r4[0] = TokenParser.SP;
        goto L8
    L10:
        r4[0] = '0';
        return 1;
    L12:
        if (r3 <= 0) goto L14;
        char r6 = '+';
    L15:
        int r12 = (int) (r3 % 1000);
        int r7 = (int) Math.floor(r3 / 1000);
        if (r7 <= 86400) goto L18;
        int r8 = r7 / 86400;
        r7 = r7 - (86400 * r8);
    L20:
        if (r7 <= SECONDS_PER_HOUR) goto L22;
        int r9 = r7 / SECONDS_PER_HOUR;
        r7 = r7 - (r9 * SECONDS_PER_HOUR);
    L24:
        if (r7 <= 60) goto L26;
        int r10 = r7 / 60;
        r7 = r7 - (r10 * 60);
        int r13 = r10;
    L28:
        if (r18 == 0) goto L48;
        int r11 = accumField(r8, 1, false, 0);
        if (r11 <= 0) goto L32;
        boolean r14 = true;
    L33:
        int r15 = r11 + accumField(r9, 1, r14, 2);
        if (r15 <= 0) goto L36;
        boolean r17 = true;
    L37:
        int r19 = r15 + accumField(r13, 1, r17, 2);
        if (r19 <= 0) goto L40;
        boolean r20 = true;
    L41:
        int r21 = r19 + accumField(r7, 1, r20, 2);
        if (r21 <= 0) goto L44;
        int r22 = 3;
    L45:
        int r23 = r21 + (accumField(r12, 2, true, r22) + 1);
        int r24 = 0;
    L46:
        if (r23 >= r18) goto L49;
        r4[r24] = TokenParser.SP;
        r24 = r24 + 1;
        r23 = r23 + 1;
    L49:
        r4[r24] = r6;
        int r25 = r24 + 1;
        if (r18 == 0) goto L52;
        boolean r26 = true;
    L53:
        int r27 = printField(r4, r8, 'd', r25, false, 0);
        if (r27 == r25) goto L56;
        boolean r28 = true;
    L57:
        if (r26 == false) goto L59;
        int r29 = 2;
    L60:
        int r30 = printField(r4, r9, 'h', r27, r28, r29);
        if (r30 == r25) goto L63;
        boolean r31 = true;
    L64:
        if (r26 == false) goto L66;
        int r32 = 2;
    L67:
        int r33 = printField(r4, r13, 'm', r30, r31, r32);
        if (r33 == r25) goto L70;
        boolean r34 = true;
    L71:
        if (r26 == false) goto L73;
        int r35 = 2;
    L74:
        int r36 = printField(r4, r7, 's', r33, r34, r35);
        if (r26 == false) goto L78;
        if (r36 == r25) goto L78;
        int r37 = 3;
    L79:
        int r38 = printField(r4, r12, 'm', r36, true, r37);
        r4[r38] = 's';
        return r38 + 1;
    L78:
        r37 = 0;
        goto L79
    L73:
        r35 = 0;
        goto L74
    L70:
        r34 = false;
        goto L71
    L66:
        r32 = 0;
        goto L67
    L63:
        r31 = false;
        goto L64
    L59:
        r29 = 0;
        goto L60
    L56:
        r28 = false;
        goto L57
    L52:
        r26 = false;
        goto L53
    L44:
        r22 = 0;
        goto L45
    L40:
        r20 = false;
        goto L41
    L36:
        r17 = false;
        goto L37
    L32:
        r14 = false;
        goto L33
    L48:
        r24 = 0;
        goto L49
    L26:
        r13 = 0;
        goto L28
    L22:
        r9 = 0;
        goto L24
    L18:
        r8 = 0;
        goto L20
    L14:
        r3 = -r3;
        r6 = '-';
        goto L15
    }

    private static int printField(char[] r3, int r4, char r5, int r6, boolean r7, int r8) {
        if (r7 == true) goto L6;
        if (r4 > 0) goto L6;
        return r6;
    L6:
        if (r7 == false) goto L10;
        if (r8 < 3) goto L10;
    L11:
        int r9 = r4 / 100;
        r3[r6] = (char) (r9 + 48);
        int r10 = r6 + 1;
        r4 = r4 - (r9 * 100);
    L14:
        if (r7 == false) goto L17;
        if (r8 < 2) goto L17;
    L19:
        int r11 = r4 / 10;
        r3[r10] = (char) (r11 + 48);
        r10 = r10 + 1;
        r4 = r4 - (r11 * 10);
    L20:
        r3[r10] = (char) (r4 + 48);
        r3[r10 + 1] = r5;
        return r10 + 2;
    L17:
        if (r4 > 9) goto L19;
        if (r6 == r10) goto L20;
    L10:
        if (r4 > 99) goto L11;
        r10 = r6;
        goto L14
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void formatDuration(long r3, PrintWriter r4, int r5) {
        Object r6 = sFormatSync;
        monitor-enter(r6);
        int r7 = formatDurationLocked(r3, r5);     // Catch: Throwable -> L7
        r4.print(new String(sFormatStr, 0, r7));     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void formatDuration(long r3, PrintWriter r4) {
        formatDuration(r3, r4, 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void formatDuration(long r3, long r4, PrintWriter r6) {
        if (r3 != 0) goto L6;
        r6.print("--");
        return;
    L6:
        formatDuration(r3 - r4, r6, 0);
    }
}
