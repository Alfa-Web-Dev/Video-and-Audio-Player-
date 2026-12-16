package ads_mobile_sdk;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class jf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f7741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zt1 f7742b;

    public jf3(CoroutineScope r3, zt1 r4) {
        Intrinsics.h(r3, "backgroundScope");
        Intrinsics.h(r4, "jsContext");
        this.f7741a = r3;
        this.f7742b = r4;
    }

    public static final /* synthetic */ zt1 a(jf3 r3) {
        return r3.f7742b;
    }

    public final void a(JsonObject r4) {
        Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        JsonElement r5 = r4.get("url");
        if (r5 != null) goto L5;
    L10:
        String r6 = null;
    L11:
        if (r6 != null) goto L13;
        return;
    L13:
        f34.a(this.f7741a, null, new if3(this, r6, null), 3);
        return;
    L5:
        if (r5.isJsonNull() == false) goto L8;
        r5 = null;
    L8:
        if (r5 == null) goto L10;
        r6 = r5.getAsString();
        goto L11
    }
}
