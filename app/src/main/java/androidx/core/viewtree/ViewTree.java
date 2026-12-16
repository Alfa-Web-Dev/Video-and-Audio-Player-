package androidx.core.viewtree;

import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¨\u0006\u0006"}, d2 = {"getParentOrViewTreeDisjointParent", "Landroid/view/ViewParent;", "Landroid/view/View;", "setViewTreeDisjointParent", "", "parent", "core-viewtree_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName
public final class ViewTree {
    @Nullable
    public static final ViewParent getParentOrViewTreeDisjointParent(@NotNull View r3) {
        Intrinsics.h(r3, "<this>");
        ViewParent r4 = r3.getParent();
        if (r4 == null) goto L5;
        return r4;
    L5:
        Object r5 = r3.getTag(R.id.view_tree_disjoint_parent);
        if ((r5 instanceof ViewParent) == true) goto L8;
        return null;
    L8:
        return (ViewParent) r5;
    }

    public static final void setViewTreeDisjointParent(@NotNull View r3, @Nullable ViewParent r4) {
        Intrinsics.h(r3, "<this>");
        r3.setTag(R.id.view_tree_disjoint_parent, r4);
    }
}
