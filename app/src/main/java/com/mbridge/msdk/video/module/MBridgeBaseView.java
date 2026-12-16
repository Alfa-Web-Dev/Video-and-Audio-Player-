package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.video.module.listener.a;
import com.mbridge.msdk.video.module.listener.impl.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MBridgeBaseView extends RelativeLayout {
    public static final String TAG = "MBridgeBaseView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f57683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CampaignEx f57684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected LayoutInflater f57685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f57686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f57687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected float f57688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float f57689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f57690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f57691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f57692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f57693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f57694l;
    public a notifyListener;

    public MBridgeBaseView(Context r3) {
        this(r3, null);
    }

    protected JSONObject a(int r5) {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L13
        r4.put(com.mbridge.msdk.foundation.same.a.f53764h, v0.b(c.n().d(), this.f57688f));     // Catch: JSONException -> L11
        r4.put(com.mbridge.msdk.foundation.same.a.f53765i, v0.b(c.n().d(), this.f57689g));     // Catch: JSONException -> L11
        r4.put(com.mbridge.msdk.foundation.same.a.f53769m, r5);     // Catch: JSONException -> L11
        this.f57686d = getContext().getResources().getConfiguration().orientation;     // Catch: Exception -> L7
    L9:
        r4.put(com.mbridge.msdk.foundation.same.a.f53767k, this.f57686d);     // Catch: JSONException -> L11
        r4.put(com.mbridge.msdk.foundation.same.a.f53768l, v0.d(getContext()));     // Catch: JSONException -> L11
        return r4;
    L7:
        e = move-exception;
        e.printStackTrace();     // Catch: JSONException -> L11
    L11:
        e = e;
        r3 = r4;
    L14:
        e.printStackTrace();
        return r3;
    L13:
        e = e;
        goto L14
    }

    protected String c() {
        return a(0).toString();
    }

    protected void d() {
    }

    public void defaultShow() {
        q0.a(TAG, "defaultShow");
    }

    public int filterFindViewId(boolean r3, String r4) {
        if (r3 == false) goto L6;
        return findDyID(r4);
    L6:
        return findID(r4);
    }

    public int findColor(String r3) {
        return i0.a(this.f57683a.getApplicationContext(), r3, "color");
    }

    public int findDrawable(String r3) {
        return i0.a(this.f57683a.getApplicationContext(), r3, "drawable");
    }

    public int findDyID(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return -1;
    L5:
        return r3.hashCode();
    }

    public int findID(String r3) {
        return i0.a(this.f57683a.getApplicationContext(), r3, "id");
    }

    public int findLayout(String r3) {
        return i0.a(this.f57683a.getApplicationContext(), r3, "layout");
    }

    public CampaignEx getCampaign() {
        return this.f57684b;
    }

    public LinearLayout.LayoutParams getParentLinearLayoutParams() {
        ViewGroup.LayoutParams r3 = getLayoutParams();
        if ((r3 instanceof LinearLayout.LayoutParams) == true) goto L5;
        return null;
    L5:
        return (LinearLayout.LayoutParams) r3;
    }

    public RelativeLayout.LayoutParams getParentRelativeLayoutParams() {
        ViewGroup.LayoutParams r3 = getLayoutParams();
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return null;
    L5:
        return (RelativeLayout.LayoutParams) r3;
    }

    public abstract void init(Context r3);

    public boolean isLandscape() {
        if (this.f57683a.getResources().getConfiguration().orientation != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isNotNULL(View... r5) {
        if (r5 == null) goto L11;
        int r3 = r5.length;
        int r4 = 0;
        boolean r6 = false;
    L5:
        if (r4 >= r3) goto L10;
        if (r5[r4] == null) goto L9;
        r4 = r4 + 1;
        r6 = true;
        goto L5
    L9:
        return false;
    L10:
        return r6;
    L11:
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration r3) {
        this.f57686d = r3.orientation;
        super.onConfigurationChanged(r3);
        Log.d(TAG, "onConfigurationChanged:" + r3.orientation);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        this.f57688f = r3.getRawX();
        this.f57689g = r3.getRawY();
        return super.onInterceptTouchEvent(r3);
    }

    public void onSelfConfigurationChanged(Configuration r3) {
        this.f57686d = r3.orientation;
        Log.d(TAG, "onSelfConfigurationChanged:" + r3.orientation);
    }

    public void setCampaign(CampaignEx r3) {
        this.f57684b = r3;
    }

    public void setLayoutCenter(int r4, int r5) {
        RelativeLayout.LayoutParams r3 = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams r6 = getParentLinearLayoutParams();
        if (r3 == null) goto L11;
        r3.addRule(13);
        if (r4 == (-999)) goto L7;
        r3.width = r4;
    L7:
        if (r5 == (-999)) goto L9;
        r3.height = r5;
    L9:
        setLayoutParams(r3);
        return;
    L11:
        if (r6 == null) goto L19;
        r6.gravity = 17;
        if (r4 == (-999)) goto L15;
        r6.width = r4;
    L15:
        if (r5 == (-999)) goto L17;
        r6.height = r5;
    L17:
        setLayoutParams(r6);
        return;
    }

    public void setLayoutParam(int r4, int r5, int r6, int r7) {
        RelativeLayout.LayoutParams r3 = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams r8 = getParentLinearLayoutParams();
        if (r3 == null) goto L11;
        r3.topMargin = r5;
        r3.leftMargin = r4;
        if (r6 == (-999)) goto L7;
        r3.width = r6;
    L7:
        if (r7 == (-999)) goto L9;
        r3.height = r7;
    L9:
        setLayoutParams(r3);
        return;
    L11:
        if (r8 == null) goto L19;
        r8.topMargin = r5;
        r8.leftMargin = r4;
        if (r6 == (-999)) goto L15;
        r8.width = r6;
    L15:
        if (r7 == (-999)) goto L17;
        r8.height = r7;
    L17:
        setLayoutParams(r8);
        return;
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams r3 = getLayoutParams();
        if (r3 != null) goto L6;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return;
    L6:
        r3.height = -1;
        r3.width = -1;
    }

    public void setNotifyListener(a r3) {
        this.notifyListener = r3;
    }

    public void setWrapContent() {
        ViewGroup.LayoutParams r3 = getLayoutParams();
        if (r3 != null) goto L6;
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return;
    L6:
        r3.height = -2;
        r3.width = -2;
    }

    public MBridgeBaseView(Context r3, AttributeSet r4, boolean r5, int r6, boolean r7, int r8, int r9) {
        super(r3, r4);
        this.f57686d = 1;
        this.notifyListener = new f();
        this.f57687e = false;
        this.f57693k = 1;
        this.f57694l = 0;
        this.f57683a = r3;
        this.f57685c = LayoutInflater.from(r3);
        this.f57690h = r5;
        this.f57691i = r6;
        this.f57692j = r7;
        this.f57693k = r8;
        this.f57694l = r9;
        init(r3);
    }

    public MBridgeBaseView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f57686d = 1;
        this.notifyListener = new f();
        this.f57687e = false;
        this.f57693k = 1;
        this.f57694l = 0;
        this.f57683a = r3;
        this.f57685c = LayoutInflater.from(r3);
        init(r3);
    }
}
