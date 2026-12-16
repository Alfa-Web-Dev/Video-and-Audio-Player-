package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.ads.mediation.vungle.VungleConstants;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u0000 \u00192\u00020\u0001:\u0003\u0017\u0018\u0019B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/facebook/internal/ImageRequest;", "", "context", "Landroid/content/Context;", "imageUri", "Landroid/net/Uri;", "callback", "Lcom/facebook/internal/ImageRequest$Callback;", "allowCachedRedirects", "", "callerTag", "(Landroid/content/Context;Landroid/net/Uri;Lcom/facebook/internal/ImageRequest$Callback;ZLjava/lang/Object;)V", "getAllowCachedRedirects", "()Z", "getCallback", "()Lcom/facebook/internal/ImageRequest$Callback;", "getCallerTag", "()Ljava/lang/Object;", "getContext", "()Landroid/content/Context;", "getImageUri", "()Landroid/net/Uri;", "isCachedRedirectAllowed", "Builder", "Callback", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageRequest {

    @NotNull
    private static final String ACCESS_TOKEN_PARAM = "access_token";

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final String HEIGHT_PARAM = "height";

    @NotNull
    private static final String MIGRATION_PARAM = "migration_overrides";

    @NotNull
    private static final String MIGRATION_VALUE = "{october_2012:true}";

    @NotNull
    private static final String PATH = "%s/%s/picture";
    public static final int UNSPECIFIED_DIMENSION = 0;

    @NotNull
    private static final String WIDTH_PARAM = "width";
    private final boolean allowCachedRedirects;

    @Nullable
    private final Callback callback;

    @NotNull
    private final Object callerTag;

    @NotNull
    private final Context context;

    @NotNull
    private final Uri imageUri;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/facebook/internal/ImageRequest$Builder;", "", "context", "Landroid/content/Context;", "imageUri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;)V", "allowCachedRedirects", "", "callback", "Lcom/facebook/internal/ImageRequest$Callback;", "callerTag", InAppPurchaseConstants.METHOD_BUILD, "Lcom/facebook/internal/ImageRequest;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "setAllowCachedRedirects", "setCallback", "setCallerTag", InAppPurchaseConstants.METHOD_TO_STRING, "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private boolean allowCachedRedirects;

        @Nullable
        private Callback callback;

        @Nullable
        private Object callerTag;

        @NotNull
        private final Context context;

        @NotNull
        private final Uri imageUri;

        public Builder(@NotNull Context r3, @NotNull Uri r4) {
            Intrinsics.h(r3, "context");
            Intrinsics.h(r4, "imageUri");
            this.context = r3;
            this.imageUri = r4;
        }

        private final Context component1() {
            return this.context;
        }

        private final Uri component2() {
            return this.imageUri;
        }

        public static /* synthetic */ Builder copy$default(Builder r3, Context r4, Uri r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r4 = r3.context;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r5 = r3.imageUri;
        L9:
            return r3.copy(r4, r5);
        }

        @NotNull
        public final ImageRequest build() {
            Context r3 = this.context;
            Uri r4 = this.imageUri;
            Callback r5 = this.callback;
            boolean r6 = this.allowCachedRedirects;
            Object r7 = this.callerTag;
            if (r7 != null) goto L5;
            r7 = new Object();
        L7:
            return new ImageRequest(r3, r4, r5, r6, r7, null);
        L5:
            if (r7 != null) goto L7;
            throw new IllegalStateException("Required value was null.");
        }

        @NotNull
        public final Builder copy(@NotNull Context r3, @NotNull Uri r4) {
            Intrinsics.h(r3, "context");
            Intrinsics.h(r4, "imageUri");
            return new Builder(r3, r4);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Builder) == true) goto L8;
            return false;
        L8:
            Builder r6 = (Builder) r5;
            if (Intrinsics.c(this.context, r6.context) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.imageUri, r6.imageUri) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.context.hashCode() * 31) + this.imageUri.hashCode();
        }

        @NotNull
        public final Builder setAllowCachedRedirects(boolean r3) {
            this.allowCachedRedirects = r3;
            return this;
        }

        @NotNull
        public final Builder setCallback(@Nullable Callback r3) {
            this.callback = r3;
            return this;
        }

        @NotNull
        public final Builder setCallerTag(@Nullable Object r3) {
            this.callerTag = r3;
            return this;
        }

        @NotNull
        public String toString() {
            return "Builder(context=" + this.context + ", imageUri=" + this.imageUri + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/facebook/internal/ImageRequest$Callback;", "", "onCompleted", "", "response", "Lcom/facebook/internal/ImageResponse;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Callback {
        void onCompleted(@Nullable ImageResponse r3);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0007J,\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/internal/ImageRequest$Companion;", "", "()V", "ACCESS_TOKEN_PARAM", "", "HEIGHT_PARAM", "MIGRATION_PARAM", "MIGRATION_VALUE", AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH, "UNSPECIFIED_DIMENSION", "", "WIDTH_PARAM", "getProfilePictureUri", "Landroid/net/Uri;", VungleConstants.KEY_USER_ID, "width", "height", "accessToken", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Uri getProfilePictureUri(@Nullable String r3, int r4, int r5) {
            return getProfilePictureUri(r3, r4, r5, "");
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Uri getProfilePictureUri(@Nullable String r4, int r5, int r6, @Nullable String r7) {
            Validate.notNullOrEmpty(r4, VungleConstants.KEY_USER_ID);
            int r8 = Math.max(r5, 0);
            int r9 = Math.max(r6, 0);
            if (r8 != 0) goto L8;
            if (r9 != 0) goto L8;
            throw new IllegalArgumentException("Either width or height must be greater than 0");
        L8:
            Uri.Builder r3 = Uri.parse(ServerProtocol.getGraphUrlBase()).buildUpon();
            StringCompanionObject r10 = StringCompanionObject.f86636a;
            String r11 = String.format(Locale.US, ImageRequest.PATH, Arrays.copyOf(new Object[]{FacebookSdk.getGraphApiVersion(), r4}, 2));
            Intrinsics.g(r11, "format(locale, format, *args)");
            Uri.Builder r12 = r3.path(r11);
            if (r9 == 0) goto L11;
            r12.appendQueryParameter("height", String.valueOf(r9));
        L11:
            if (r8 == 0) goto L13;
            r12.appendQueryParameter("width", String.valueOf(r8));
        L13:
            r12.appendQueryParameter(ImageRequest.MIGRATION_PARAM, ImageRequest.MIGRATION_VALUE);
            if (Utility.isNullOrEmpty(r7) == true) goto L17;
            r12.appendQueryParameter("access_token", r7);
        L22:
            Uri r13 = r12.build();
            Intrinsics.g(r13, "builder.build()");
            return r13;
        L17:
            if (Utility.isNullOrEmpty(FacebookSdk.getClientToken()) == false) goto L19;
        L21:
            Log.d("ImageRequest", "Needs access token to fetch profile picture. Without an access token a default silhoutte picture is returned");
            goto L22
        L19:
            if (Utility.isNullOrEmpty(FacebookSdk.getApplicationId()) == true) goto L21;
            r12.appendQueryParameter("access_token", FacebookSdk.getApplicationId() + '|' + FacebookSdk.getClientToken());
            goto L22
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ ImageRequest(Context r3, Uri r4, Callback r5, boolean r6, Object r7, DefaultConstructorMarker r8) {
        this(r3, r4, r5, r6, r7);
    }

    @JvmStatic
    @NotNull
    public static final Uri getProfilePictureUri(@Nullable String r3, int r4, int r5) {
        return Companion.getProfilePictureUri(r3, r4, r5);
    }

    public final boolean getAllowCachedRedirects() {
        return this.allowCachedRedirects;
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    @NotNull
    public final Object getCallerTag() {
        return this.callerTag;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Uri getImageUri() {
        return this.imageUri;
    }

    public final boolean isCachedRedirectAllowed() {
        return this.allowCachedRedirects;
    }

    private ImageRequest(Context r3, Uri r4, Callback r5, boolean r6, Object r7) {
        this.context = r3;
        this.imageUri = r4;
        this.callback = r5;
        this.allowCachedRedirects = r6;
        this.callerTag = r7;
    }

    @JvmStatic
    @NotNull
    public static final Uri getProfilePictureUri(@Nullable String r3, int r4, int r5, @Nullable String r6) {
        return Companion.getProfilePictureUri(r3, r4, r5, r6);
    }
}
