package kotlin.io.path;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljava/nio/file/Path;", "path", "", "Ljava/nio/file/LinkOption;", "linkOptions", "", "d", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;", "Lkotlin/io/path/PathNode;", "", "c", "(Lkotlin/io/path/PathNode;)Z", "kotlin-stdlib-jdk7"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PathTreeWalkKt {
    public static final /* synthetic */ boolean a(PathNode r3) {
        return c(r3);
    }

    public static final /* synthetic */ Object b(Path r3, LinkOption[] r4) {
        return d(r3, r4);
    }

    private static final boolean c(PathNode r4) {
        PathNode r3 = r4.c();
    L3:
        if (r3 == null) goto L15;
        if (r3.b() != null) goto L7;
    L18:
        if (u.a(r3.d(), r4.d()) == false) goto L14;
        return true;
    L14:
        r3 = r3.c();
        goto L3
    L7:
        if (r4.b() == null) goto L18;
        if (Intrinsics.c(r3.b(), r4.b()) == false) goto L14;
        return true;
    L15:
        return false;
    }

    private static final Object d(Path r3, LinkOption[] r4) {
        LinkOption[] r5 = (LinkOption[]) Arrays.copyOf(r4, r4.length);     // Catch: Throwable -> L4
        BasicFileAttributes r6 = t.a(r3, s.a(), (LinkOption[]) Arrays.copyOf(r5, r5.length));     // Catch: Throwable -> L4
        Intrinsics.g(r6, "readAttributes(...)");     // Catch: Throwable -> L4
        return b.a(r6);
    L4:
        return null;
    }
}
