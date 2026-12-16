package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class GhostViewHolder extends FrameLayout {
    private boolean mAttached;

    @NonNull
    private ViewGroup mParent;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static float getZ(View r3) {
            return r3.getZ();
        }
    }

    GhostViewHolder(ViewGroup r3) {
        super(r3.getContext());
        setClipChildren(false);
        this.mParent = r3;
        r3.setTag(R.id.ghost_view_holder, this);
        this.mParent.getOverlay().add(this);
        this.mAttached = true;
    }

    static GhostViewHolder getHolder(@NonNull ViewGroup r3) {
        return (GhostViewHolder) r3.getTag(R.id.ghost_view_holder);
    }

    private int getInsertIndex(ArrayList<View> r6) {
        ArrayList r3 = new ArrayList();
        int r4 = getChildCount() - 1;
        int r5 = 0;
    L3:
        if (r5 > r4) goto L9;
        int r7 = (r5 + r4) / 2;
        getParents(((GhostViewPort) getChildAt(r7)).mView, r3);
        if (isOnTop(r6, r3) == false) goto L7;
        r5 = r7 + 1;
    L8:
        r3.clear();
        goto L3
    L7:
        r4 = r7 - 1;
        goto L8
    L9:
        return r5;
    }

    private static void getParents(View r3, ArrayList<View> r4) {
        Object r5 = r3.getParent();
        if ((r5 instanceof ViewGroup) == false) goto L5;
        getParents((View) r5, r4);
    L5:
        r4.add(r3);
    }

    private static boolean isOnTop(ArrayList<View> r6, ArrayList<View> r7) {
        if (r6.isEmpty() == false) goto L5;
    L20:
        return true;
    L5:
        if (r7.isEmpty() == true) goto L20;
        if (r6.get(0) != r7.get(0)) goto L20;
        int r3 = Math.min(r6.size(), r7.size());
        int r4 = 1;
    L10:
        if (r4 >= r3) goto L17;
        View r5 = r6.get(r4);
        View r8 = r7.get(r4);
        if (r5 != r8) goto L14;
        r4 = r4 + 1;
        goto L10
    L14:
        return isOnTop(r5, r8);
    L17:
        if (r7.size() != r3) goto L19;
        return true;
    L19:
        return false;
    }

    void addGhostView(GhostViewPort r3) {
        ArrayList<View> r4 = new ArrayList();
        getParents(r3.mView, r4);
        int r5 = getInsertIndex(r4);
        if (r5 >= 0) goto L5;
    L9:
        addView(r3);
        return;
    L5:
        if (r5 >= getChildCount()) goto L9;
        addView(r3, r5);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r3) {
        if (this.mAttached == false) goto L7;
        super.onViewAdded(r3);
        return;
    L7:
        throw new IllegalStateException("This GhostViewHolder is detached!");
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View r4) {
        super.onViewRemoved(r4);
        if (getChildCount() != 1) goto L7;
        if (getChildAt(0) != r4) goto L7;
    L8:
        this.mParent.setTag(R.id.ghost_view_holder, null);
        this.mParent.getOverlay().remove(this);
        this.mAttached = false;
        return;
    L7:
        if (getChildCount() == 0) goto L8;
    }

    void popToOverlayTop() {
        if (this.mAttached == false) goto L7;
        this.mParent.getOverlay().remove(this);
        this.mParent.getOverlay().add(this);
        return;
    L7:
        throw new IllegalStateException("This GhostViewHolder is detached!");
    }

    private static boolean isOnTop(View r6, View r7) {
        ViewGroup r3 = (ViewGroup) r6.getParent();
        int r4 = r3.getChildCount();
        if (Api21Impl.getZ(r6) != Api21Impl.getZ(r7)) goto L5;
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L16;
        View r8 = r3.getChildAt(ViewGroupUtils.getChildDrawingOrder(r3, r5));
        if (r8 == r6) goto L12;
        if (r8 == r7) goto L14;
        r5 = r5 + 1;
        goto L9
    L14:
        return true;
    L12:
        return false;
    L16:
        return true;
    L5:
        if (Api21Impl.getZ(r6) <= Api21Impl.getZ(r7)) goto L7;
        return true;
    L7:
        return false;
    }
}
