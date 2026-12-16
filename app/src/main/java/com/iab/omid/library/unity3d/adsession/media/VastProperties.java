package com.iab.omid.library.unity3d.adsession.media;

import com.iab.omid.library.unity3d.utils.d;
import com.iab.omid.library.unity3d.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f45895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f45896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f45898d;

    private VastProperties(boolean r3, Float r4, boolean r5, Position r6) {
        this.f45895a = r3;
        this.f45896b = r4;
        this.f45897c = r5;
        this.f45898d = r6;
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
        r3.put("skippable", this.f45895a);     // Catch: JSONException -> L6
        if (this.f45895a == false) goto L8;
        r3.put("skipOffset", this.f45896b);     // Catch: JSONException -> L6
    L8:
        r3.put("autoPlay", this.f45897c);     // Catch: JSONException -> L6
        r3.put("position", this.f45898d);     // Catch: JSONException -> L6
        return r3;
    L6:
        e = move-exception;
        d.a("VastProperties: JSON error", e);
        return r3;
    }

    public Position getPosition() {
        return this.f45898d;
    }

    public Float getSkipOffset() {
        return this.f45896b;
    }

    public boolean isAutoPlay() {
        return this.f45897c;
    }

    public boolean isSkippable() {
        return this.f45895a;
    }
}
