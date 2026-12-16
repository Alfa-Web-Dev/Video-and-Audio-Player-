package androidx.core.util;

import android.util.SparseLongArray;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\b\u001a\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\b\u001aE\u0010\f\u001a\u00020\r*\u00020\u000226\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u000fH\u0086\b\u001a\u001d\u0010\u0012\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u000bH\u0086\b\u001a#\u0010\u0014\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0086\b\u001a\r\u0010\u0016\u001a\u00020\u0006*\u00020\u0002H\u0086\b\u001a\r\u0010\u0017\u001a\u00020\u0006*\u00020\u0002H\u0086\b\u001a\n\u0010\u0018\u001a\u00020\u0019*\u00020\u0002\u001a\u0015\u0010\u001a\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0086\u0002\u001a\u0012\u0010\u001c\u001a\u00020\r*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002\u001a\u001a\u0010\u001d\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b\u001a\u001d\u0010\u001e\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0086\n\u001a\n\u0010\u001f\u001a\u00020 *\u00020\u0002\"\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006!"}, d2 = {"size", "", "Landroid/util/SparseLongArray;", "getSize", "(Landroid/util/SparseLongArray;)I", "contains", "", "key", "containsKey", "containsValue", "value", "", "forEach", "", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "getOrDefault", "defaultValue", "getOrElse", "Lkotlin/Function0;", "isEmpty", "isNotEmpty", "keyIterator", "Lkotlin/collections/IntIterator;", "plus", "other", "putAll", "remove", "set", "valueIterator", "Lkotlin/collections/LongIterator;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class SparseLongArrayKt {
    public static final boolean contains(@NotNull SparseLongArray r3, int r4) {
        if (r3.indexOfKey(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean containsKey(@NotNull SparseLongArray r3, int r4) {
        if (r3.indexOfKey(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean containsValue(@NotNull SparseLongArray r3, long r4) {
        if (r3.indexOfValue(r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void forEach(@NotNull SparseLongArray r5, @NotNull Function2<? super Integer, ? super Long, Unit> r6) {
        int r3 = r5.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r6.invoke(Integer.valueOf(r5.keyAt(r4)), Long.valueOf(r5.valueAt(r4)));
        r4 = r4 + 1;
        goto L3
    }

    public static final long getOrDefault(@NotNull SparseLongArray r3, int r4, long r5) {
        return r3.get(r4, r5);
    }

    public static final long getOrElse(@NotNull SparseLongArray r3, int r4, @NotNull Function0<Long> r5) {
        int r6 = r3.indexOfKey(r4);
        if (r6 < 0) goto L7;
        return r3.valueAt(r6);
    L7:
        return ((Number) r5.invoke()).longValue();
    }

    public static final int getSize(@NotNull SparseLongArray r3) {
        return r3.size();
    }

    public static final boolean isEmpty(@NotNull SparseLongArray r3) {
        if (r3.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean isNotEmpty(@NotNull SparseLongArray r3) {
        if (r3.size() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @NotNull
    public static final IntIterator keyIterator(@NotNull final SparseLongArray r3) {
        return new AnonymousClass1(r3);
    }

    @NotNull
    public static final SparseLongArray plus(@NotNull SparseLongArray r3, @NotNull SparseLongArray r4) {
        SparseLongArray r5 = new SparseLongArray(r3.size() + r4.size());
        putAll(r5, r3);
        putAll(r5, r4);
        return r5;
    }

    public static final void putAll(@NotNull SparseLongArray r5, @NotNull SparseLongArray r6) {
        int r3 = r6.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5.put(r6.keyAt(r4), r6.valueAt(r4));
        r4 = r4 + 1;
        goto L3
    }

    public static final boolean remove(@NotNull SparseLongArray r3, int r4, long r5) {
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

    public static final void set(@NotNull SparseLongArray r3, int r4, long r5) {
        r3.put(r4, r5);
    }

    @NotNull
    public static final LongIterator valueIterator(@NotNull final SparseLongArray r3) {
        return new C04741(r3);
    }
}
