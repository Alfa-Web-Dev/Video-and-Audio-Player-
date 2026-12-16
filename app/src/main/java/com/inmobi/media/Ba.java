package com.inmobi.media;

import com.loopj.android.http.RequestParams;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class Ba extends AbstractC3291ui {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f46320a;

    public Ba(JSONObject r3) {
        Intrinsics.h(r3, "jsonObject");
        this.f46320a = r3;
    }

    @Override // com.inmobi.media.AbstractC3291ui
    public final void a(BufferedSink r3) {
        Intrinsics.h(r3, "bufferedSink");
        String r4 = this.f46320a.toString();
        Intrinsics.g(r4, "toString(...)");
        r3.o0(r4);
    }

    @Override // com.inmobi.media.AbstractC3291ui
    public final String a() {
        return RequestParams.APPLICATION_JSON;
    }
}
