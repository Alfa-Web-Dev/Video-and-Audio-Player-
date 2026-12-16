package kotlin.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "", "f", "(C)I", "other", "", "ignoreCase", "g", "(CCZ)Z", CmcdData.STREAMING_FORMAT_HLS, "(C)Z", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/CharsKt")
@SourceDebugExtension
class CharsKt__CharKt extends CharsKt__CharJVMKt {
    public static int f(char r3) {
        int r4 = CharsKt__CharJVMKt.b(r3, 10);
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException("Char " + r3 + " is not a decimal digit");
    }

    public static final boolean g(char r3, char r4, boolean r5) {
        if (r3 != r4) goto L6;
        return true;
    L6:
        if (r5 == true) goto L8;
        return false;
    L8:
        char r6 = Character.toUpperCase(r3);
        char r7 = Character.toUpperCase(r4);
        if (r6 != r7) goto L11;
    L14:
        return true;
    L11:
        if (Character.toLowerCase(r6) == Character.toLowerCase(r7)) goto L14;
        return false;
    }

    public static boolean h(char r3) {
        if (55296 <= r3) goto L5;
    L8:
        return false;
    L5:
        if (r3 >= 57344) goto L8;
        return true;
    }
}
