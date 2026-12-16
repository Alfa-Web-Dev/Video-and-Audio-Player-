package com.unity3d.ads.core.configuration;

import com.unity3d.services.core.misc.JsonStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\nJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/unity3d/ads/core/configuration/MediationTraitsMetadataReader;", "Lcom/unity3d/ads/core/configuration/MetadataReader;", "Lorg/json/JSONObject;", "jsonStorage", "Lcom/unity3d/services/core/misc/JsonStorage;", "<init>", "(Lcom/unity3d/services/core/misc/JsonStorage;)V", "getBooleanTrait", "", "key", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getStringTrait", "getLongTrait", "", "(Ljava/lang/String;)Ljava/lang/Long;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class MediationTraitsMetadataReader extends MetadataReader<JSONObject> {

    @NotNull
    public static final String BOLD_SDK_ENABLED = "boldSdkEnabled";

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String HTTP_CLIENT_FETCH_TIMEOUT_MS = "httpClientFetchTimeoutMs";

    @NotNull
    public static final String MEDIATION_TRAITS = "mediation.traits.value";

    @NotNull
    public static final String USE_HTTP_CLIENT = "useHttpClient";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/unity3d/ads/core/configuration/MediationTraitsMetadataReader$Companion;", "", "<init>", "()V", "MEDIATION_TRAITS", "", "BOLD_SDK_ENABLED", "USE_HTTP_CLIENT", "HTTP_CLIENT_FETCH_TIMEOUT_MS", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public MediationTraitsMetadataReader(@NotNull JsonStorage r3) {
        Intrinsics.h(r3, "jsonStorage");
        super(r3, MEDIATION_TRAITS);
    }

    @Nullable
    public final Boolean getBooleanTrait(@NotNull String r4) {
        Intrinsics.h(r4, "key");
        Object r3 = getJsonStorage().get(getKey());
        if (r3 != null) goto L5;
    L9:
        r3 = null;
    L10:
        JSONObject r5 = (JSONObject) r3;
        if (r5 != null) goto L13;
    L19:
        return null;
    L13:
        if (r5.has(r4) == true) goto L16;
        r5 = null;
    L16:
        if (r5 == null) goto L19;
        return Boolean.valueOf(r5.optBoolean(r4));
    L5:
        if ((r3 instanceof JSONObject) == true) goto L8;
        r3 = null;
    L8:
        if (r3 != null) goto L10;
        goto L9
    }

    @Nullable
    public final Long getLongTrait(@NotNull String r4) {
        Intrinsics.h(r4, "key");
        Object r3 = getJsonStorage().get(getKey());
        if (r3 != null) goto L5;
    L9:
        r3 = null;
    L10:
        JSONObject r5 = (JSONObject) r3;
        if (r5 != null) goto L13;
    L19:
        return null;
    L13:
        if (r5.has(r4) == true) goto L16;
        r5 = null;
    L16:
        if (r5 == null) goto L19;
        return Long.valueOf(r5.optLong(r4));
    L5:
        if ((r3 instanceof JSONObject) == true) goto L8;
        r3 = null;
    L8:
        if (r3 != null) goto L10;
        goto L9
    }

    @Nullable
    public final String getStringTrait(@NotNull String r4) {
        Intrinsics.h(r4, "key");
        Object r3 = getJsonStorage().get(getKey());
        if (r3 != null) goto L5;
    L9:
        r3 = null;
    L10:
        JSONObject r5 = (JSONObject) r3;
        if (r5 != null) goto L13;
    L19:
        return null;
    L13:
        if (r5.has(r4) == true) goto L16;
        r5 = null;
    L16:
        if (r5 == null) goto L19;
        return r5.optString(r4);
    L5:
        if ((r3 instanceof JSONObject) == true) goto L8;
        r3 = null;
    L8:
        if (r3 != null) goto L10;
        goto L9
    }
}
