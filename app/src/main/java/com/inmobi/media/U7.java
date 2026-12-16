package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class U7 implements Gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47533a;

    public U7(String r3) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
        this.f47533a = r3;
    }

    @Override // com.inmobi.media.Gg
    public final Object a(Continuation r3) {
        return Unit.f86163a;
    }

    @Override // com.inmobi.media.Gg
    public final Object b() {
        return this.f47533a;
    }

    @Override // com.inmobi.media.Gg
    public final void a() {
        if (this.f47533a.length() == 0) goto L5;
        return;
    L5:
        HashMap r3 = new HashMap();
        r3.put("errorCode", (short) 2162);
        throw new Ig(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new Ni(r3));
    }
}
