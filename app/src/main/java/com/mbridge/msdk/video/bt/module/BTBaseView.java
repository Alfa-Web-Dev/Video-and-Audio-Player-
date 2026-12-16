package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.video.bt.component.d;
import com.mbridge.msdk.videocommon.setting.c;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BTBaseView extends FrameLayout {
    public static final String TAG = "BTBaseView";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static int f57267n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static int f57268o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f57269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CampaignEx f57270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f57271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f57272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected c f57273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected LayoutInflater f57274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f57275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f57276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f57277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f57278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Rect f57279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f57280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f57281m;

    static {
    }

    public BTBaseView(Context r3) {
        this(r3, null);
    }

    protected JSONObject a(int r5) {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L13
        r4.put(a.f53764h, v0.b(com.mbridge.msdk.foundation.controller.c.n().d(), this.f57277i));     // Catch: JSONException -> L11
        r4.put(a.f53765i, v0.b(com.mbridge.msdk.foundation.controller.c.n().d(), this.f57278j));     // Catch: JSONException -> L11
        r4.put(a.f53769m, r5);     // Catch: JSONException -> L11
        this.f57275g = getContext().getResources().getConfiguration().orientation;     // Catch: Exception -> L7
    L9:
        r4.put(a.f53767k, this.f57275g);     // Catch: JSONException -> L11
        r4.put(a.f53768l, v0.d(getContext()));     // Catch: JSONException -> L11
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

    protected void b() {
    }

    public void defaultShow() {
        q0.a(TAG, "defaultShow");
    }

    public int findColor(String r3) {
        return i0.a(this.f57269a.getApplicationContext(), r3, "color");
    }

    public int findDrawable(String r3) {
        return i0.a(this.f57269a.getApplicationContext(), r3, "drawable");
    }

    public int findID(String r3) {
        return i0.a(this.f57269a.getApplicationContext(), r3, "id");
    }

    public int findLayout(String r3) {
        return i0.a(this.f57269a.getApplicationContext(), r3, "layout");
    }

    public CampaignEx getCampaign() {
        return this.f57270b;
    }

    public String getInstanceId() {
        return this.f57272d;
    }

    public FrameLayout.LayoutParams getParentFrameLayoutParams() {
        ViewGroup.LayoutParams r3 = getLayoutParams();
        if ((r3 instanceof FrameLayout.LayoutParams) == true) goto L5;
        return null;
    L5:
        return (FrameLayout.LayoutParams) r3;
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

    public Rect getRect() {
        return this.f57279k;
    }

    public String getUnitId() {
        return this.f57271c;
    }

    public int getViewHeight() {
        return this.f57281m;
    }

    public int getViewWidth() {
        return this.f57280l;
    }

    public abstract void init(Context r3);

    public boolean isLandscape() {
        if (this.f57269a.getResources().getConfiguration().orientation != 2) goto L6;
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
        this.f57275g = r3.orientation;
        super.onConfigurationChanged(r3);
    }

    public abstract void onDestory();

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        this.f57277i = r3.getRawX();
        this.f57278j = r3.getRawY();
        return super.onInterceptTouchEvent(r3);
    }

    public void onSelfConfigurationChanged(Configuration r3) {
        this.f57275g = r3.orientation;
    }

    public void setCampaign(CampaignEx r3) {
        this.f57270b = r3;
    }

    public void setInstanceId(String r3) {
        this.f57272d = r3;
    }

    public void setLayout(int r3, int r4) {
        this.f57280l = r3;
        this.f57281m = r4;
    }

    public void setLayoutCenter(int r5, int r6) {
        FrameLayout.LayoutParams r3 = getParentFrameLayoutParams();
        RelativeLayout.LayoutParams r4 = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams r7 = getParentLinearLayoutParams();
        if (r4 == null) goto L12;
        r4.addRule(13);
        if (r5 == (-999)) goto L7;
        r4.width = r5;
    L7:
        if (r6 == (-999)) goto L9;
        r4.height = r6;
    L9:
        setLayoutParams(r4);
        return;
    L12:
        if (r7 == null) goto L20;
        r7.gravity = 17;
        if (r5 == (-999)) goto L16;
        r7.width = r5;
    L16:
        if (r6 == (-999)) goto L18;
        r7.height = r6;
    L18:
        setLayoutParams(r7);
        return;
    L20:
        if (r3 == null) goto L28;
        r3.gravity = 17;
        if (r5 == (-999)) goto L24;
        r3.width = r5;
    L24:
        if (r6 == (-999)) goto L26;
        r3.height = r6;
    L26:
        setLayoutParams(r3);
        return;
    }

    public void setLayoutParam(int r5, int r6, int r7, int r8) {
        FrameLayout.LayoutParams r3 = getParentFrameLayoutParams();
        RelativeLayout.LayoutParams r4 = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams r9 = getParentLinearLayoutParams();
        if (r4 == null) goto L11;
        r4.topMargin = r6;
        r4.leftMargin = r5;
        if (r7 == (-999)) goto L7;
        r4.width = r7;
    L7:
        if (r8 == (-999)) goto L9;
        r4.height = r8;
    L9:
        setLayoutParams(r4);
        return;
    L11:
        if (r9 == null) goto L19;
        r9.topMargin = r6;
        r9.leftMargin = r5;
        if (r7 == (-999)) goto L15;
        r9.width = r7;
    L15:
        if (r8 == (-999)) goto L17;
        r9.height = r8;
    L17:
        setLayoutParams(r9);
        return;
    L19:
        if (r3 == null) goto L27;
        r3.topMargin = r6;
        r3.leftMargin = r5;
        if (r7 == (-999)) goto L23;
        r3.width = r7;
    L23:
        if (r8 == (-999)) goto L25;
        r3.height = r8;
    L25:
        setLayoutParams(r3);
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

    public void setRect(Rect r3) {
        this.f57279k = r3;
    }

    public void setRewardUnitSetting(c r3) {
        this.f57273e = r3;
    }

    public void setUnitId(String r3) {
        this.f57271c = r3;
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

    public BTBaseView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f57272d = "";
        this.f57275g = 1;
        this.f57276h = false;
        this.f57269a = r3;
        this.f57274f = LayoutInflater.from(r3);
        init(r3);
    }

    protected static void a(WebView r3, String r4, String r5) {
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L4
        r6.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, f57267n);     // Catch: Exception -> L4
        r6.put("id", r5);     // Catch: Exception -> L4
        r6.put("data", new JSONObject());     // Catch: Exception -> L4
        f.a().a(r3, r4, Base64.encodeToString(r6.toString().getBytes(), 2));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        d.c().a(r3, e.getMessage());
        q0.a(TAG, e.getMessage());
    }
}
