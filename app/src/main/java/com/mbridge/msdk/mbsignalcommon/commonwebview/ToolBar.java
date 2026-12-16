package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.v0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ToolBar extends LinearLayout {
    public static final String BACKWARD = "backward";
    public static final String EXITS = "exits";
    public static final String FORWARD = "forward";
    public static final String OPEN_BY_BROWSER = "open_by_browser";
    public static final String REFRESH = "refresh";
    public String title;
    public TextView titleView;

    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static int f54917b = 40;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54918a;

        static {
        }

        public a() {
        }

        public void a(int r3) {
            this.f54918a = r3;
        }

        public void b(int r3) {
            f54917b = r3;
        }

        public int a() {
            return f54917b;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f54919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f54920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f54921c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View.OnClickListener f54922d;

        public b(String r3) {
            this.f54921c = true;
            this.f54919a = r3;
        }

        public b a(View.OnClickListener r3) {
            this.f54922d = r3;
            return this;
        }

        public b a(String r3) {
            this.f54920b = r3;
            return this;
        }

        public b a(boolean r3) {
            this.f54921c = r3;
            return this;
        }
    }

    public ToolBar(Context r3) {
        super(r3);
        c();
    }

    private void a(a r9, List<b> r10) {
        setOrientation(0);
        int r3 = v0.a(getContext(), 10.0f);     // Catch: Exception -> L13
        setPadding(0, r3, v0.a(getContext(), 20.0f), r3);     // Catch: Exception -> L13
    L17:
        Iterator<b> r11 = r10.iterator();     // Catch: Exception -> L14
    L5:
        if (r11.hasNext() == false) goto L22;
        b r4 = r11.next();     // Catch: Exception -> L14
        ImageView r5 = (ImageView) b();     // Catch: Exception -> L14
        r5.setTag(r4.f54919a);     // Catch: Exception -> L14
        r5.setImageDrawable(getResources().getDrawable(getResources().getIdentifier(r4.f54920b, "drawable", c.n().i())));     // Catch: Exception -> L14
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(r9.a(), -1);     // Catch: Exception -> L14
        r6.setMargins(32, 0, 32, 0);     // Catch: Exception -> L14
        r5.setLayoutParams(r6);     // Catch: Exception -> L14
        r5.setOnClickListener(r4.f54922d);     // Catch: Exception -> L14
        if (r4.f54921c == true) goto L10;
        r5.setVisibility(8);     // Catch: Exception -> L14
    L10:
        addView(r5);     // Catch: Exception -> L14
        goto L5
    L22:
        return;
    }

    private View b() {
        ImageView r3 = new ImageView(getContext());
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -1);
        r4.weight = 1.0f;
        r3.setLayoutParams(r4);
        r3.setClickable(true);
        return r3;
    }

    private void c() {
        setOrientation(0);
        int r3 = v0.a(getContext(), 10.0f);     // Catch: Exception -> L10
        setPadding(0, r3, 0, r3);     // Catch: Exception -> L10
    L18:
        ImageView r4 = (ImageView) b();     // Catch: Exception -> L11
        r4.setTag(BACKWARD);     // Catch: Exception -> L11
        r4.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_backward", "drawable", c.n().i())));     // Catch: Exception -> L11
        addView(r4);     // Catch: Exception -> L11
    L22:
        ImageView r5 = (ImageView) b();     // Catch: Exception -> L12
        r5.setTag(FORWARD);     // Catch: Exception -> L12
        r5.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_forward", "drawable", c.n().i())));     // Catch: Exception -> L12
        addView(r5);     // Catch: Exception -> L12
    L24:
        ImageView r6 = (ImageView) b();     // Catch: Exception -> L13
        r6.setTag(REFRESH);     // Catch: Exception -> L13
        r6.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_refresh", "drawable", c.n().i())));     // Catch: Exception -> L13
        addView(r6);     // Catch: Exception -> L13
    L16:
        ImageView r7 = (ImageView) b();     // Catch: Exception -> L14
        r7.setTag(OPEN_BY_BROWSER);     // Catch: Exception -> L14
        r7.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_browser", "drawable", c.n().i())));     // Catch: Exception -> L14
        addView(r7);     // Catch: Exception -> L14
    L20:
        ImageView r8 = (ImageView) b();     // Catch: Exception -> L15
        r8.setTag(EXITS);     // Catch: Exception -> L15
        r8.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_exits", "drawable", c.n().i())));     // Catch: Exception -> L15
        addView(r8);     // Catch: Exception -> L15
        return;
    }

    public View getItem(String r3) {
        return findViewWithTag(r3);
    }

    public void hideTitle() {
        TextView r3 = this.titleView;
        if (r3 == null) goto L6;
        r3.setText("");
        return;
    }

    public void setButtonIcon(String r5, String r6) {
        ((ImageView) findViewWithTag(r5)).setImageDrawable(getResources().getDrawable(getResources().getIdentifier(r6, "drawable", c.n().i())));
    }

    public void setOnItemClickListener(View.OnClickListener r4) {
        int r3 = getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        getChildAt(r5).setOnClickListener(r4);
        r5 = r5 + 1;
        goto L3
    }

    public void setTitle(String r5, int r6) {
        this.title = r5;
        if (this.titleView != null) goto L5;
        TextView r3 = (TextView) a();
        this.titleView = r3;
        r3.setPadding(64, 0, 10, 0);
        this.titleView.setTextColor(r6);
        addView(this.titleView, 0);
    L5:
        this.titleView.setText(r5);
    }

    public void showTitle() {
        TextView r3 = this.titleView;
        if (r3 == null) goto L6;
        r3.setText(this.title);
        return;
    }

    public ToolBar(Context r3, AttributeSet r4) {
        super(r3, r4);
        c();
    }

    public ToolBar(Context r3, List<b> r4) {
        super(r3);
        a(r4);
    }

    public ToolBar(Context r3, AttributeSet r4, List<b> r5) {
        super(r3, r4);
        a(r5);
    }

    public void setTitle(String r3) {
        setTitle(r3, ViewCompat.MEASURED_STATE_MASK);
    }

    public ToolBar(Context r3, a r4, List<b> r5) {
        super(r3);
        a(r4, r5);
    }

    public ToolBar(Context r3, AttributeSet r4, a r5, List<b> r6) {
        super(r3, r4);
        a(r5, r6);
    }

    private void a(List<b> r8) {
        setOrientation(0);
        int r3 = v0.a(getContext(), 10.0f);     // Catch: Exception -> L13
        setPadding(0, r3, 0, r3);     // Catch: Exception -> L13
    L15:
        Iterator<b> r9 = r8.iterator();     // Catch: Exception -> L14
    L5:
        if (r9.hasNext() == false) goto L22;
        b r4 = r9.next();     // Catch: Exception -> L14
        ImageView r5 = (ImageView) b();     // Catch: Exception -> L14
        r5.setTag(r4.f54919a);     // Catch: Exception -> L14
        r5.setImageDrawable(getResources().getDrawable(getResources().getIdentifier(r4.f54920b, "drawable", c.n().i())));     // Catch: Exception -> L14
        r5.setOnClickListener(r4.f54922d);     // Catch: Exception -> L14
        if (r4.f54921c == true) goto L10;
        r5.setVisibility(8);     // Catch: Exception -> L14
    L10:
        addView(r5);     // Catch: Exception -> L14
        goto L5
    L22:
        return;
    }

    private View a() {
        TextView r3 = new TextView(getContext());
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -1);
        r4.weight = 1.0f;
        r3.setLayoutParams(r4);
        r3.setClickable(true);
        return r3;
    }
}
