package com.iab.omid.library.mmadbridge.adsession.media;

import com.iab.omid.library.mmadbridge.utils.d;
import com.iab.omid.library.mmadbridge.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f45759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f45760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f45762d;

    private VastProperties(boolean r3, Float r4, boolean r5, Position r6) {
        this.f45759a = r3;
        this.f45760b = r4;
        this.f45761c = r5;
        this.f45762d = r6;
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
        r3.put("skippable", this.f45759a);     // Catch: JSONException -> L6
        if (this.f45759a == false) goto L8;
        r3.put("skipOffset", this.f45760b);     // Catch: JSONException -> L6
    L8:
        r3.put("autoPlay", this.f45761c);     // Catch: JSONException -> L6
        r3.put("position", this.f45762d);     // Catch: JSONException -> L6
        return r3;
    L6:
        e = move-exception;
        d.a("VastProperties: JSON error", e);
        return r3;
    }

    public Position getPosition() {
        return this.f45762d;
    }

    public Float getSkipOffset() {
        return this.f45760b;
    }

    public boolean isAutoPlay() {
        return this.f45761c;
    }

    public boolean isSkippable() {
        return this.f45759a;
    }
}
