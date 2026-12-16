package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActionBarPolicy {
    private Context mContext;

    private ActionBarPolicy(Context r3) {
        this.mContext = r3;
    }

    public static ActionBarPolicy get(Context r3) {
        return new ActionBarPolicy(r3);
    }

    public boolean enableHomeButtonByDefault() {
        if (this.mContext.getApplicationInfo().targetSdkVersion >= 14) goto L6;
        return true;
    L6:
        return false;
    }

    public int getEmbeddedMenuWidthLimit() {
        return this.mContext.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int getMaxActionButtons() {
        Configuration r3 = this.mContext.getResources().getConfiguration();
        int r4 = r3.screenWidthDp;
        int r5 = r3.screenHeightDp;
        if (r3.smallestScreenWidthDp > 600) goto L27;
        if (r4 <= 600) goto L6;
        return 5;
    L6:
        if (r4 <= 960) goto L8;
        if (r5 <= 720) goto L8;
        return 5;
    L8:
        if (r4 <= 720) goto L12;
        if (r5 <= 960) goto L12;
        return 5;
    L12:
        if (r4 < 500) goto L14;
        return 4;
    L14:
        if (r4 <= 640) goto L16;
        if (r5 <= 480) goto L16;
        return 4;
    L16:
        if (r4 <= 480) goto L20;
        if (r5 <= 640) goto L20;
        return 4;
    L20:
        if (r4 < 360) goto L23;
        return 3;
    L23:
        return 2;
    L27:
        return 5;
    }

    public int getStackedTabMaxWidth() {
        return this.mContext.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    public int getTabContainerHeight() {
        TypedArray r3 = this.mContext.obtainStyledAttributes(null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        int r4 = r3.getLayoutDimension(R.styleable.ActionBar_height, 0);
        Resources r5 = this.mContext.getResources();
        if (hasEmbeddedTabs() == true) goto L5;
        r4 = Math.min(r4, r5.getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height));
    L5:
        r3.recycle();
        return r4;
    }

    public boolean hasEmbeddedTabs() {
        return this.mContext.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs);
    }

    public boolean showsOverflowMenuButton() {
        return true;
    }
}
