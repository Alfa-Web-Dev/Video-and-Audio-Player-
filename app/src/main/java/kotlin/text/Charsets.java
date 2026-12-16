package kotlin.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lkotlin/text/Charsets;", "", "<init>", "()V", "Ljava/nio/charset/Charset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/nio/charset/Charset;", "UTF_8", "c", "UTF_16", "d", "UTF_16BE", "e", "UTF_16LE", "f", "US_ASCII", "g", "ISO_8859_1", CmcdData.STREAMING_FORMAT_HLS, "utf_32le", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "utf_32be", "()Ljava/nio/charset/Charset;", "UTF_32LE", "a", "UTF_32BE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Charsets {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charsets f90871a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f90872b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f90873c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f90874d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f90875e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f90876f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f90877g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f90878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f90879i;

    static {
        f90871a = new Charsets();
        Charset r3 = Charset.forName("UTF-8");
        Intrinsics.g(r3, "forName(...)");
        f90872b = r3;
        Charset r4 = Charset.forName("UTF-16");
        Intrinsics.g(r4, "forName(...)");
        f90873c = r4;
        Charset r5 = Charset.forName("UTF-16BE");
        Intrinsics.g(r5, "forName(...)");
        f90874d = r5;
        Charset r6 = Charset.forName("UTF-16LE");
        Intrinsics.g(r6, "forName(...)");
        f90875e = r6;
        Charset r7 = Charset.forName("US-ASCII");
        Intrinsics.g(r7, "forName(...)");
        f90876f = r7;
        Charset r8 = Charset.forName("ISO-8859-1");
        Intrinsics.g(r8, "forName(...)");
        f90877g = r8;
    }

    private Charsets() {
    }

    public final Charset a() {
        Charset r3 = f90879i;
        if (r3 != null) goto L6;
        Charset r4 = Charset.forName("UTF-32BE");
        Intrinsics.g(r4, "forName(...)");
        f90879i = r4;
        return r4;
    L6:
        return r3;
    }

    public final Charset b() {
        Charset r3 = f90878h;
        if (r3 != null) goto L6;
        Charset r4 = Charset.forName("UTF-32LE");
        Intrinsics.g(r4, "forName(...)");
        f90878h = r4;
        return r4;
    L6:
        return r3;
    }
}
