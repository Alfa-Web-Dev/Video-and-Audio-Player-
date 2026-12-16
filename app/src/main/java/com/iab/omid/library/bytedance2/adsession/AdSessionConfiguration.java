package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AdSessionConfiguration {
    private final CreativeType creativeType;
    private final Owner impressionOwner;
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;
    private final Owner mediaEventsOwner;

    private AdSessionConfiguration(CreativeType r3, ImpressionType r4, Owner r5, Owner r6, boolean r7) {
        this.creativeType = r3;
        this.impressionType = r4;
        this.impressionOwner = r5;
        if (r6 != null) goto L5;
        this.mediaEventsOwner = Owner.NONE;
    L6:
        this.isolateVerificationScripts = r7;
        return;
    L5:
        this.mediaEventsOwner = r6;
        goto L6
    }

    public static AdSessionConfiguration createAdSessionConfiguration(CreativeType r7, ImpressionType r8, Owner r9, Owner r10, boolean r11) {
        g.a(r7, "CreativeType is null");
        g.a(r8, "ImpressionType is null");
        g.a(r9, "Impression owner is null");
        g.a(r9, r7, r8);
        return new AdSessionConfiguration(r7, r8, r9, r10, r11);
    }

    public boolean isNativeImpressionOwner() {
        if (Owner.NATIVE != this.impressionOwner) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isNativeMediaEventsOwner() {
        if (Owner.NATIVE != this.mediaEventsOwner) goto L6;
        return true;
    L6:
        return false;
    }

    public JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();
        c.a(r3, "impressionOwner", this.impressionOwner);
        c.a(r3, "mediaEventsOwner", this.mediaEventsOwner);
        c.a(r3, "creativeType", this.creativeType);
        c.a(r3, "impressionType", this.impressionType);
        c.a(r3, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return r3;
    }
}
