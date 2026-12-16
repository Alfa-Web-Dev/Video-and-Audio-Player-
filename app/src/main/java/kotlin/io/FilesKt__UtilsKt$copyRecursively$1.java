package kotlin.io;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class FilesKt__UtilsKt$copyRecursively$1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FilesKt__UtilsKt$copyRecursively$1 f86472a = null;

    static {
        f86472a = new FilesKt__UtilsKt$copyRecursively$1();
    }

    FilesKt__UtilsKt$copyRecursively$1() {
    }

    public final Void a(File r3, IOException r4) {
        Intrinsics.h(r3, "<unused var>");
        Intrinsics.h(r4, "exception");
        throw r4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        return a((File) r3, (IOException) r4);
    }
}
