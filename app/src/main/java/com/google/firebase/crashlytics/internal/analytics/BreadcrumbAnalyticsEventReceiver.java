package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BreadcrumbAnalyticsEventReceiver implements AnalyticsEventReceiver, BreadcrumbSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BreadcrumbHandler f42006a;

    public BreadcrumbAnalyticsEventReceiver() {
    }

    private static String b(String r5, Bundle r6) {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();
        Iterator<String> r7 = r6.keySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        String r8 = r7.next();
        r4.put(r8, r6.get(r8));
        goto L4
    L6:
        r3.put("name", r5);
        r3.put("parameters", r4);
        return r3.toString();
    }

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    public void a(BreadcrumbHandler r3) {
        this.f42006a = r3;
        Logger.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String r4, Bundle r5) {
        BreadcrumbHandler r3 = this.f42006a;
        if (r3 == null) goto L10;
        r3.a("$A$:" + b(r4, r5));     // Catch: JSONException -> L6
        return;
    L6:
        Logger.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
        return;
    }
}
