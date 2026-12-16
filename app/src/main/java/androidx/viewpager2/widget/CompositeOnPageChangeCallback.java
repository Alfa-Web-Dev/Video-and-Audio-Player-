package androidx.viewpager2.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Px;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class CompositeOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {

    @NonNull
    private final List<ViewPager2.OnPageChangeCallback> mCallbacks;

    CompositeOnPageChangeCallback(int r3) {
        this.mCallbacks = new ArrayList(r3);
    }

    private void throwCallbackListModifiedWhileInUse(ConcurrentModificationException r3) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", r3);
    }

    void addOnPageChangeCallback(ViewPager2.OnPageChangeCallback r3) {
        this.mCallbacks.add(r3);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int r3) {
        Iterator<ViewPager2.OnPageChangeCallback> r4 = this.mCallbacks.iterator();     // Catch: ConcurrentModificationException -> L7
    L4:
        if (r4.hasNext() == false) goto L9;
        r4.next().onPageScrollStateChanged(r3);     // Catch: ConcurrentModificationException -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        throwCallbackListModifiedWhileInUse(e);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int r3, float r4, @Px int r5) {
        Iterator<ViewPager2.OnPageChangeCallback> r6 = this.mCallbacks.iterator();     // Catch: ConcurrentModificationException -> L7
    L4:
        if (r6.hasNext() == false) goto L9;
        r6.next().onPageScrolled(r3, r4, r5);     // Catch: ConcurrentModificationException -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        throwCallbackListModifiedWhileInUse(e);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int r3) {
        Iterator<ViewPager2.OnPageChangeCallback> r4 = this.mCallbacks.iterator();     // Catch: ConcurrentModificationException -> L7
    L4:
        if (r4.hasNext() == false) goto L9;
        r4.next().onPageSelected(r3);     // Catch: ConcurrentModificationException -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        throwCallbackListModifiedWhileInUse(e);
    }

    void removeOnPageChangeCallback(ViewPager2.OnPageChangeCallback r3) {
        this.mCallbacks.remove(r3);
    }
}
