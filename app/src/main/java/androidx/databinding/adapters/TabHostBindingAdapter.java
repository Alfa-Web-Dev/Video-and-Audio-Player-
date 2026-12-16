package androidx.databinding.adapters;

import android.widget.TabHost;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class TabHostBindingAdapter {
    public TabHostBindingAdapter() {
    }

    @InverseBindingAdapter(attribute = "android:currentTab")
    public static int getCurrentTab(TabHost r3) {
        return r3.getCurrentTab();
    }

    @InverseBindingAdapter(attribute = "android:currentTab")
    public static String getCurrentTabTag(TabHost r3) {
        return r3.getCurrentTabTag();
    }

    @BindingAdapter({"android:currentTab"})
    public static void setCurrentTab(TabHost r3, int r4) {
        if (r3.getCurrentTab() == r4) goto L6;
        r3.setCurrentTab(r4);
        return;
    }

    @BindingAdapter({"android:currentTab"})
    public static void setCurrentTabTag(TabHost r3, String r4) {
        String r5 = r3.getCurrentTabTag();
        if (r5 != null) goto L5;
    L6:
        if (r5 != null) goto L10;
        if (r4 == null) goto L11;
    L8:
        r3.setCurrentTabByTag(r4);
        return;
    L11:
        return;
    L10:
        return;
    L5:
        if (r5.equals(r4) == false) goto L8;
        goto L6
    }

    @BindingAdapter(requireAll = false, value = {"android:onTabChanged", "android:currentTabAttrChanged"})
    public static void setListeners(TabHost r3, final TabHost.OnTabChangeListener r4, final InverseBindingListener r5) {
        if (r5 != null) goto L5;
        r3.setOnTabChangedListener(r4);
        return;
    L5:
        r3.setOnTabChangedListener(new AnonymousClass1(r4, r5));
    }
}
