package com.google.firebase.abt;

import android.text.TextUtils;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AbtExperimentInfo {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f41730g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final DateFormat f41731h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Date f41735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f41736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f41737f;

    static {
        f41730g = new String[]{"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
        f41731h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    }

    public AbtExperimentInfo(String r3, String r4, String r5, Date r6, long r7, long r8) {
        this.f41732a = r3;
        this.f41733b = r4;
        this.f41734c = r5;
        this.f41735d = r6;
        this.f41736e = r7;
        this.f41737f = r8;
    }

    static AbtExperimentInfo a(AnalyticsConnector.ConditionalUserProperty r10) {
        String r3 = r10.f41759d;
        if (r3 == null) goto L5;
    L4:
        String r4 = r3;
        return new AbtExperimentInfo(r10.f41757b, String.valueOf(r10.f41758c), r4, new Date(r10.f41768m), r10.f41760e, r10.f41765j);
    L5:
        r3 = "";
        goto L4
    }

    static AbtExperimentInfo b(Map r12) {
        g(r12);
        Date r7 = f41731h.parse((String) r12.get("experimentStartTime"));     // Catch: NumberFormatException -> L10 ParseException -> L13
        long r8 = Long.parseLong((String) r12.get("triggerTimeoutMillis"));     // Catch: NumberFormatException -> L10 ParseException -> L13
        long r10 = Long.parseLong((String) r12.get("timeToLiveMillis"));     // Catch: NumberFormatException -> L10 ParseException -> L13
        String r4 = (String) r12.get("experimentId");     // Catch: NumberFormatException -> L10 ParseException -> L13
        String r5 = (String) r12.get("variantId");     // Catch: NumberFormatException -> L10 ParseException -> L13
        if (r12.containsKey("triggerEvent") == false) goto L7;
        String r13 = (String) r12.get("triggerEvent");     // Catch: NumberFormatException -> L10 ParseException -> L13
    L8:
        return new AbtExperimentInfo(r4, r5, r13, r7, r8, r10);
    L7:
        r13 = "";
    L10:
        e = move-exception;
        throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e);
    L13:
        e = move-exception;
        throw new AbtException("Could not process experiment: parsing experiment start time failed.", e);
    }

    private static void g(Map r6) {
        ArrayList r3 = new ArrayList();
        String[] r4 = f41730g;
        int r5 = r4.length;
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L9;
        String r8 = r4[r7];
        if (r6.containsKey(r8) == true) goto L7;
        r3.add(r8);
    L7:
        r7 = r7 + 1;
        goto L3
    L9:
        if (r3.isEmpty() == false) goto L12;
        return;
    L12:
        throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", new Object[]{r3}));
    }

    String c() {
        return this.f41732a;
    }

    long d() {
        return this.f41735d.getTime();
    }

    String e() {
        return this.f41733b;
    }

    AnalyticsConnector.ConditionalUserProperty f(String r4) {
        AnalyticsConnector.ConditionalUserProperty r3 = new AnalyticsConnector.ConditionalUserProperty();
        r3.f41756a = r4;
        r3.f41768m = d();
        r3.f41757b = this.f41732a;
        r3.f41758c = this.f41733b;
        if (TextUtils.isEmpty(this.f41734c) == false) goto L5;
        String r5 = null;
    L6:
        r3.f41759d = r5;
        r3.f41760e = this.f41736e;
        r3.f41765j = this.f41737f;
        return r3;
    L5:
        r5 = this.f41734c;
        goto L6
    }
}
