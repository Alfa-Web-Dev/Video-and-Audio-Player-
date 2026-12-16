package com.unity3d.ads.core.configuration;

import com.unity3d.services.core.misc.JsonStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\r\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0001\u0010\u0001\u0018\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u0001H\u0001H\u0086\b¢\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0001\u0010\u0001\u0018\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u0001H\u0001H\u0086\b¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/unity3d/ads/core/configuration/MetadataReader;", "T", "", "jsonStorage", "Lcom/unity3d/services/core/misc/JsonStorage;", "key", "", "<init>", "(Lcom/unity3d/services/core/misc/JsonStorage;Ljava/lang/String;)V", "getJsonStorage", "()Lcom/unity3d/services/core/misc/JsonStorage;", "getKey", "()Ljava/lang/String;", "read", "defaultValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "readAndDelete", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class MetadataReader<T> {

    @NotNull
    private final JsonStorage jsonStorage;

    @NotNull
    private final String key;

    public MetadataReader(@NotNull JsonStorage r3, @NotNull String r4) {
        Intrinsics.h(r3, "jsonStorage");
        Intrinsics.h(r4, "key");
        this.jsonStorage = r3;
        this.key = r4;
    }

    public static /* synthetic */ Object read$default(MetadataReader r3, Object r4, int r5, Object r6) {
        if (r6 != null) goto L12;
        if ((r5 & 1) == 0) goto L6;
        r4 = null;
    L6:
        Object r7 = r3.getJsonStorage().get(r3.getKey());
        if (r7 == null) goto L10;
        Intrinsics.n(3, "T");
        return r7;
    L10:
        return r4;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: read");
    }

    public static /* synthetic */ Object readAndDelete$default(MetadataReader r3, Object r4, int r5, Object r6) {
        if (r6 != null) goto L14;
        if ((r5 & 1) == 0) goto L6;
        r4 = null;
    L6:
        Object r7 = r3.getJsonStorage().get(r3.getKey());
        if (r7 == null) goto L10;
        Intrinsics.n(3, "T");
        r4 = r7;
    L10:
        if (r3.getJsonStorage().get(r3.getKey()) == null) goto L12;
        r3.getJsonStorage().delete(r3.getKey());
    L12:
        return r4;
    L14:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readAndDelete");
    }

    @NotNull
    public final JsonStorage getJsonStorage() {
        return this.jsonStorage;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final /* synthetic */ <T> T read(T r3) {
        T r4 = (T) getJsonStorage().get(getKey());
        if (r4 == null) goto L6;
        Intrinsics.n(3, "T");
        return r4;
    L6:
        return r3;
    }

    public final /* synthetic */ <T> T readAndDelete(T r3) {
        Object r4 = getJsonStorage().get(getKey());
        if (r4 == null) goto L6;
        Intrinsics.n(3, "T");
        r3 = (T) r4;
    L6:
        if (getJsonStorage().get(getKey()) == null) goto L8;
        getJsonStorage().delete(getKey());
    L8:
        return r3;
    }
}
