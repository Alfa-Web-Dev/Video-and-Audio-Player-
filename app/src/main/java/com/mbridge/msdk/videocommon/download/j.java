package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean f58380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f58381b;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final j f58382a = null;

        static {
            f58382a = new j(null);
        }

        static /* synthetic */ j a() {
            return f58382a;
        }
    }

    /* synthetic */ j(a r3) {
        this();
    }

    public static j a() {
        return b.a();
    }

    public boolean b(int r5) {
        if (MBridgeConstans.DEBUG == false) goto L6;
        q0.c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + r5 + ", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
    L6:
        if (r5 != 94) goto L8;
    L10:
        AtomicBoolean r6 = this.f58380a;
        if (r6 != null) goto L13;
        this.f58380a = new AtomicBoolean(s0.a().a("r_v_r_f_l", false));     // Catch: Exception -> L16
    L21:
        return this.f58380a.get();
    L16:
        e = move-exception;
        this.f58380a = new AtomicBoolean(false);
        if (MBridgeConstans.DEBUG == false) goto L21;
        q0.b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e.getMessage());
        goto L21
    L13:
        return r6.get();
    L8:
        if (r5 == 287) goto L10;
        return false;
    }

    private j() {
    }

    public boolean a(int r5) {
        if (MBridgeConstans.DEBUG == false) goto L6;
        q0.c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + r5 + ", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
    L6:
        if (r5 != 94) goto L8;
    L10:
        AtomicBoolean r6 = this.f58381b;
        if (r6 != null) goto L13;
        this.f58381b = new AtomicBoolean(s0.a().a("r_v_r_f_c_r", false));     // Catch: Exception -> L16
    L21:
        return this.f58381b.get();
    L16:
        e = move-exception;
        this.f58381b = new AtomicBoolean(false);
        if (MBridgeConstans.DEBUG == false) goto L21;
        q0.b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e.getMessage());
        goto L21
    L13:
        return r6.get();
    L8:
        if (r5 == 287) goto L10;
        return false;
    }
}
