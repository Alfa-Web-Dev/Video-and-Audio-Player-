package com.mbridge.msdk.out;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.system.NoProGuard;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class CustomInfoManager implements NoProGuard {
    private static CustomInfoManager INSTANCE = null;
    private static String TAG = "CustomInfoManager";
    public static final int TYPE_BID = 6;
    public static final int TYPE_BIDLOAD = 7;
    public static final int TYPE_LOAD = 8;
    private ConcurrentHashMap<String, String> infoMap;

    static {
    }

    private CustomInfoManager() {
        this.infoMap = new ConcurrentHashMap();
    }

    public static synchronized CustomInfoManager getInstance() {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            java.lang.Class<com.mbridge.msdk.out.CustomInfoManager> r0 = com.mbridge.msdk.out.CustomInfoManager.class
            monitor-enter(r0)
            com.mbridge.msdk.out.CustomInfoManager r1 = com.mbridge.msdk.out.CustomInfoManager.INSTANCE     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            java.lang.Class<com.mbridge.msdk.out.CustomInfoManager> r1 = com.mbridge.msdk.out.CustomInfoManager.class
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L1c
            com.mbridge.msdk.out.CustomInfoManager r2 = com.mbridge.msdk.out.CustomInfoManager.INSTANCE     // Catch: java.lang.Throwable -> L16
            if (r2 != 0) goto L18
            com.mbridge.msdk.out.CustomInfoManager r2 = new com.mbridge.msdk.out.CustomInfoManager     // Catch: java.lang.Throwable -> L16
            r2.<init>()     // Catch: java.lang.Throwable -> L16
            com.mbridge.msdk.out.CustomInfoManager.INSTANCE = r2     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r2 = move-exception
            goto L1a
        L18:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            goto L1e
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            throw r2     // Catch: java.lang.Throwable -> L1c
        L1c:
            r1 = move-exception
            goto L22
        L1e:
            com.mbridge.msdk.out.CustomInfoManager r1 = com.mbridge.msdk.out.CustomInfoManager.INSTANCE     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return r1
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.out.CustomInfoManager.getInstance():com.mbridge.msdk.out.CustomInfoManager");
    }

    public String getCustomInfoByType(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return "";
    L7:
        return getCustomInfoByUnitId(r3, r4);
    }

    public String getCustomInfoByUnitId(String r5, String r6) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return "";
    L6:
        if (TextUtils.isEmpty(r6) == false) goto L41;
        return "";
    L41:
        Uri r7 = Uri.parse(r6);     // Catch: Throwable -> L21
        if (r7 == null) goto L40;
        String r3 = r7.getHost();     // Catch: Throwable -> L21
        String r8 = r7.getPath();     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(r3) == true) goto L24;
        if (r3.contains(CampaignEx.JSON_KEY_HB) == false) goto L24;
        if (TextUtils.isEmpty(r8) == true) goto L24;
        if (r8.contains(BidResponsed.KEY_BID_ID) == false) goto L24;
        return getCustomInfoByUnitId(r5, 6);
    L24:
        if (TextUtils.isEmpty(r3) == true) goto L34;
        if (r3.contains(CampaignEx.JSON_KEY_HB) == false) goto L34;
        if (TextUtils.isEmpty(r8) == true) goto L34;
        if (r8.contains("load") == false) goto L34;
        return getCustomInfoByUnitId(r5, 7);
    L34:
        if (TextUtils.isEmpty(r8) == true) goto L40;
        if (r8.contains("v3") == false) goto L40;
        return getCustomInfoByUnitId(r5, 8);
    L40:
        return "";
    L21:
        th = move-exception;
        q0.b(TAG, "Exception", th);
        goto L40
    }

    public void setCustomInfo(String r3, int r4, String r5) {
        if (TextUtils.isEmpty(r3) == true) goto L18;
        if (r5 == null) goto L19;
        String r6 = k0.b(r5);
        if (r4 != 6) goto L8;
        this.infoMap.put(r3 + "_bid", r6);
        return;
    L8:
        if (r4 != 7) goto L10;
        this.infoMap.put(r3 + "_bidload", r6);
        return;
    L10:
        if (r4 != 8) goto L20;
        this.infoMap.put(r3, r6);
        return;
    L20:
        return;
    L19:
        return;
    }

    public String getCustomInfoByUnitId(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        if (r4 == 6) goto L16;
        if (r4 == 7) goto L14;
        if (r4 == 8) goto L12;
        return "";
    L12:
        return this.infoMap.get(r3);
    L14:
        return this.infoMap.get(r3 + "_bidload");
    L16:
        return this.infoMap.get(r3 + "_bid");
    }
}
