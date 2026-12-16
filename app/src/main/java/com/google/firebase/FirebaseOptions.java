package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;

/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f41719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f41720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f41721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f41722g;

    /* JADX INFO: renamed from: com.google.firebase.FirebaseOptions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
    }

    private FirebaseOptions(String r3, String r4, String r5, String r6, String r7, String r8, String r9) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(r3), "ApplicationId must be set.");
        this.f41717b = r3;
        this.f41716a = r4;
        this.f41718c = r5;
        this.f41719d = r6;
        this.f41720e = r7;
        this.f41721f = r8;
        this.f41722g = r9;
    }

    public static FirebaseOptions a(Context r9) {
        StringResourceValueReader r3 = new StringResourceValueReader(r9);
        String r4 = r3.getString(AndroidGoogleAppIdDataSource.GOOGLE_APP_ID_RESOURCE_NAME);
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return null;
    L7:
        return new FirebaseOptions(r4, r3.getString("google_api_key"), r3.getString("firebase_database_url"), r3.getString("ga_trackingId"), r3.getString("gcm_defaultSenderId"), r3.getString("google_storage_bucket"), r3.getString("project_id"));
    }

    public String b() {
        return this.f41716a;
    }

    public String c() {
        return this.f41717b;
    }

    public String d() {
        return this.f41718c;
    }

    public String e() {
        return this.f41720e;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof FirebaseOptions) == true) goto L5;
        return false;
    L5:
        FirebaseOptions r5 = (FirebaseOptions) r4;
        if (Objects.equal(this.f41717b, r5.f41717b) == true) goto L8;
    L21:
        return false;
    L8:
        if (Objects.equal(this.f41716a, r5.f41716a) == false) goto L21;
        if (Objects.equal(this.f41718c, r5.f41718c) == false) goto L21;
        if (Objects.equal(this.f41719d, r5.f41719d) == false) goto L21;
        if (Objects.equal(this.f41720e, r5.f41720e) == false) goto L21;
        if (Objects.equal(this.f41721f, r5.f41721f) == false) goto L21;
        if (Objects.equal(this.f41722g, r5.f41722g) == false) goto L21;
        return true;
    }

    public String f() {
        return this.f41722g;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.f41717b, this.f41716a, this.f41718c, this.f41719d, this.f41720e, this.f41721f, this.f41722g});
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f41717b).add("apiKey", this.f41716a).add("databaseUrl", this.f41718c).add("gcmSenderId", this.f41720e).add("storageBucket", this.f41721f).add("projectId", this.f41722g).toString();
    }
}
