package kotlin.io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR(\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R(\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R(\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R*\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0016"}, d2 = {"Lkotlin/io/path/FileVisitorImpl;", "Ljava/nio/file/SimpleFileVisitor;", "Ljava/nio/file/Path;", "dir", "Ljava/nio/file/attribute/BasicFileAttributes;", "attrs", "Ljava/nio/file/FileVisitResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", "file", "c", "Ljava/io/IOException;", "exc", "d", "(Ljava/nio/file/Path;Ljava/io/IOException;)Ljava/nio/file/FileVisitResult;", "a", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "onPreVisitDirectory", "onVisitFile", "onVisitFileFailed", "onPostVisitDirectory", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class FileVisitorImpl extends SimpleFileVisitor<Path> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f86533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f86534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function2 f86535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f86536d;

    public FileVisitResult a(Path r3, IOException r4) {
        Intrinsics.h(r3, "dir");
        Function2 r5 = this.f86536d;
        if (r5 == null) goto L8;
        FileVisitResult r6 = e.a(r5.invoke(r3, r4));
        if (r6 == null) goto L8;
        return r6;
    L8:
        FileVisitResult r7 = super.postVisitDirectory(r3, r4);
        Intrinsics.g(r7, "postVisitDirectory(...)");
        return r7;
    }

    public FileVisitResult b(Path r3, BasicFileAttributes r4) {
        Intrinsics.h(r3, "dir");
        Intrinsics.h(r4, "attrs");
        Function2 r5 = this.f86533a;
        if (r5 == null) goto L8;
        FileVisitResult r6 = e.a(r5.invoke(r3, r4));
        if (r6 == null) goto L8;
        return r6;
    L8:
        FileVisitResult r7 = super.preVisitDirectory(r3, r4);
        Intrinsics.g(r7, "preVisitDirectory(...)");
        return r7;
    }

    public FileVisitResult c(Path r3, BasicFileAttributes r4) {
        Intrinsics.h(r3, "file");
        Intrinsics.h(r4, "attrs");
        Function2 r5 = this.f86534b;
        if (r5 == null) goto L8;
        FileVisitResult r6 = e.a(r5.invoke(r3, r4));
        if (r6 == null) goto L8;
        return r6;
    L8:
        FileVisitResult r7 = super.visitFile(r3, r4);
        Intrinsics.g(r7, "visitFile(...)");
        return r7;
    }

    public FileVisitResult d(Path r3, IOException r4) {
        Intrinsics.h(r3, "file");
        Intrinsics.h(r4, "exc");
        Function2 r5 = this.f86535c;
        if (r5 == null) goto L8;
        FileVisitResult r6 = e.a(r5.invoke(r3, r4));
        if (r6 == null) goto L8;
        return r6;
    L8:
        FileVisitResult r7 = super.visitFileFailed(r3, r4);
        Intrinsics.g(r7, "visitFileFailed(...)");
        return r7;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object r3, IOException r4) {
        return a(a.a(r3), r4);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object r3, BasicFileAttributes r4) {
        return b(a.a(r3), r4);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object r3, BasicFileAttributes r4) {
        return c(a.a(r3), r4);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object r3, IOException r4) {
        return d(a.a(r3), r4);
    }
}
