package ads_mobile_sdk;

import android.location.Location;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ty1 implements MediationAdRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f15694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Location f15699f;

    public /* synthetic */ ty1(Set r8, boolean r9, int r10, int r11, String r12) {
        this(r8, r9, r10, r11, r12, null);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Date getBirthday() {
        return null;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int getGender() {
        return 0;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Set getKeywords() {
        return this.f15694a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Location getLocation() {
        return this.f15699f;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final String getMaxAdContentRating() {
        return this.f15698e;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isDesignedForFamilies() {
        return false;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isTesting() {
        return this.f15695b;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForChildDirectedTreatment() {
        return this.f15696c;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForUnderAgeTreatment() {
        return this.f15697d;
    }

    public ty1(Set r3, boolean r4, int r5, int r6, String r7, Location r8) {
        this.f15694a = r3;
        this.f15695b = r4;
        this.f15696c = r5;
        this.f15697d = r6;
        this.f15698e = r7;
        this.f15699f = r8;
    }
}
