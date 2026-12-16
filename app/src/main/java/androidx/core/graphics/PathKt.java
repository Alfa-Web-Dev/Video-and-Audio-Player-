package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Path;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f\u001a\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f\u001a\u0015\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u000b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f¨\u0006\f"}, d2 = {"and", "Landroid/graphics/Path;", "p", "flatten", "", "Landroidx/core/graphics/PathSegment;", "error", "", "minus", "or", "plus", "xor", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"ClassVerificationFailure"})
@SourceDebugExtension
public final class PathKt {
    @NotNull
    public static final Path and(@NotNull Path r3, @NotNull Path r4) {
        Path r5 = new Path();
        r5.op(r3, r4, Path.Op.INTERSECT);
        return r5;
    }

    @RequiresApi(26)
    @NotNull
    public static final Iterable<PathSegment> flatten(@NotNull Path r3, float r4) {
        return PathUtils.flatten(r3, r4);
    }

    public static /* synthetic */ Iterable flatten$default(Path r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = 0.5f;
    L6:
        return flatten(r3, r4);
    }

    @NotNull
    public static final Path minus(@NotNull Path r3, @NotNull Path r4) {
        Path r5 = new Path(r3);
        r5.op(r4, Path.Op.DIFFERENCE);
        return r5;
    }

    @NotNull
    public static final Path or(@NotNull Path r3, @NotNull Path r4) {
        Path r5 = new Path(r3);
        r5.op(r4, Path.Op.UNION);
        return r5;
    }

    @NotNull
    public static final Path plus(@NotNull Path r3, @NotNull Path r4) {
        Path r5 = new Path(r3);
        r5.op(r4, Path.Op.UNION);
        return r5;
    }

    @NotNull
    public static final Path xor(@NotNull Path r3, @NotNull Path r4) {
        Path r5 = new Path(r3);
        r5.op(r4, Path.Op.XOR);
        return r5;
    }
}
