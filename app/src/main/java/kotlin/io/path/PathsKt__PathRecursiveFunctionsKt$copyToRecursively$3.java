package kotlin.io.path;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3 implements Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3 f86577a = null;

    static {
        f86577a = new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3();
    }

    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3() {
    }

    public final Void a(Path r3, Path r4, Exception r5) {
        Intrinsics.h(r3, "<unused var>");
        Intrinsics.h(r4, "<unused var>");
        Intrinsics.h(r5, "exception");
        throw r5;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4, Object r5) {
        return a(a.a(r3), a.a(r4), (Exception) r5);
    }
}
