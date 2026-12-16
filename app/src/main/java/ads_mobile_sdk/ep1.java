package ads_mobile_sdk;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class ep1 extends ContentProvider {
    @Override // android.content.ContentProvider
    public final void attachInfo(Context r5, ProviderInfo r6) {
        Intrinsics.h(r5, "context");
        Intrinsics.h(r6, "info");
        super.attachInfo(r5, r6);
        Bundle r7 = r6.metaData;
        if (r7 == null) goto L5;
        boolean r8 = r7.getBoolean("com.google.android.libraries.ads.mobile.sdk.PREWARM_WEBVIEW", false);
    L15:
        e21.f3361a.getClass();     // Catch: Exception -> L9
        dp1 r9 = (dp1) ((vh0) d21.a(r5, null, r8)).D3.get();     // Catch: Exception -> L9
        if (r9.B.compareAndSet(false, true) == false) goto L11;
        f34.a(r9.f3107b, null, new lo1(r9, r8, null), 3);     // Catch: Exception -> L9
    L11:
        j21.b("SDK early initialization triggered from ContentProvider.", null);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        j21.a("Failed to initialize SDK from ContentProvider.", e);
        return;
    L5:
        r8 = false;
        goto L15
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri r3, String r4, String[] r5) {
        Intrinsics.h(r3, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri r3) {
        Intrinsics.h(r3, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri r3, ContentValues r4) {
        Intrinsics.h(r3, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri r3, String[] r4, String r5, String[] r6, String r7) {
        Intrinsics.h(r3, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri r3, ContentValues r4, String r5, String[] r6) {
        Intrinsics.h(r3, "uri");
        return 0;
    }
}
