package okio.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokio/internal/ZipEntry;", "it", "", "a", "(Lokio/internal/ZipEntry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
final class ZipFilesKt$openZip$1 extends Lambda implements Function1<ZipEntry, Boolean> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ZipFilesKt$openZip$1 f97454i = null;

    static {
        f97454i = new ZipFilesKt$openZip$1();
    }

    ZipFilesKt$openZip$1() {
        super(1);
    }

    public final Boolean a(ZipEntry r3) {
        Intrinsics.h(r3, "it");
        return Boolean.TRUE;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((ZipEntry) r3);
    }
}
