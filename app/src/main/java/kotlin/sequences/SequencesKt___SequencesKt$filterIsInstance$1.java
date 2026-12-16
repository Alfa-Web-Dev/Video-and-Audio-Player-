package kotlin.sequences;

import androidx.media3.muxer.WebmConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class SequencesKt___SequencesKt$filterIsInstance$1 implements Function1<Object, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SequencesKt___SequencesKt$filterIsInstance$1 f90732a = null;

    static {
        f90732a = new SequencesKt___SequencesKt$filterIsInstance$1();
    }

    public SequencesKt___SequencesKt$filterIsInstance$1() {
    }

    public final Boolean a(Object r3) {
        Intrinsics.n(3, "R");
        return Boolean.valueOf(Objects.nonNull(r3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a(r3);
    }
}
