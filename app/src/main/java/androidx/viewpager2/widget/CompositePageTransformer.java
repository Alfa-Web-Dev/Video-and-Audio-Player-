package androidx.viewpager2.widget;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CompositePageTransformer implements ViewPager2.PageTransformer {
    private final List<ViewPager2.PageTransformer> mTransformers;

    public CompositePageTransformer() {
        this.mTransformers = new ArrayList();
    }

    public void addTransformer(@NonNull ViewPager2.PageTransformer r3) {
        this.mTransformers.add(r3);
    }

    public void removeTransformer(@NonNull ViewPager2.PageTransformer r3) {
        this.mTransformers.remove(r3);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(@NonNull View r3, float r4) {
        Iterator<ViewPager2.PageTransformer> r5 = this.mTransformers.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().transformPage(r3, r4);
        goto L4
    }
}
