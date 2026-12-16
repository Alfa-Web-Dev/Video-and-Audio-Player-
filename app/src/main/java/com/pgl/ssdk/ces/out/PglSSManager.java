package com.pgl.ssdk.ces.out;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.a4;
import com.pgl.ssdk.ces.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class PglSSManager {
    public static final int AD_EVENT_TYPE_AD_CLICK = 2;
    public static final int AD_EVENT_TYPE_AD_SHOW = 1;
    public static final int INIT_STATUS_FAIL_CONTEXT_NULL = 4;
    public static final int INIT_STATUS_FAIL_SO_LOADFAIL = 3;
    public static final int INIT_STATUS_FAIL_SO_MISSING = 2;
    public static final int INIT_STATUS_OK = 0;
    public static final int INIT_STATUS_UNINITIALIZE = 1;
    public static final String REPORT_SCENE_ADSHOW = "AdShow";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile PglSSManager f58724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f58725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f58726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile PglSSCallBack f58727d;

    static {
    }

    private PglSSManager(Context r4, PglSSConfig r5) {
        this.f58726c = 0;
        this.f58725b = c.a(r4, r5.getAppId(), r5.getOVRegionType(), r5.getCollectMode(), r5.getAdSdkVersion());
    }

    public static int getInitStatus() {
        return c.d();
    }

    public static PglSSManager getInstance() {
        return f58724a;
    }

    public static String getLoadError() {
        if (c.f() != null) goto L5;
        return null;
    L5:
        return c.f().f58673b;
    }

    @DungeonFlag
    public static PglSSManager init(Context r3, PglSSConfig r4, String r5, String r6, String r7, String r8) {
        if (r3 != null) goto L7;
        if (r4 != null) goto L7;
        return null;
    L7:
        if (f58724a != null) goto L22;
        monitor-enter(PglSSManager.class);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (f58724a != null) goto L17;
        f58724a = new PglSSManager(r3, r4);     // Catch: Throwable -> L15
        if (c.d() != 0) goto L17;
        PglSSManager r9 = f58724a;     // Catch: Throwable -> L15
        r9.f58727d = r4.getCallBack();     // Catch: Throwable -> L15
        f58724a.f58725b.a(r4.getCustomInfo());     // Catch: Throwable -> L15
        f58724a.f58725b.a(r5, r7, r6, r8);     // Catch: Throwable -> L15
    L17:
        monitor-exit(PglSSManager.class);     // Catch: Throwable -> L15
    L22:
        return f58724a;
    }

    public void checkEventVirtual(MotionEvent r3) {
        if (c.d() != 0) goto L6;
        this.f58725b.a(r3);
        return;
    }

    public long getECForBidding() {
        return 0;
    }

    public Map<String, String> getFeatureHash(String r3, byte[] r4) {
        if (c.d() == 0) goto L5;
        return null;
    L5:
        return this.f58725b.a(r3, r4);
    }

    public PglSSCallBack getPglCallBack() {
        return this.f58727d;
    }

    public String getSofChara() {
        return null;
    }

    public String getToken() {
        if (c.d() == 0) goto L5;
        return null;
    L5:
        return this.f58725b.g();
    }

    public void reportAdEvent(int r3, Map<String, Object> r4) {
        if (c.d() != 0) goto L6;
        this.f58725b.a(r3, r4);
        return;
    }

    public void reportNow(String r5, Map<String, Object> r6) {
        if (c.d() != 0) goto L13;
        this.f58725b.a(r5);
        int r3 = this.f58726c;
        c r4 = this.f58725b;
        if ((r3 % r4.f58707l) == 0) goto L7;
    L11:
        this.f58726c++;
        return;
    L7:
        if (TextUtils.isEmpty(a4.a()) == true) goto L9;
        long r7 = 0;
    L10:
        r4.a(r5, r6, r7);
        goto L11
    L9:
        r7 = 10000;
        goto L10
    }

    public void setCustomInfo(Map<String, Object> r3) {
        if (c.d() != 0) goto L6;
        this.f58725b.a(r3);
        return;
    }

    public void setDeviceId(String r3) {
        if (c.d() != 0) goto L6;
        this.f58725b.c(r3);
        return;
    }

    public void setGaid(String r3) {
        if (c.d() != 0) goto L6;
        this.f58725b.d(r3);
        return;
    }
}
