package androidx.core.util;

import android.util.SparseIntArray;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\b\u001a\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0001H\u0086\b\u001aE\u0010\u000b\u001a\u00020\f*\u00020\u000226\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\f0\u000eH\u0086\b\u001a\u001d\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0086\b\u001a#\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0086\b\u001a\r\u0010\u0015\u001a\u00020\u0006*\u00020\u0002H\u0086\b\u001a\r\u0010\u0016\u001a\u00020\u0006*\u00020\u0002H\u0086\b\u001a\n\u0010\u0017\u001a\u00020\u0018*\u00020\u0002\u001a\u0015\u0010\u0019\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0086\u0002\u001a\u0012\u0010\u001b\u001a\u00020\f*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002\u001a\u001a\u0010\u001c\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001\u001a\u001d\u0010\u001d\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0086\n\u001a\n\u0010\u001e\u001a\u00020\u0018*\u00020\u0002\"\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u001f"}, d2 = {"size", "", "Landroid/util/SparseIntArray;", "getSize", "(Landroid/util/SparseIntArray;)I", "contains", "", "key", "containsKey", "containsValue", "value", "forEach", "", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "getOrDefault", "defaultValue", "getOrElse", "Lkotlin/Function0;", "isEmpty", "isNotEmpty", "keyIterator", "Lkotlin/collections/IntIterator;", "plus", "other", "putAll", "remove", "set", "valueIterator", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class SparseIntArrayKt {
    public static final boolean contains(@NotNull SparseIntArray r3, int r4) {
        if (r3.indexOfKey(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean containsKey(@NotNull SparseIntArray r3, int r4) {
        if (r3.indexOfKey(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean containsValue(@NotNull SparseIntArray r3, int r4) {
        if (r3.indexOfValue(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void forEach(@NotNull SparseIntArray r4, @NotNull Function2<? super Integer, ? super Integer, Unit> r5) {
        int r3 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5.invoke(Integer.valueOf(r4.keyAt(r6)), Integer.valueOf(r4.valueAt(r6)));
        r6 = r6 + 1;
        goto L3
    }

    public static final int getOrDefault(@NotNull SparseIntArray r3, int r4, int r5) {
        return r3.get(r4, r5);
    }

    public static final int getOrElse(@NotNull SparseIntArray r3, int r4, @NotNull Function0<Integer> r5) {
        int r6 = r3.indexOfKey(r4);
        if (r6 < 0) goto L7;
        return r3.valueAt(r6);
    L7:
        return ((Number) r5.invoke()).intValue();
    }

    public static final int getSize(@NotNull SparseIntArray r3) {
        return r3.size();
    }

    public static final boolean isEmpty(@NotNull SparseIntArray r3) {
        if (r3.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean isNotEmpty(@NotNull SparseIntArray r3) {
        if (r3.size() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @NotNull
    public static final IntIterator keyIterator(@NotNull final SparseIntArray r3) {
        return new AnonymousClass1(r3);
    }

    @NotNull
    public static final SparseIntArray plus(@NotNull SparseIntArray r3, @NotNull SparseIntArray r4) {
        SparseIntArray r5 = new SparseIntArray(r3.size() + r4.size());
        putAll(r5, r3);
        putAll(r5, r4);
        return r5;
    }

    public static final void putAll(@NotNull SparseIntArray r4, @NotNull SparseIntArray r5) {
        int r3 = r5.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4.put(r5.keyAt(r6), r5.valueAt(r6));
        r6 = r6 + 1;
        goto L3
    }

    public static final boolean remove(@NotNull SparseIntArray r3, int r4, int r5) {
        int r6 = r3.indexOfKey(r4);
        if (r6 >= 0) goto L5;
        return false;
    L5:
        if (r5 != r3.valueAt(r6)) goto L10;
        r3.removeAt(r6);
        return true;
    L10:
        return false;
    }

    public static final void set(@NotNull SparseIntArray r3, int r4, int r5) {
        r3.put(r4, r5);
    }

    @NotNull
    public static final IntIterator valueIterator(@NotNull final SparseIntArray r3) {
        return new C04731(r3);
    }
}
