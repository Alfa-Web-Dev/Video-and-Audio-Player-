package com.google.android.gms.ads.mediation;

import android.location.Location;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Date;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bg\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\bH&J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0005H&J\b\u0010\u0010\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdRequest;", "", "getBirthday", "Ljava/util/Date;", "getGender", "", "getKeywords", "", "", "getLocation", "Landroid/location/Location;", "getMaxAdContentRating", "isDesignedForFamilies", "", "isTesting", "taggedForChildDirectedTreatment", "taggedForUnderAgeTreatment", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface MediationAdRequest {

    @NotNull
    public static final Companion Companion = null;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdRequest$Companion;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getTAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE", "()I", "TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE", "c", "getTAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE", "TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE", "d", "getTAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED", "TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f33434a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f33435b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f33436c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f33437d = 0;

        static {
            f33434a = new Companion();
            f33435b = RequestConfiguration.TagForChildDirectedTreatment.f33768d.d();
            f33436c = RequestConfiguration.TagForChildDirectedTreatment.f33767c.d();
            f33437d = RequestConfiguration.TagForChildDirectedTreatment.f33766b.d();
        }

        private Companion() {
        }

        public final int getTAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE() {
            return f33436c;
        }

        public final int getTAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE() {
            return f33435b;
        }

        public final int getTAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED() {
            return f33437d;
        }
    }

    static {
        Companion = Companion.f33434a;
    }

    @Deprecated
    @Nullable
    Date getBirthday();

    @Deprecated
    int getGender();

    @Nullable
    Set<String> getKeywords();

    @Nullable
    Location getLocation();

    @Nullable
    String getMaxAdContentRating();

    @Deprecated
    boolean isDesignedForFamilies();

    boolean isTesting();

    int taggedForChildDirectedTreatment();

    int taggedForUnderAgeTreatment();
}
