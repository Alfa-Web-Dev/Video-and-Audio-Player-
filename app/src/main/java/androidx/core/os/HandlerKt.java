package androidx.core.os;

import android.os.Handler;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\b\u001a1\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\b¨\u0006\f"}, d2 = {"postAtTime", "Ljava/lang/Runnable;", "Landroid/os/Handler;", "uptimeMillis", "", BidResponsed.KEY_TOKEN, "", "action", "Lkotlin/Function0;", "", "postDelayed", "delayInMillis", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HandlerKt {
    @NotNull
    public static final Runnable postAtTime(@NotNull Handler r3, long r4, @Nullable Object r5, @NotNull Function0<Unit> r6) {
        HandlerKt$postAtTime$runnable$1 r7 = new HandlerKt$postAtTime$runnable$1(r6);
        r3.postAtTime(r7, r5, r4);
        return r7;
    }

    public static /* synthetic */ Runnable postAtTime$default(Handler r3, long r4, Object r5, Function0 r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L5;
        r5 = null;
    L5:
        HandlerKt$postAtTime$runnable$1 r9 = new HandlerKt$postAtTime$runnable$1(r6);
        r3.postAtTime(r9, r5, r4);
        return r9;
    }

    @NotNull
    public static final Runnable postDelayed(@NotNull Handler r3, long r4, @Nullable Object r5, @NotNull Function0<Unit> r6) {
        HandlerKt$postDelayed$runnable$1 r7 = new HandlerKt$postDelayed$runnable$1(r6);
        if (r5 != null) goto L6;
        r3.postDelayed(r7, r4);
        return r7;
    L6:
        HandlerCompat.postDelayed(r3, r7, r5, r4);
        return r7;
    }

    public static /* synthetic */ Runnable postDelayed$default(Handler r3, long r4, Object r5, Function0 r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L5;
        r5 = null;
    L5:
        HandlerKt$postDelayed$runnable$1 r9 = new HandlerKt$postDelayed$runnable$1(r6);
        if (r5 != null) goto L9;
        r3.postDelayed(r9, r4);
        return r9;
    L9:
        HandlerCompat.postDelayed(r3, r9, r5, r4);
        return r9;
    }
}
