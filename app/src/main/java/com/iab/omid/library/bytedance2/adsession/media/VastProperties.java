package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.d;
import com.iab.omid.library.bytedance2.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f45488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f45489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f45491d;

    private VastProperties(boolean r3, Float r4, boolean r5, Position r6) {
        this.f45488a = r3;
        this.f45489b = r4;
        this.f45490c = r5;
        this.f45491d = r6;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean r3, Position r4) {
        g.a(r4, "Position is null");
        return new VastProperties(false, null, r3, r4);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float r3, boolean r4, Position r5) {
        g.a(r5, "Position is null");
        return new VastProperties(true, Float.valueOf(r3), r4, r5);
    }

    public JSONObject a() {
        JSONObject r3 = new JSONObject();
        r3.put("skippable", this.f45488a);     // Catch: JSONException -> L8
        if (this.f45488a == false) goto L11;
        r3.put("skipOffset", this.f45489b);     // Catch: JSONException -> L8
    L11:
        r3.put("autoPlay", this.f45490c);     // Catch: JSONException -> L8
        r3.put("position", this.f45491d);     // Catch: JSONException -> L8
        return r3;
    L8:
        e = move-exception;
        d.a("VastProperties: JSON error", e);
        return r3;
    }

    public Position getPosition() {
        return this.f45491d;
    }

    public Float getSkipOffset() {
        return this.f45489b;
    }

    public boolean isAutoPlay() {
        return this.f45490c;
    }

    public boolean isSkippable() {
        return this.f45488a;
    }
}
