package androidx.privacysandbox.ads.adservices.internal;

import ads_mobile_sdk.in4;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/internal/AdServicesInfo;", "", "()V", "adServicesVersion", "", "extServicesVersionS", "Extensions30ExtImpl", "Extensions30Impl", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdServicesInfo {

    @NotNull
    public static final AdServicesInfo INSTANCE = null;

    @RequiresApi(30)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Landroidx/privacysandbox/ads/adservices/internal/AdServicesInfo$Extensions30ExtImpl;", "", "()V", "getAdExtServicesVersionS", "", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Extensions30ExtImpl {

        @NotNull
        public static final Extensions30ExtImpl INSTANCE = null;

        static {
            INSTANCE = new Extensions30ExtImpl();
        }

        private Extensions30ExtImpl() {
        }

        @DoNotInline
        public final int getAdExtServicesVersionS() {
            return in4.a(31);
        }
    }

    @RequiresApi(30)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Landroidx/privacysandbox/ads/adservices/internal/AdServicesInfo$Extensions30Impl;", "", "()V", "getAdServicesVersion", "", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Extensions30Impl {

        @NotNull
        public static final Extensions30Impl INSTANCE = null;

        static {
            INSTANCE = new Extensions30Impl();
        }

        private Extensions30Impl() {
        }

        @DoNotInline
        public final int getAdServicesVersion() {
            return in4.a(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        }
    }

    static {
        INSTANCE = new AdServicesInfo();
    }

    private AdServicesInfo() {
    }

    public final int adServicesVersion() {
        if (Build.VERSION.SDK_INT >= 33) goto L5;
        return 0;
    L5:
        return Extensions30Impl.INSTANCE.getAdServicesVersion();
    }

    public final int extServicesVersionS() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 == 31) goto L10;
        if (r3 == 32) goto L10;
        return 0;
    L10:
        return Extensions30ExtImpl.INSTANCE.getAdExtServicesVersionS();
    }
}
