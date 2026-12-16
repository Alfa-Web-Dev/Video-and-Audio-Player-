package com.facebook;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.JSONObjectExtensions;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.google.ads.mediation.vungle.VungleConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u00020\u0001:\u0003CDEB\u0089\u0001\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011B\u000f\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0014\u0010.\u001a\u00020/2\n\u00100\u001a\u000601j\u0002`2H\u0002J\u001a\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u00105\u001a\u000206H\u0016J\u0013\u00107\u001a\u00020!2\b\u00108\u001a\u0004\u0018\u000109H\u0096\u0002J\b\u0010:\u001a\u000206H\u0016J\r\u0010;\u001a\u00020<H\u0000¢\u0006\u0002\b=J\b\u0010>\u001a\u00020\u0003H\u0016J\b\u0010?\u001a\u00020\u0003H\u0002J\u0018\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u000206H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0011\u0010#\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b#\u0010\"R\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0011\u0010%\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0019¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010(\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0016¨\u0006F"}, d2 = {"Lcom/facebook/AccessToken;", "Landroid/os/Parcelable;", "accessToken", "", "applicationId", VungleConstants.KEY_USER_ID, "permissions", "", "declinedPermissions", "expiredPermissions", "accessTokenSource", "Lcom/facebook/AccessTokenSource;", "expirationTime", "Ljava/util/Date;", "lastRefreshTime", "dataAccessExpirationTime", "graphDomain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lcom/facebook/AccessTokenSource;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getApplicationId", "()Ljava/lang/String;", "getDataAccessExpirationTime", "()Ljava/util/Date;", "", "getDeclinedPermissions", "()Ljava/util/Set;", "getExpiredPermissions", "expires", "getExpires", "getGraphDomain", "isDataAccessExpired", "", "()Z", "isExpired", "isInstagramToken", "lastRefresh", "getLastRefresh", "getPermissions", "source", "getSource", "()Lcom/facebook/AccessTokenSource;", "token", "getToken", "getUserId", "appendPermissions", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "convertTokenSourceForGraphDomain", "tokenSource", "describeContents", "", "equals", "other", "", "hashCode", "toJSONObject", "Lorg/json/JSONObject;", "toJSONObject$facebook_core_release", InAppPurchaseConstants.METHOD_TO_STRING, "tokenToString", "writeToParcel", "dest", "flags", "AccessTokenCreationCallback", "AccessTokenRefreshCallback", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AccessToken implements Parcelable {

    @NotNull
    public static final String ACCESS_TOKEN_KEY = "access_token";

    @NotNull
    private static final String APPLICATION_ID_KEY = "application_id";

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AccessToken> CREATOR = null;
    private static final int CURRENT_JSON_FORMAT = 1;

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String DATA_ACCESS_EXPIRATION_TIME = "data_access_expiration_time";

    @NotNull
    private static final String DECLINED_PERMISSIONS_KEY = "declined_permissions";

    @NotNull
    private static final AccessTokenSource DEFAULT_ACCESS_TOKEN_SOURCE = null;

    @NotNull
    private static final Date DEFAULT_EXPIRATION_TIME = null;

    @NotNull
    public static final String DEFAULT_GRAPH_DOMAIN = "facebook";

    @NotNull
    private static final Date DEFAULT_LAST_REFRESH_TIME = null;

    @NotNull
    private static final String EXPIRED_PERMISSIONS_KEY = "expired_permissions";

    @NotNull
    private static final String EXPIRES_AT_KEY = "expires_at";

    @NotNull
    public static final String EXPIRES_IN_KEY = "expires_in";

    @NotNull
    public static final String GRAPH_DOMAIN = "graph_domain";

    @NotNull
    private static final String LAST_REFRESH_KEY = "last_refresh";

    @NotNull
    private static final Date MAX_DATE = null;

    @NotNull
    private static final String PERMISSIONS_KEY = "permissions";

    @NotNull
    private static final String SOURCE_KEY = "source";

    @NotNull
    private static final String TOKEN_KEY = "token";

    @NotNull
    public static final String USER_ID_KEY = "user_id";

    @NotNull
    private static final String VERSION_KEY = "version";

    @NotNull
    private final String applicationId;

    @NotNull
    private final Date dataAccessExpirationTime;

    @NotNull
    private final Set<String> declinedPermissions;

    @NotNull
    private final Set<String> expiredPermissions;

    @NotNull
    private final Date expires;

    @Nullable
    private final String graphDomain;

    @NotNull
    private final Date lastRefresh;

    @NotNull
    private final Set<String> permissions;

    @NotNull
    private final AccessTokenSource source;

    @NotNull
    private final String token;

    @NotNull
    private final String userId;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/facebook/AccessToken$AccessTokenCreationCallback;", "", "onError", "", "error", "Lcom/facebook/FacebookException;", "onSuccess", "token", "Lcom/facebook/AccessToken;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AccessTokenCreationCallback {
        void onError(@Nullable FacebookException r3);

        void onSuccess(@Nullable AccessToken r3);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/facebook/AccessToken$AccessTokenRefreshCallback;", "", "OnTokenRefreshFailed", "", "exception", "Lcom/facebook/FacebookException;", "OnTokenRefreshed", "accessToken", "Lcom/facebook/AccessToken;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AccessTokenRefreshCallback {
        void OnTokenRefreshFailed(@Nullable FacebookException r3);

        void OnTokenRefreshed(@Nullable AccessToken r3);
    }

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0000¢\u0006\u0002\b J<\u0010!\u001a\u0004\u0018\u00010\b2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0004H\u0002J\u0015\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,J\u0017\u0010-\u001a\u0004\u0018\u00010\b2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b.J \u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010(\u001a\u00020\u00042\u0006\u00103\u001a\u000204H\u0007J\u001f\u00105\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b6J\b\u00107\u001a\u000200H\u0007J\n\u00108\u001a\u0004\u0018\u00010\bH\u0007J'\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040#2\u0006\u0010$\u001a\u00020%2\b\u0010:\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0002\b;J\b\u0010<\u001a\u00020=H\u0007J\b\u0010>\u001a\u00020=H\u0007J\b\u0010?\u001a\u00020=H\u0007J\b\u0010@\u001a\u000200H\u0007J\u0012\u0010@\u001a\u0002002\b\u0010A\u001a\u0004\u0018\u00010BH\u0007J\u0012\u0010C\u001a\u0002002\b\u0010D\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/facebook/AccessToken$Companion;", "", "()V", "ACCESS_TOKEN_KEY", "", "APPLICATION_ID_KEY", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/AccessToken;", "CURRENT_JSON_FORMAT", "", "DATA_ACCESS_EXPIRATION_TIME", "DECLINED_PERMISSIONS_KEY", "DEFAULT_ACCESS_TOKEN_SOURCE", "Lcom/facebook/AccessTokenSource;", "DEFAULT_EXPIRATION_TIME", "Ljava/util/Date;", "DEFAULT_GRAPH_DOMAIN", "DEFAULT_LAST_REFRESH_TIME", "EXPIRED_PERMISSIONS_KEY", "EXPIRES_AT_KEY", "EXPIRES_IN_KEY", "GRAPH_DOMAIN", "LAST_REFRESH_KEY", "MAX_DATE", "PERMISSIONS_KEY", "SOURCE_KEY", "TOKEN_KEY", "USER_ID_KEY", "VERSION_KEY", "createExpired", "current", "createExpired$facebook_core_release", "createFromBundle", "requestedPermissions", "", "bundle", "Landroid/os/Bundle;", "source", "expirationBase", "applicationId", "createFromJSONObject", "jsonObject", "Lorg/json/JSONObject;", "createFromJSONObject$facebook_core_release", "createFromLegacyCache", "createFromLegacyCache$facebook_core_release", "createFromNativeLinkingIntent", "", "intent", "Landroid/content/Intent;", "accessTokenCallback", "Lcom/facebook/AccessToken$AccessTokenCreationCallback;", "createFromRefresh", "createFromRefresh$facebook_core_release", "expireCurrentAccessToken", "getCurrentAccessToken", "getPermissionsFromBundle", "key", "getPermissionsFromBundle$facebook_core_release", "isCurrentAccessTokenActive", "", "isDataAccessActive", "isLoggedInWithInstagram", "refreshCurrentAccessTokenAsync", "callback", "Lcom/facebook/AccessToken$AccessTokenRefreshCallback;", "setCurrentAccessToken", "accessToken", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ AccessToken access$createFromBundle(Companion r3, List r4, Bundle r5, AccessTokenSource r6, Date r7, String r8) {
            return r3.createFromBundle(r4, r5, r6, r7, r8);
        }

        private final AccessToken createFromBundle(List<String> r17, Bundle r18, AccessTokenSource r19, Date r20, String r21) {
            String r3 = r18.getString("access_token");
            if (r3 != null) goto L5;
            return null;
        L5:
            Date r10 = Utility.getBundleLongAsDate(r18, AccessToken.EXPIRES_IN_KEY, r20);
            if (r10 != null) goto L8;
            return null;
        L8:
            String r5 = r18.getString(AccessToken.USER_ID_KEY);
            if (r5 != null) goto L11;
            return null;
        L11:
            Date r12 = Utility.getBundleLongAsDate(r18, AccessToken.DATA_ACCESS_EXPIRATION_TIME, new Date(0));
            Collection r7 = null;
            Collection r8 = null;
            String r13 = null;
            return new AccessToken(r3, r21, r5, r17, r7, r8, r19, r10, new Date(), r12, r13, 1024, null);
        }

        @NotNull
        public final AccessToken createExpired$facebook_core_release(@NotNull AccessToken r16) {
            Intrinsics.h(r16, "current");
            String r12 = null;
            return new AccessToken(r16.getToken(), r16.getApplicationId(), r16.getUserId(), r16.getPermissions(), r16.getDeclinedPermissions(), r16.getExpiredPermissions(), r16.getSource(), new Date(), new Date(), r16.getDataAccessExpirationTime(), r12, 1024, null);
        }

        @JvmStatic
        @NotNull
        public final AccessToken createFromJSONObject$facebook_core_release(@NotNull JSONObject r15) throws JSONException {
            Intrinsics.h(r15, "jsonObject");
            if (r15.getInt("version") > 1) goto L11;
            String r3 = r15.getString("token");
            Date r9 = new Date(r15.getLong(AccessToken.EXPIRES_AT_KEY));
            JSONArray r4 = r15.getJSONArray("permissions");
            JSONArray r5 = r15.getJSONArray(AccessToken.DECLINED_PERMISSIONS_KEY);
            JSONArray r6 = r15.optJSONArray(AccessToken.EXPIRED_PERMISSIONS_KEY);
            Date r10 = new Date(r15.getLong(AccessToken.LAST_REFRESH_KEY));
            String r7 = r15.getString("source");
            Intrinsics.g(r7, "jsonObject.getString(SOURCE_KEY)");
            AccessTokenSource r8 = AccessTokenSource.valueOf(r7);
            String r11 = r15.getString(AccessToken.APPLICATION_ID_KEY);
            String r12 = r15.getString(AccessToken.USER_ID_KEY);
            Date r13 = new Date(r15.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME, 0));
            String r14 = JSONObjectExtensions.optStringOrNull(r15, "graph_domain");
            Intrinsics.g(r3, "token");
            Intrinsics.g(r11, "applicationId");
            Intrinsics.g(r12, VungleConstants.KEY_USER_ID);
            Intrinsics.g(r4, "permissionsArray");
            List<String> r16 = Utility.jsonArrayToStringList(r4);
            Intrinsics.g(r5, "declinedPermissionsArray");
            List<String> r17 = Utility.jsonArrayToStringList(r5);
            if (r6 != null) goto L7;
            Collection r18 = new ArrayList();
        L9:
            return new AccessToken(r3, r11, r12, r16, r17, r18, r8, r9, r10, r13, r14);
        L7:
            r18 = Utility.jsonArrayToStringList(r6);
            goto L9
        L11:
            throw new FacebookException("Unknown AccessToken serialization format.");
        }

        @JvmStatic
        @Nullable
        public final AccessToken createFromLegacyCache$facebook_core_release(@NotNull Bundle r22) {
            Intrinsics.h(r22, "bundle");
            List<String> r3 = getPermissionsFromBundle$facebook_core_release(r22, LegacyTokenHelper.PERMISSIONS_KEY);
            List<String> r4 = getPermissionsFromBundle$facebook_core_release(r22, LegacyTokenHelper.DECLINED_PERMISSIONS_KEY);
            List<String> r5 = getPermissionsFromBundle$facebook_core_release(r22, LegacyTokenHelper.EXPIRED_PERMISSIONS_KEY);
            LegacyTokenHelper.Companion r6 = LegacyTokenHelper.Companion;
            String r7 = r6.getApplicationId(r22);
            if (Utility.isNullOrEmpty(r7) == false) goto L5;
            r7 = FacebookSdk.getApplicationId();
        L5:
            String r9 = r7;
            String r8 = r6.getToken(r22);
            if (r8 != null) goto L8;
            return null;
        L8:
            JSONObject r10 = Utility.awaitGetGraphMeRequestWithCache(r8);
            if (r10 != null) goto L21;
            String r11 = null;
        L15:
            if (r9 != null) goto L17;
            return null;
        L17:
            if (r11 != null) goto L20;
            return null;
        L20:
            return new AccessToken(r8, r9, r11, r3, r4, r5, r6.getSource(r22), r6.getExpirationDate(r22), r6.getLastRefreshDate(r22), null, null, 1024, null);
        L21:
            r11 = r10.getString("id");     // Catch: JSONException -> L12
        L12:
            return null;
        }

        @JvmStatic
        public final void createFromNativeLinkingIntent(@NotNull Intent r7, @NotNull final String r8, @NotNull final AccessTokenCreationCallback r9) {
            Intrinsics.h(r7, "intent");
            Intrinsics.h(r8, "applicationId");
            Intrinsics.h(r9, "accessTokenCallback");
            if (r7.getExtras() != null) goto L6;
            r9.onError(new FacebookException("No extras found on intent"));
            return;
        L6:
            final Bundle r3 = new Bundle(r7.getExtras());
            String r10 = r3.getString("access_token");
            if (r10 != null) goto L9;
        L20:
            r9.onError(new FacebookException("No access token found on intent"));
            return;
        L9:
            if (r10.length() == 0) goto L20;
            String r4 = r3.getString(AccessToken.USER_ID_KEY);
            if (r4 == null) goto L18;
            if (r4.length() == 0) goto L18;
            r9.onSuccess(createFromBundle(null, r3, AccessTokenSource.FACEBOOK_APPLICATION_WEB, new Date(), r8));
            return;
        L18:
            Utility.getGraphMeRequestWithCacheAsync(r10, new AccessToken$Companion$createFromNativeLinkingIntent$1(r3, r9, r8));
        }

        @JvmStatic
        @SuppressLint({"FieldGetter"})
        @Nullable
        public final AccessToken createFromRefresh$facebook_core_release(@NotNull AccessToken r19, @NotNull Bundle r20) {
            Intrinsics.h(r19, "current");
            Intrinsics.h(r20, "bundle");
            if (r19.getSource() != AccessTokenSource.FACEBOOK_APPLICATION_WEB) goto L5;
        L11:
            Date r14 = Utility.getBundleLongAsDate(r20, AccessToken.EXPIRES_IN_KEY, new Date(0));
            String r7 = r20.getString("access_token");
            if (r7 != null) goto L14;
            return null;
        L14:
            String r17 = r20.getString("graph_domain");
            Date r16 = Utility.getBundleLongAsDate(r20, AccessToken.DATA_ACCESS_EXPIRATION_TIME, new Date(0));
            if (Utility.isNullOrEmpty(r7) == false) goto L18;
            return null;
        L18:
            return new AccessToken(r7, r19.getApplicationId(), r19.getUserId(), r19.getPermissions(), r19.getDeclinedPermissions(), r19.getExpiredPermissions(), r19.getSource(), r14, new Date(), r16, r17);
        L5:
            if (r19.getSource() == AccessTokenSource.FACEBOOK_APPLICATION_NATIVE) goto L11;
            if (r19.getSource() == AccessTokenSource.FACEBOOK_APPLICATION_SERVICE) goto L11;
            throw new FacebookException("Invalid token source: " + r19.getSource());
        }

        @JvmStatic
        public final void expireCurrentAccessToken() {
            AccessToken r3 = AccessTokenManager.Companion.getInstance().getCurrentAccessToken();
            if (r3 == null) goto L6;
            setCurrentAccessToken(createExpired$facebook_core_release(r3));
            return;
        }

        @JvmStatic
        @Nullable
        public final AccessToken getCurrentAccessToken() {
            return AccessTokenManager.Companion.getInstance().getCurrentAccessToken();
        }

        @JvmStatic
        @NotNull
        public final List<String> getPermissionsFromBundle$facebook_core_release(@NotNull Bundle r3, @Nullable String r4) {
            Intrinsics.h(r3, "bundle");
            ArrayList<String> r5 = r3.getStringArrayList(r4);
            if (r5 == null) goto L5;
            List<String> r6 = Collections.unmodifiableList(new ArrayList(r5));
            Intrinsics.g(r6, "{\n            Collection…Permissions))\n          }");
            return r6;
        L5:
            return CollectionsKt.n();
        }

        @JvmStatic
        public final boolean isCurrentAccessTokenActive() {
            AccessToken r3 = AccessTokenManager.Companion.getInstance().getCurrentAccessToken();
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.isExpired() == true) goto L10;
            return true;
        L10:
            return false;
        }

        @JvmStatic
        public final boolean isDataAccessActive() {
            AccessToken r3 = AccessTokenManager.Companion.getInstance().getCurrentAccessToken();
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.isDataAccessExpired() == true) goto L10;
            return true;
        L10:
            return false;
        }

        @JvmStatic
        public final boolean isLoggedInWithInstagram() {
            AccessToken r3 = AccessTokenManager.Companion.getInstance().getCurrentAccessToken();
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.isExpired() == false) goto L7;
            return false;
        L7:
            if (r3.isInstagramToken() == false) goto L13;
            return true;
        L13:
            return false;
        }

        @JvmStatic
        public final void refreshCurrentAccessTokenAsync() {
            AccessTokenManager.Companion.getInstance().refreshCurrentAccessToken(null);
        }

        @JvmStatic
        public final void setCurrentAccessToken(@Nullable AccessToken r3) {
            AccessTokenManager.Companion.getInstance().setCurrentAccessToken(r3);
        }

        private Companion() {
        }

        @JvmStatic
        public final void refreshCurrentAccessTokenAsync(@Nullable AccessTokenRefreshCallback r3) {
            AccessTokenManager.Companion.getInstance().refreshCurrentAccessToken(r3);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[AccessTokenSource.values().length];
            r3[AccessTokenSource.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[AccessTokenSource.CHROME_CUSTOM_TAB.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[AccessTokenSource.WEB_VIEW.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r3;
        }
    }

    static {
        Companion = new Companion(null);
        Date r3 = new Date(Long.MAX_VALUE);
        MAX_DATE = r3;
        DEFAULT_EXPIRATION_TIME = r3;
        DEFAULT_LAST_REFRESH_TIME = new Date();
        DEFAULT_ACCESS_TOKEN_SOURCE = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
        CREATOR = new AccessToken$Companion$CREATOR$1();
    }

    @JvmOverloads
    public AccessToken(@NotNull String r16, @NotNull String r17, @NotNull String r18, @Nullable Collection<String> r19, @Nullable Collection<String> r20, @Nullable Collection<String> r21, @Nullable AccessTokenSource r22, @Nullable Date r23, @Nullable Date r24, @Nullable Date r25) {
        Intrinsics.h(r16, "accessToken");
        Intrinsics.h(r17, "applicationId");
        Intrinsics.h(r18, VungleConstants.KEY_USER_ID);
        String r12 = null;
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r12, 1024, null);
    }

    private final void appendPermissions(StringBuilder r3) {
        r3.append(" permissions:");
        r3.append("[");
        r3.append(TextUtils.join(", ", this.permissions));
        r3.append("]");
    }

    private final AccessTokenSource convertTokenSourceForGraphDomain(AccessTokenSource r3, String r4) {
        if (r4 != null) goto L4;
        return r3;
    L4:
        if (r4.equals(FacebookSdk.INSTAGRAM) == false) goto L19;
        int r5 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r5 == 1) goto L17;
        if (r5 == 2) goto L15;
        if (r5 == 3) goto L13;
        return r3;
    L13:
        return AccessTokenSource.INSTAGRAM_WEB_VIEW;
    L15:
        return AccessTokenSource.INSTAGRAM_CUSTOM_CHROME_TAB;
    L17:
        return AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
    L19:
        return r3;
    }

    @JvmStatic
    @NotNull
    public static final AccessToken createFromJSONObject$facebook_core_release(@NotNull JSONObject r3) throws JSONException {
        return Companion.createFromJSONObject$facebook_core_release(r3);
    }

    @JvmStatic
    @Nullable
    public static final AccessToken createFromLegacyCache$facebook_core_release(@NotNull Bundle r3) {
        return Companion.createFromLegacyCache$facebook_core_release(r3);
    }

    @JvmStatic
    public static final void createFromNativeLinkingIntent(@NotNull Intent r3, @NotNull String r4, @NotNull AccessTokenCreationCallback r5) {
        Companion.createFromNativeLinkingIntent(r3, r4, r5);
    }

    @JvmStatic
    @SuppressLint({"FieldGetter"})
    @Nullable
    public static final AccessToken createFromRefresh$facebook_core_release(@NotNull AccessToken r3, @NotNull Bundle r4) {
        return Companion.createFromRefresh$facebook_core_release(r3, r4);
    }

    @JvmStatic
    public static final void expireCurrentAccessToken() {
        Companion.expireCurrentAccessToken();
    }

    @JvmStatic
    @Nullable
    public static final AccessToken getCurrentAccessToken() {
        return Companion.getCurrentAccessToken();
    }

    @JvmStatic
    @NotNull
    public static final List<String> getPermissionsFromBundle$facebook_core_release(@NotNull Bundle r3, @Nullable String r4) {
        return Companion.getPermissionsFromBundle$facebook_core_release(r3, r4);
    }

    @JvmStatic
    public static final boolean isCurrentAccessTokenActive() {
        return Companion.isCurrentAccessTokenActive();
    }

    @JvmStatic
    public static final boolean isDataAccessActive() {
        return Companion.isDataAccessActive();
    }

    @JvmStatic
    public static final boolean isLoggedInWithInstagram() {
        return Companion.isLoggedInWithInstagram();
    }

    @JvmStatic
    public static final void refreshCurrentAccessTokenAsync() {
        Companion.refreshCurrentAccessTokenAsync();
    }

    @JvmStatic
    public static final void setCurrentAccessToken(@Nullable AccessToken r3) {
        Companion.setCurrentAccessToken(r3);
    }

    private final String tokenToString() {
        if (FacebookSdk.isLoggingBehaviorEnabled(LoggingBehavior.INCLUDE_ACCESS_TOKENS) == true) goto L5;
        return "ACCESS_TOKEN_REMOVED";
    L5:
        return this.token;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AccessToken) == true) goto L8;
        return false;
    L8:
        AccessToken r6 = (AccessToken) r5;
        if (Intrinsics.c(this.expires, r6.expires) == true) goto L11;
    L36:
        return false;
    L11:
        if (Intrinsics.c(this.permissions, r6.permissions) == false) goto L36;
        if (Intrinsics.c(this.declinedPermissions, r6.declinedPermissions) == false) goto L36;
        if (Intrinsics.c(this.expiredPermissions, r6.expiredPermissions) == false) goto L36;
        if (Intrinsics.c(this.token, r6.token) == false) goto L36;
        if (this.source != r6.source) goto L36;
        if (Intrinsics.c(this.lastRefresh, r6.lastRefresh) == false) goto L36;
        if (Intrinsics.c(this.applicationId, r6.applicationId) == false) goto L36;
        if (Intrinsics.c(this.userId, r6.userId) == false) goto L36;
        if (Intrinsics.c(this.dataAccessExpirationTime, r6.dataAccessExpirationTime) == false) goto L36;
        String r3 = this.graphDomain;
        String r7 = r6.graphDomain;
        if (r3 != null) goto L33;
        if (r7 != null) goto L32;
        boolean r8 = true;
    L34:
        if (r8 == false) goto L36;
        return true;
    L32:
        r8 = false;
        goto L34
    L33:
        r8 = Intrinsics.c(r3, r7);
        goto L34
    }

    @NotNull
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final Date getDataAccessExpirationTime() {
        return this.dataAccessExpirationTime;
    }

    @NotNull
    public final Set<String> getDeclinedPermissions() {
        return this.declinedPermissions;
    }

    @NotNull
    public final Set<String> getExpiredPermissions() {
        return this.expiredPermissions;
    }

    @NotNull
    public final Date getExpires() {
        return this.expires;
    }

    @Nullable
    public final String getGraphDomain() {
        return this.graphDomain;
    }

    @NotNull
    public final Date getLastRefresh() {
        return this.lastRefresh;
    }

    @NotNull
    public final Set<String> getPermissions() {
        return this.permissions;
    }

    @NotNull
    public final AccessTokenSource getSource() {
        return this.source;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int r3 = (((((((((((((((((((527 + this.expires.hashCode()) * 31) + this.permissions.hashCode()) * 31) + this.declinedPermissions.hashCode()) * 31) + this.expiredPermissions.hashCode()) * 31) + this.token.hashCode()) * 31) + this.source.hashCode()) * 31) + this.lastRefresh.hashCode()) * 31) + this.applicationId.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.dataAccessExpirationTime.hashCode()) * 31;
        String r4 = this.graphDomain;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    public final boolean isDataAccessExpired() {
        return new Date().after(this.dataAccessExpirationTime);
    }

    public final boolean isExpired() {
        return new Date().after(this.expires);
    }

    public final boolean isInstagramToken() {
        String r3 = this.graphDomain;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(FacebookSdk.INSTAGRAM) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() throws JSONException {
        JSONObject r3 = new JSONObject();
        r3.put("version", 1);
        r3.put("token", this.token);
        r3.put(EXPIRES_AT_KEY, this.expires.getTime());
        r3.put("permissions", new JSONArray(this.permissions));
        r3.put(DECLINED_PERMISSIONS_KEY, new JSONArray(this.declinedPermissions));
        r3.put(EXPIRED_PERMISSIONS_KEY, new JSONArray(this.expiredPermissions));
        r3.put(LAST_REFRESH_KEY, this.lastRefresh.getTime());
        r3.put("source", this.source.name());
        r3.put(APPLICATION_ID_KEY, this.applicationId);
        r3.put(USER_ID_KEY, this.userId);
        r3.put(DATA_ACCESS_EXPIRATION_TIME, this.dataAccessExpirationTime.getTime());
        String r4 = this.graphDomain;
        if (r4 == null) goto L5;
        r3.put("graph_domain", r4);
    L5:
        return r3;
    }

    @NotNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("{AccessToken");
        r3.append(" token:");
        r3.append(tokenToString());
        appendPermissions(r3);
        r3.append("}");
        String r4 = r3.toString();
        Intrinsics.g(r4, "builder.toString()");
        return r4;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.h(r3, "dest");
        r3.writeLong(this.expires.getTime());
        r3.writeStringList(new ArrayList(this.permissions));
        r3.writeStringList(new ArrayList(this.declinedPermissions));
        r3.writeStringList(new ArrayList(this.expiredPermissions));
        r3.writeString(this.token);
        r3.writeString(this.source.name());
        r3.writeLong(this.lastRefresh.getTime());
        r3.writeString(this.applicationId);
        r3.writeString(this.userId);
        r3.writeLong(this.dataAccessExpirationTime.getTime());
        r3.writeString(this.graphDomain);
    }

    public /* synthetic */ AccessToken(String r14, String r15, String r16, Collection r17, Collection r18, Collection r19, AccessTokenSource r20, Date r21, Date r22, Date r23, String r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & 1024) == 0) goto L6;
        String r12 = DEFAULT_GRAPH_DOMAIN;
    L7:
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r12);
        return;
    L6:
        r12 = r24;
        goto L7
    }

    @JvmStatic
    public static final void refreshCurrentAccessTokenAsync(@Nullable AccessTokenRefreshCallback r3) {
        Companion.refreshCurrentAccessTokenAsync(r3);
    }

    @JvmOverloads
    public AccessToken(@NotNull String r4, @NotNull String r5, @NotNull String r6, @Nullable Collection<String> r7, @Nullable Collection<String> r8, @Nullable Collection<String> r9, @Nullable AccessTokenSource r10, @Nullable Date r11, @Nullable Date r12, @Nullable Date r13, @Nullable String r14) {
        Intrinsics.h(r4, "accessToken");
        Intrinsics.h(r5, "applicationId");
        Intrinsics.h(r6, VungleConstants.KEY_USER_ID);
        Validate.notEmpty(r4, "accessToken");
        Validate.notEmpty(r5, "applicationId");
        Validate.notEmpty(r6, VungleConstants.KEY_USER_ID);
        if (r11 != null) goto L5;
        r11 = DEFAULT_EXPIRATION_TIME;
    L5:
        this.expires = r11;
        if (r7 == null) goto L8;
        HashSet r15 = new HashSet(r7);
    L9:
        Set<String> r16 = Collections.unmodifiableSet(r15);
        Intrinsics.g(r16, "unmodifiableSet(if (perm…missions) else HashSet())");
        this.permissions = r16;
        if (r8 == null) goto L12;
        HashSet r17 = new HashSet(r8);
    L13:
        Set<String> r18 = Collections.unmodifiableSet(r17);
        Intrinsics.g(r18, "unmodifiableSet(\n       …missions) else HashSet())");
        this.declinedPermissions = r18;
        if (r9 == null) goto L16;
        HashSet r19 = new HashSet(r9);
    L17:
        Set<String> r20 = Collections.unmodifiableSet(r19);
        Intrinsics.g(r20, "unmodifiableSet(\n       …missions) else HashSet())");
        this.expiredPermissions = r20;
        this.token = r4;
        if (r10 != null) goto L20;
        r10 = DEFAULT_ACCESS_TOKEN_SOURCE;
    L20:
        this.source = convertTokenSourceForGraphDomain(r10, r14);
        if (r12 != null) goto L23;
        r12 = DEFAULT_LAST_REFRESH_TIME;
    L23:
        this.lastRefresh = r12;
        this.applicationId = r5;
        this.userId = r6;
        if (r13 != null) goto L26;
    L28:
        r13 = DEFAULT_EXPIRATION_TIME;
    L29:
        this.dataAccessExpirationTime = r13;
        if (r14 != null) goto L32;
        r14 = DEFAULT_GRAPH_DOMAIN;
    L32:
        this.graphDomain = r14;
        return;
    L26:
        if (r13.getTime() == 0) goto L28;
    L16:
        r19 = new HashSet();
        goto L17
    L12:
        r17 = new HashSet();
        goto L13
    L8:
        r15 = new HashSet();
        goto L9
    }

    public AccessToken(@NotNull Parcel r4) {
        Intrinsics.h(r4, "parcel");
        this.expires = new Date(r4.readLong());
        ArrayList r3 = new ArrayList();
        r4.readStringList(r3);
        Set<String> r5 = Collections.unmodifiableSet(new HashSet(r3));
        Intrinsics.g(r5, "unmodifiableSet(HashSet(permissionsList))");
        this.permissions = r5;
        r3.clear();
        r4.readStringList(r3);
        Set<String> r6 = Collections.unmodifiableSet(new HashSet(r3));
        Intrinsics.g(r6, "unmodifiableSet(HashSet(permissionsList))");
        this.declinedPermissions = r6;
        r3.clear();
        r4.readStringList(r3);
        Set<String> r7 = Collections.unmodifiableSet(new HashSet(r3));
        Intrinsics.g(r7, "unmodifiableSet(HashSet(permissionsList))");
        this.expiredPermissions = r7;
        this.token = Validate.notNullOrEmpty(r4.readString(), "token");
        String r8 = r4.readString();
        if (r8 == null) goto L5;
        AccessTokenSource r9 = AccessTokenSource.valueOf(r8);
    L6:
        this.source = r9;
        this.lastRefresh = new Date(r4.readLong());
        this.applicationId = Validate.notNullOrEmpty(r4.readString(), "applicationId");
        this.userId = Validate.notNullOrEmpty(r4.readString(), VungleConstants.KEY_USER_ID);
        this.dataAccessExpirationTime = new Date(r4.readLong());
        this.graphDomain = r4.readString();
        return;
    L5:
        r9 = DEFAULT_ACCESS_TOKEN_SOURCE;
        goto L6
    }
}
