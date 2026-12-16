package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
class NavItemSelectedListener implements AdapterView.OnItemSelectedListener {
    private final ActionBar.OnNavigationListener mListener;

    public NavItemSelectedListener(ActionBar.OnNavigationListener r3) {
        this.mListener = r3;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> r3, View r4, int r5, long r6) {
        ActionBar.OnNavigationListener r7 = this.mListener;
        if (r7 == null) goto L6;
        r7.onNavigationItemSelected(r5, r6);
        return;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> r3) {
    }
}
