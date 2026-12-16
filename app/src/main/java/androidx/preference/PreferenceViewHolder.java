package androidx.preference;

import android.util.SparseArray;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class PreferenceViewHolder extends RecyclerView.ViewHolder {
    private final SparseArray<View> mCachedViews;
    private boolean mDividerAllowedAbove;
    private boolean mDividerAllowedBelow;

    PreferenceViewHolder(View r4) {
        super(r4);
        SparseArray<View> r3 = new SparseArray(4);
        this.mCachedViews = r3;
        r3.put(android.R.id.title, r4.findViewById(android.R.id.title));
        r3.put(android.R.id.summary, r4.findViewById(android.R.id.summary));
        r3.put(android.R.id.icon, r4.findViewById(android.R.id.icon));
        int r5 = R.id.icon_frame;
        r3.put(r5, r4.findViewById(r5));
        r3.put(16908350, r4.findViewById(16908350));
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public static PreferenceViewHolder createInstanceForTests(View r3) {
        return new PreferenceViewHolder(r3);
    }

    public View findViewById(@IdRes int r3) {
        View r4 = this.mCachedViews.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        View r5 = this.itemView.findViewById(r3);
        if (r5 == null) goto L8;
        this.mCachedViews.put(r3, r5);
    L8:
        return r5;
    }

    public boolean isDividerAllowedAbove() {
        return this.mDividerAllowedAbove;
    }

    public boolean isDividerAllowedBelow() {
        return this.mDividerAllowedBelow;
    }

    public void setDividerAllowedAbove(boolean r3) {
        this.mDividerAllowedAbove = r3;
    }

    public void setDividerAllowedBelow(boolean r3) {
        this.mDividerAllowedBelow = r3;
    }
}
