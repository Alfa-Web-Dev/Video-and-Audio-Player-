package kotlin.io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0018\u001a\u00060\u0014j\u0002`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlin/io/LineReader;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[B", "bytes", "", "c", "[C", "chars", "Ljava/nio/ByteBuffer;", "d", "Ljava/nio/ByteBuffer;", "byteBuf", "Ljava/nio/CharBuffer;", "e", "Ljava/nio/CharBuffer;", "charBuf", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "f", "Ljava/lang/StringBuilder;", "sb", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class LineReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LineReader f86473a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f86474b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f86475c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ByteBuffer f86476d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CharBuffer f86477e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final StringBuilder f86478f = null;

    static {
        f86473a = new LineReader();
        byte[] r3 = new byte[32];
        f86474b = r3;
        char[] r4 = new char[32];
        f86475c = r4;
        ByteBuffer r5 = ByteBuffer.wrap(r3);
        Intrinsics.g(r5, "wrap(...)");
        f86476d = r5;
        CharBuffer r6 = CharBuffer.wrap(r4);
        Intrinsics.g(r6, "wrap(...)");
        f86477e = r6;
        f86478f = new StringBuilder();
    }

    private LineReader() {
    }
}
