package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class zu3 implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dv3 f20227a;

    public zu3(dv3 r3) {
        this.f20227a = r3;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View r3, View r4) {
        if ((r4 instanceof ImageView) == false) goto L5;
        ImageView r5 = (ImageView) r4;
    L6:
        if (r5 == null) goto L9;
        this.f20227a.a(r5);
        return;
    L9:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View r3, View r4) {
    }
}
