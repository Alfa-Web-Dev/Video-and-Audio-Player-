package kotlin.io.path;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001e\u0010\r\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Ljava/nio/file/Path;", TtmlNode.RUBY_BASE, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/nio/file/Path;", "", "glob", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/file/Path;Ljava/lang/String;)Ljava/util/List;", "j", "(Ljava/nio/file/Path;)Ljava/lang/String;", "getName$annotations", "(Ljava/nio/file/Path;)V", "name", "kotlin-stdlib-jdk7"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension
class PathsKt__PathUtilsKt extends PathsKt__PathRecursiveFunctionsKt {
    public static final String j(Path r3) {
        Intrinsics.h(r3, "<this>");
        Path r4 = c0.a(r3);
        if (r4 == null) goto L5;
        String r5 = r4.toString();
    L6:
        if (r5 != null) goto L9;
        return "";
    L9:
        return r5;
    L5:
        r5 = null;
        goto L6
    }

    public static final List k(Path r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "glob");
        DirectoryStream r5 = d0.a(r3, r4);
        DirectoryStream r6 = e0.a(r5);     // Catch: Throwable -> L6
        Intrinsics.e(r6);     // Catch: Throwable -> L6
        List r7 = CollectionsKt.j1(r6);     // Catch: Throwable -> L6
        CloseableKt.a(r5, null);
        return r7;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        CloseableKt.a(r5, th);
        throw th;
    }

    public static /* synthetic */ List l(Path r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = ProxyConfig.MATCH_ALL_SCHEMES;
    L6:
        return k(r3, r4);
    }

    public static final Path m(Path r4, Path r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, TtmlNode.RUBY_BASE);
        return PathRelativizer.f86550a.a(r4, r5);
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e.getMessage() + "\nthis path: " + r4 + "\nbase path: " + r5, e);
    }
}
