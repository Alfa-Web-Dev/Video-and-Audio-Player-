package androidx.core.view.accessibility;

import android.graphics.Region;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f0 {
    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo a(AccessibilityNodeInfo.TouchDelegateInfo r3, Region r4) {
        return r3.getTargetForRegion(r4);
    }
}
