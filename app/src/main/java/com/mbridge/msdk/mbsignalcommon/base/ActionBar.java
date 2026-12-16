package com.mbridge.msdk.mbsignalcommon.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes5.dex */
public class ActionBar extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f54858a;

    public interface a {
        View a();

        void a(View r3, WebView r4);
    }

    public ActionBar(Context r3) {
        super(r3);
    }

    private View a(a r5) {
        View r3 = r5.a();
        if (r3 == null) goto L6;
        View r4 = newActionItem();
        ((ViewGroup) ((ViewGroup) r4).getChildAt(0)).addView(r3);
        r3.setTag(r5);
        r3.setOnClickListener(this);
        return r4;
    L6:
        return null;
    }

    public void addAction(a r3) {
        addAction(r3, getChildCount());
    }

    public int getActionCount() {
        return getChildCount();
    }

    public WebView getWebView() {
        return this.f54858a;
    }

    public View newActionItem() {
        Context r3 = getContext();
        LinearLayout r4 = new LinearLayout(r3);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -1);
        r5.weight = 1.0f;
        r4.setLayoutParams(r5);
        View r6 = new FrameLayout(r3);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, -1);
        r7.gravity = 17;
        r6.setLayoutParams(r7);
        r4.addView(r6);
        return r4;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        Object r4 = r3.getTag();
        if ((r4 instanceof a) == false) goto L6;
        ((a) r4).a(r3, this.f54858a);
        return;
    }

    public boolean removeAction(a r7) {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L13;
        View r5 = getChildAt(r4);
        if (r5 == null) goto L12;
        Object r6 = r5.getTag();
        if ((r6 instanceof a) == false) goto L12;
        if (r6.equals(r7) == false) goto L12;
        removeView(r5);
        return true;
    L12:
        r4 = r4 + 1;
        goto L3
    L13:
        return false;
    }

    public void removeActionAt(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= getChildCount()) goto L8;
        removeViewAt(r3);
        return;
    }

    public void removeAllActions() {
        removeAllViews();
    }

    public void setWebView(WebView r3) {
        this.f54858a = r3;
    }

    public ActionBar(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    public void addAction(a r3, int r4) {
        addView(a(r3), r4);
    }
}
