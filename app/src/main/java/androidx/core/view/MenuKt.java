package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u0003\u001a\u0015\u0010\n\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0086\u0002\u001a0\u0010\r\u001a\u00020\u000e*\u00020\u00032!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000e0\u0010H\u0086\b\u001aE\u0010\u0013\u001a\u00020\u000e*\u00020\u000326\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000e0\u0014H\u0086\b\u001a\u0015\u0010\u0016\u001a\u00020\u0002*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H\u0086\n\u001a\r\u0010\u0017\u001a\u00020\u000b*\u00020\u0003H\u0086\b\u001a\r\u0010\u0018\u001a\u00020\u000b*\u00020\u0003H\u0086\b\u001a\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a*\u00020\u0003H\u0086\u0002\u001a\u0015\u0010\u001b\u001a\u00020\u000e*\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0086\n\u001a\u0015\u0010\u001c\u001a\u00020\u000e*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H\u0086\b\"\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0006\u001a\u00020\u0007*\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, d2 = {"children", "Lkotlin/sequences/Sequence;", "Landroid/view/MenuItem;", "Landroid/view/Menu;", "getChildren", "(Landroid/view/Menu;)Lkotlin/sequences/Sequence;", "size", "", "getSize", "(Landroid/view/Menu;)I", "contains", "", "item", "forEach", "", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "forEachIndexed", "Lkotlin/Function2;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "get", "isEmpty", "isNotEmpty", "iterator", "", "minusAssign", "removeItemAt", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class MenuKt {

    /* JADX INFO: renamed from: androidx.core.view.MenuKt$iterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0005\u001a\u00020\u0006H\u0096\u0002J\t\u0010\u0007\u001a\u00020\u0002H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"androidx/core/view/MenuKt$iterator$1", "", "Landroid/view/MenuItem;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "hasNext", "", "next", "remove", "", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class AnonymousClass1 implements Iterator<MenuItem>, KMutableIterator {
        final /* synthetic */ Menu $this_iterator;
        private int index;

        AnonymousClass1(Menu r3) {
            this.$this_iterator = r3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.index >= this.$this_iterator.size()) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ MenuItem next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Menu r3 = this.$this_iterator;
            int r4 = this.index - 1;
            this.index = r4;
            MenuItem r5 = r3.getItem(r4);
            if (r5 == null) goto L5;
            r3.removeItem(r5.getItemId());
            Unit r6 = Unit.f86163a;
        L6:
            if (r6 == null) goto L9;
            return;
        L9:
            throw new IndexOutOfBoundsException();
        L5:
            r6 = null;
            goto L6
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MenuItem next() {
            Menu r3 = this.$this_iterator;
            int r4 = this.index;
            this.index = r4 + 1;
            MenuItem r5 = r3.getItem(r4);
            if (r5 == null) goto L6;
            return r5;
        L6:
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(@NotNull Menu r4, @NotNull MenuItem r5) {
        int r3 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (Intrinsics.c(r4.getItem(r6), r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static final void forEach(@NotNull Menu r3, @NotNull Function1<? super MenuItem, Unit> r4) {
        int r5 = r3.size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r4.invoke(r3.getItem(r6));
        r6 = r6 + 1;
        goto L3
    }

    public static final void forEachIndexed(@NotNull Menu r4, @NotNull Function2<? super Integer, ? super MenuItem, Unit> r5) {
        int r3 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5.invoke(Integer.valueOf(r6), r4.getItem(r6));
        r6 = r6 + 1;
        goto L3
    }

    @NotNull
    public static final MenuItem get(@NotNull Menu r3, int r4) {
        return r3.getItem(r4);
    }

    @NotNull
    public static final Sequence<MenuItem> getChildren(@NotNull final Menu r3) {
        return new MenuKt$children$1(r3);
    }

    public static final int getSize(@NotNull Menu r3) {
        return r3.size();
    }

    public static final boolean isEmpty(@NotNull Menu r3) {
        if (r3.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean isNotEmpty(@NotNull Menu r3) {
        if (r3.size() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @NotNull
    public static final Iterator<MenuItem> iterator(@NotNull Menu r3) {
        return new AnonymousClass1(r3);
    }

    public static final void minusAssign(@NotNull Menu r3, @NotNull MenuItem r4) {
        r3.removeItem(r4.getItemId());
    }

    public static final void removeItemAt(@NotNull Menu r3, int r4) {
        MenuItem r5 = r3.getItem(r4);
        if (r5 == null) goto L5;
        r3.removeItem(r5.getItemId());
        Unit r6 = Unit.f86163a;
    L6:
        if (r6 == null) goto L9;
        return;
    L9:
        throw new IndexOutOfBoundsException();
    L5:
        r6 = null;
        goto L6
    }
}
