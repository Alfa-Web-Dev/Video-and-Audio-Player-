package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "DynamicLinkDataCreator")
public class DynamicLinkData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DynamicLinkData> CREATOR = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f43773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f43774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f43775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f43776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Bundle f43777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Uri f43778k;

    static {
        CREATOR = new DynamicLinkDataCreator();
    }

    public DynamicLinkData(String r3, String r4, int r5, long r6, Bundle r7, Uri r8) {
        this.f43773f = r3;
        this.f43774g = r4;
        this.f43775h = r5;
        this.f43776i = r6;
        this.f43777j = r7;
        this.f43778k = r8;
    }

    public int H() {
        return this.f43775h;
    }

    public Uri I() {
        return this.f43778k;
    }

    public void X(long r3) {
        this.f43776i = r3;
    }

    public long k() {
        return this.f43776i;
    }

    public String l() {
        return this.f43774g;
    }

    public String p() {
        return this.f43773f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        DynamicLinkDataCreator.c(this, r3, r4);
    }

    public Bundle y() {
        Bundle r3 = this.f43777j;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return new Bundle();
    }
}
