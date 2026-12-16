package okio;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "", "beginIndex", "endIndex", "", "a", "(Ljava/lang/String;II)J", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class Utf8 {
    public static final long a(String r9, int r10, int r11) {
        Intrinsics.h(r9, "<this>");
        if (r10 < 0) goto L41;
        if (r11 < r10) goto L39;
        if (r11 > r9.length()) goto L37;
        long r3 = 0;
    L8:
        if (r10 >= r11) goto L35;
        char r4 = r9.charAt(r10);
        if (r4 < 128) goto L11;
        if (r4 < 2048) goto L15;
        if (r4 < 55296) goto L34;
        if (r4 > 57343) goto L34;
        int r6 = r10 + 1;
        if (r6 >= r11) goto L25;
        char r7 = r9.charAt(r6);
    L27:
        if (r4 > 56319) goto L33;
        if (r7 < 56320) goto L33;
        if (r7 > 57343) goto L33;
        r3 = r3 + ((long) 4);
        r10 = r10 + 2;
    L33:
        r3 = r3 + 1;
        r10 = r6;
        goto L8
    L25:
        r7 = 0;
    L34:
        int r5 = 3;
    L16:
        r3 = r3 + ((long) r5);
    L12:
        r10 = r10 + 1;
        goto L8
    L15:
        r5 = 2;
        goto L16
    L11:
        r3 = r3 + 1;
        goto L12
    L35:
        return r3;
    L37:
        throw new IllegalArgumentException(("endIndex > string.length: " + r11 + " > " + r9.length()).toString());
    L39:
        throw new IllegalArgumentException(("endIndex < beginIndex: " + r11 + " < " + r10).toString());
    L41:
        throw new IllegalArgumentException(("beginIndex < 0: " + r10).toString());
    }

    public static /* synthetic */ long b(String r3, int r4, int r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.length();
    L9:
        return a(r3, r4, r5);
    }
}
