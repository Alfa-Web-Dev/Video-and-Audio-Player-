package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\r"}, d2 = {"Landroidx/core/os/PersistableBundleApi21ImplKt;", "", "()V", "createPersistableBundle", "Landroid/os/PersistableBundle;", "capacity", "", "putValue", "", "persistableBundle", "key", "", "value", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PersistableBundleApi21ImplKt {

    @NotNull
    public static final PersistableBundleApi21ImplKt INSTANCE = null;

    static {
        INSTANCE = new PersistableBundleApi21ImplKt();
    }

    private PersistableBundleApi21ImplKt() {
    }

    @JvmStatic
    @NotNull
    public static final PersistableBundle createPersistableBundle(int r3) {
        return new PersistableBundle(r3);
    }

    @JvmStatic
    public static final void putValue(@NotNull PersistableBundle r4, @Nullable String r5, @Nullable Object r6) {
        if (r6 != null) goto L6;
        r4.putString(r5, null);
        return;
    L6:
        if ((r6 instanceof Boolean) == false) goto L10;
        PersistableBundleApi22ImplKt.putBoolean(r4, r5, ((Boolean) r6).booleanValue());
        return;
    L10:
        if ((r6 instanceof Double) == false) goto L14;
        r4.putDouble(r5, ((Number) r6).doubleValue());
        return;
    L14:
        if ((r6 instanceof Integer) == false) goto L18;
        r4.putInt(r5, ((Number) r6).intValue());
        return;
    L18:
        if ((r6 instanceof Long) == false) goto L22;
        r4.putLong(r5, ((Number) r6).longValue());
        return;
    L22:
        if ((r6 instanceof String) == false) goto L26;
        r4.putString(r5, (String) r6);
        return;
    L26:
        if ((r6 instanceof PersistableBundle) == false) goto L30;
        r4.putPersistableBundle(r5, (PersistableBundle) r6);
        return;
    L30:
        if ((r6 instanceof boolean[]) == false) goto L34;
        PersistableBundleApi22ImplKt.putBooleanArray(r4, r5, (boolean[]) r6);
        return;
    L34:
        if ((r6 instanceof double[]) == false) goto L38;
        r4.putDoubleArray(r5, (double[]) r6);
        return;
    L38:
        if ((r6 instanceof int[]) == false) goto L42;
        r4.putIntArray(r5, (int[]) r6);
        return;
    L42:
        if ((r6 instanceof long[]) == false) goto L46;
        r4.putLongArray(r5, (long[]) r6);
        return;
    L46:
        if ((r6 instanceof Object[]) == false) goto L54;
        Class<?> r3 = r6.getClass().getComponentType();
        Intrinsics.e(r3);
        if (String.class.isAssignableFrom(r3) == false) goto L52;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        r4.putStringArray(r5, (String[]) r6);
        return;
    L52:
        throw new IllegalArgumentException("Unsupported value array type " + r3.getCanonicalName() + " for key \"" + r5 + TokenParser.DQUOTE);
    L54:
        throw new IllegalArgumentException("Unsupported value type " + r6.getClass().getCanonicalName() + " for key \"" + r5 + TokenParser.DQUOTE);
    }
}
