package io.ktor.utils.io.core.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B\u001c\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0088\u0001\b\u0092\u0001\u00020\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lio/ktor/utils/io/core/internal/EncodeResult;", "", "Lkotlin/UShort;", "characters", "bytes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(SS)I", "", "value", "a", "(I)I", "", "e", "(I)Ljava/lang/String;", "d", "other", "", "c", "(ILjava/lang/Object;)Z", "I", "getValue", "()I", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
@JvmInline
public final class EncodeResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84836a;

    public static int a(int r3) {
        return r3;
    }

    public static int b(short r3, short r4) {
        return a(((r3 & 65535) << 16) | (r4 & 65535));
    }

    public static boolean c(int r3, Object r4) {
        if ((r4 instanceof EncodeResult) == true) goto L6;
        return false;
    L6:
        if (r3 == ((EncodeResult) r4).f()) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(int r3) {
        return Integer.hashCode(r3);
    }

    public static String e(int r3) {
        return "EncodeResult(value=" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return c(this.f84836a, r3);
    }

    public final /* synthetic */ int f() {
        return this.f84836a;
    }

    public int hashCode() {
        return d(this.f84836a);
    }

    public String toString() {
        return e(this.f84836a);
    }
}
