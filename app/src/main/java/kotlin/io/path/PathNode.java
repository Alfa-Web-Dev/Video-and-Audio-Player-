package kotlin.io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlin/io/path/PathNode;", "", "Ljava/nio/file/Path;", "path", "key", "parent", "<init>", "(Ljava/nio/file/Path;Ljava/lang/Object;Lkotlin/io/path/PathNode;)V", "a", "Ljava/nio/file/Path;", "d", "()Ljava/nio/file/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "Lkotlin/io/path/PathNode;", "()Lkotlin/io/path/PathNode;", "", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "e", "(Ljava/util/Iterator;)V", "contentIterator", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class PathNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f86546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f86547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PathNode f86548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Iterator f86549d;

    public PathNode(Path r3, Object r4, PathNode r5) {
        Intrinsics.h(r3, "path");
        this.f86546a = r3;
        this.f86547b = r4;
        this.f86548c = r5;
    }

    public final Iterator a() {
        return this.f86549d;
    }

    public final Object b() {
        return this.f86547b;
    }

    public final PathNode c() {
        return this.f86548c;
    }

    public final Path d() {
        return this.f86546a;
    }

    public final void e(Iterator r3) {
        this.f86549d = r3;
    }
}
