package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.system.NoProGuard;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class RewardUnitCacheManager implements NoProGuard {
    private static final String TAG = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.setting.c> rewardUnitSettings;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final RewardUnitCacheManager f55223a = null;

        static {
            f55223a = new RewardUnitCacheManager(null);
        }

        static /* synthetic */ RewardUnitCacheManager a() {
            return f55223a;
        }
    }

    /* synthetic */ RewardUnitCacheManager(a r3) {
        this();
    }

    public static RewardUnitCacheManager getInstance() {
        return b.a();
    }

    public void add(String r3, String r4, com.mbridge.msdk.videocommon.setting.c r5) {
        String r6 = r3 + "_" + r4;     // Catch: Exception -> L7
        if (r5 != null) goto L5;
    L9:
        this.rewardUnitSettings.put(r6, r5);     // Catch: Exception -> L7
        return;
    L5:
        if (this.rewardUnitSettings.containsKey(r6) == false) goto L9;
        this.rewardUnitSettings.remove(r6);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    }

    public com.mbridge.msdk.videocommon.setting.c get(String r3, String r4) {
        return this.rewardUnitSettings.remove(r3 + "_" + r4);
    L4:
        e = move-exception;
        q0.b(TAG, e.getMessage());     // Catch: Throwable -> L8
        return null;
    L12:
        return null;
    }

    private RewardUnitCacheManager() {
        this.rewardUnitSettings = new ConcurrentHashMap();
    }
}
