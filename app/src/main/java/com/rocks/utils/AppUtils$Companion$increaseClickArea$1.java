package com.rocks.utils;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/rocks/utils/AppUtils$Companion$increaseClickArea$1", "Ljava/lang/Runnable;", "", "run", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppUtils$Companion$increaseClickArea$1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f76740a;

    @Override // java.lang.Runnable
    public void run() {
        Rect r3 = new Rect();
        View r4 = this.f76740a;
        r4.getHitRect(r3);
        r3.top -= 600;
        r3.bottom += 600;
        r3.left -= 600;
        r3.right += 600;
        TouchDelegate r5 = new TouchDelegate(r3, r4);
        if (View.class.isInstance(r4.getParent()) == false) goto L6;
        Object r6 = r4.getParent();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.View");
        ((View) r6).setTouchDelegate(r5);
        return;
    }
}
