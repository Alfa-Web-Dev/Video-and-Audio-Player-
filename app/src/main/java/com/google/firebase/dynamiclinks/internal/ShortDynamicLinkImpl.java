package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.dynamiclinks.ShortDynamicLink;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ShortDynamicLinkImplCreator")
public final class ShortDynamicLinkImpl extends AbstractSafeParcelable implements ShortDynamicLink {
    public static final Parcelable.Creator<ShortDynamicLinkImpl> CREATOR = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f43795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Uri f43796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f43797h;

    @SafeParcelable.Class(creator = "WarningImplCreator")
    public static class WarningImpl extends AbstractSafeParcelable implements ShortDynamicLink.Warning {
        public static final Parcelable.Creator<WarningImpl> CREATOR = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f43798f;

        static {
            CREATOR = new WarningImplCreator();
        }

        public WarningImpl(String r3) {
            this.f43798f = r3;
        }

        public String k() {
            return this.f43798f;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            WarningImplCreator.c(this, r3, r4);
        }
    }

    static {
        CREATOR = new ShortDynamicLinkImplCreator();
    }

    public ShortDynamicLinkImpl(Uri r3, Uri r4, List r5) {
        this.f43795f = r3;
        this.f43796g = r4;
        if (r5 != null) goto L5;
        r5 = new ArrayList();
    L5:
        this.f43797h = r5;
    }

    @Override // com.google.firebase.dynamiclinks.ShortDynamicLink
    public Uri d() {
        return this.f43795f;
    }

    public Uri k() {
        return this.f43796g;
    }

    public List l() {
        return this.f43797h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        ShortDynamicLinkImplCreator.c(this, r3, r4);
    }
}
