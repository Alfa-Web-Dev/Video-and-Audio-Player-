package com.google.firebase.crashlytics.internal.metadata;

import com.google.auto.value.AutoValue;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
@Encodable
public abstract class RolloutAssignment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DataEncoder f42256a = null;

    static {
        f42256a = new JsonDataEncoderBuilder().i(AutoRolloutAssignmentEncoder.f42207a).h();
    }

    public RolloutAssignment() {
    }

    static RolloutAssignment a(String r7) {
        JSONObject r3 = new JSONObject(r7);
        return b(r3.getString("rolloutId"), r3.getString("parameterKey"), r3.getString("parameterValue"), r3.getString("variantId"), r3.getLong("templateVersion"));
    }

    public static RolloutAssignment b(String r7, String r8, String r9, String r10, long r11) {
        return new AutoValue_RolloutAssignment(r7, r8, i(r9), r10, r11);
    }

    private static String i(String r3) {
        if (r3.length() > 256) goto L5;
        return r3;
    L5:
        return r3.substring(0, 256);
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract long f();

    public abstract String g();

    public CrashlyticsReport.Session.Event.RolloutAssignment h() {
        return CrashlyticsReport.Session.Event.RolloutAssignment.a().d(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.a().c(g()).b(e()).a()).b(c()).c(d()).e(f()).a();
    }
}
