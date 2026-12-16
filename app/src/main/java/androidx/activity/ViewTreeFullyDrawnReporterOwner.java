package androidx.activity;

import android.view.View;
import androidx.core.viewtree.ViewTree;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"findViewTreeFullyDrawnReporterOwner", "Landroidx/activity/FullyDrawnReporterOwner;", "Landroid/view/View;", "get", "setViewTreeFullyDrawnReporterOwner", "", "fullyDrawnReporterOwner", "set", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName
public final class ViewTreeFullyDrawnReporterOwner {
    @JvmName
    @Nullable
    public static final FullyDrawnReporterOwner get(@NotNull View r3) {
        Intrinsics.h(r3, "<this>");
    L4:
        if (r3 == null) goto L15;
        Object r4 = r3.getTag(R.id.report_drawn);
        if ((r4 instanceof FullyDrawnReporterOwner) == false) goto L8;
        FullyDrawnReporterOwner r5 = (FullyDrawnReporterOwner) r4;
    L9:
        if (r5 != null) goto L10;
        Object r6 = ViewTree.getParentOrViewTreeDisjointParent(r3);
        if ((r6 instanceof View) == true) goto L13;
        r3 = null;
        goto L4
    L13:
        r3 = (View) r6;
        goto L4
    L10:
        return r5;
    L8:
        r5 = null;
        goto L9
    L15:
        return null;
    }

    @JvmName
    public static final void set(@NotNull View r3, @NotNull FullyDrawnReporterOwner r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "fullyDrawnReporterOwner");
        r3.setTag(R.id.report_drawn, r4);
    }
}
