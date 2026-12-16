package androidx.core.util;

import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a0\u0010\u0007\u001a\u00020\b*\u00020\u00022!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\nH\u0086\b\u001a\u0012\u0010\u000f\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0001\u001a\u001c\u0010\u0011\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0013"}, d2 = {"readBytes", "", "Landroid/util/AtomicFile;", "readText", "", "charset", "Ljava/nio/charset/Charset;", "tryWrite", "", "block", "Lkotlin/Function1;", "Ljava/io/FileOutputStream;", "Lkotlin/ParameterName;", "name", "out", "writeBytes", "array", "writeText", "text", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class AtomicFileKt {
    @NotNull
    public static final byte[] readBytes(@NotNull android.util.AtomicFile r3) {
        return r3.readFully();
    }

    @NotNull
    public static final String readText(@NotNull android.util.AtomicFile r3, @NotNull Charset r4) {
        return new String(r3.readFully(), r4);
    }

    public static /* synthetic */ String readText$default(android.util.AtomicFile r3, Charset r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = Charsets.f90872b;
    L6:
        return readText(r3, r4);
    }

    public static final void tryWrite(@NotNull android.util.AtomicFile r3, @NotNull Function1<? super FileOutputStream, Unit> r4) {
        FileOutputStream r5 = r3.startWrite();
        r4.invoke(r5);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.finishWrite(r5);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.failWrite(r5);
        InlineMarker.a(1);
        throw th;
    }

    public static final void writeBytes(@NotNull android.util.AtomicFile r3, @NotNull byte[] r4) {
        FileOutputStream r5 = r3.startWrite();
        r5.write(r4);     // Catch: Throwable -> L6
        r3.finishWrite(r5);
        return;
    L6:
        th = move-exception;
        r3.failWrite(r5);
        throw th;
    }

    public static final void writeText(@NotNull android.util.AtomicFile r3, @NotNull String r4, @NotNull Charset r5) {
        byte[] r6 = r4.getBytes(r5);
        Intrinsics.g(r6, "this as java.lang.String).getBytes(charset)");
        writeBytes(r3, r6);
    }

    public static /* synthetic */ void writeText$default(android.util.AtomicFile r3, String r4, Charset r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L5;
        r5 = Charsets.f90872b;
    L5:
        writeText(r3, r4, r5);
    }
}
