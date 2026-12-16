package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.Partner;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class Cf extends Bf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Partner f46380b;

    public Cf() {
        this.f46380b = Partner.createPartner("Inmobi", a());
    }

    public final String a() {
        return "a" + StringsKt.U("11.1.0", ".", "", false, 4, null);
    }
}
