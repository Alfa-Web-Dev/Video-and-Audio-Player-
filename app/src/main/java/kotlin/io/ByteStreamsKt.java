package kotlin.io;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljava/io/InputStream;", "Ljava/io/OutputStream;", "out", "", "bufferSize", "", "a", "(Ljava/io/InputStream;Ljava/io/OutputStream;I)J", "", "c", "(Ljava/io/InputStream;)[B", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
public final class ByteStreamsKt {
    public static final long a(InputStream r5, OutputStream r6, int r7) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "out");
        byte[] r8 = new byte[r7];
        int r3 = r5.read(r8);
        long r4 = 0;
    L3:
        if (r3 < 0) goto L5;
        r6.write(r8, 0, r3);
        r4 = r4 + ((long) r3);
        r3 = r5.read(r8);
        goto L3
    L5:
        return r4;
    }

    public static /* synthetic */ long b(InputStream r3, OutputStream r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = 8192;
    L6:
        return a(r3, r4, r5);
    }

    public static final byte[] c(InputStream r4) {
        Intrinsics.h(r4, "<this>");
        ByteArrayOutputStream r3 = new ByteArrayOutputStream(Math.max(8192, r4.available()));
        b(r4, r3, 0, 2, null);
        byte[] r5 = r3.toByteArray();
        Intrinsics.g(r5, "toByteArray(...)");
        return r5;
    }
}
