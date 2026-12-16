package com.rocks.videostudio.engine;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.NativeProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0014\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/rocks/videostudio/engine/EffectSpec;", "", "id", "", "name", "shaderPath", "shaderSha256", NativeProtocol.WEB_DIALOG_PARAMS, "", "", "thumbUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getShaderPath", "getShaderSha256", "getParams", "()Ljava/util/Map;", "getThumbUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EffectSpec {

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @NotNull
    private final Map<String, float[]> params;

    @NotNull
    private final String shaderPath;

    @Nullable
    private final String shaderSha256;

    @Nullable
    private final String thumbUrl;

    public EffectSpec(@NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable String r6, @NotNull Map<String, float[]> r7, @Nullable String r8) {
        Intrinsics.h(r3, "id");
        Intrinsics.h(r4, "name");
        Intrinsics.h(r5, "shaderPath");
        Intrinsics.h(r7, NativeProtocol.WEB_DIALOG_PARAMS);
        this.id = r3;
        this.name = r4;
        this.shaderPath = r5;
        this.shaderSha256 = r6;
        this.params = r7;
        this.thumbUrl = r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EffectSpec copy$default(EffectSpec r3, String r4, String r5, String r6, String r7, Map r8, String r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.name;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.shaderPath;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.shaderSha256;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.params;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.thumbUrl;
    L20:
        Map r12 = r8;
        String r13 = r9;
        String r14 = r6;
        String r15 = r7;
        return r3.copy(r4, r5, r14, r15, r12, r13);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.shaderPath;
    }

    @Nullable
    public final String component4() {
        return this.shaderSha256;
    }

    @NotNull
    public final Map<String, float[]> component5() {
        return this.params;
    }

    @Nullable
    public final String component6() {
        return this.thumbUrl;
    }

    @NotNull
    public final EffectSpec copy(@NotNull String r9, @NotNull String r10, @NotNull String r11, @Nullable String r12, @NotNull Map<String, float[]> r13, @Nullable String r14) {
        Intrinsics.h(r9, "id");
        Intrinsics.h(r10, "name");
        Intrinsics.h(r11, "shaderPath");
        Intrinsics.h(r13, NativeProtocol.WEB_DIALOG_PARAMS);
        return new EffectSpec(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof EffectSpec) == true) goto L8;
        return false;
    L8:
        EffectSpec r6 = (EffectSpec) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r6.name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.shaderPath, r6.shaderPath) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.shaderSha256, r6.shaderSha256) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.params, r6.params) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.thumbUrl, r6.thumbUrl) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final Map<String, float[]> getParams() {
        return this.params;
    }

    @NotNull
    public final String getShaderPath() {
        return this.shaderPath;
    }

    @Nullable
    public final String getShaderSha256() {
        return this.shaderSha256;
    }

    @Nullable
    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    public int hashCode() {
        int r3 = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.shaderPath.hashCode()) * 31;
        String r4 = this.shaderSha256;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 + r6) * 31) + this.params.hashCode()) * 31;
        String r8 = this.thumbUrl;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "EffectSpec(id=" + this.id + ", name=" + this.name + ", shaderPath=" + this.shaderPath + ", shaderSha256=" + this.shaderSha256 + ", params=" + this.params + ", thumbUrl=" + this.thumbUrl + ")";
    }

    public /* synthetic */ EffectSpec(String r8, String r9, String r10, String r11, Map r12, String r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = null;
    L5:
        this(r8, r9, r10, r11, r12, r13);
    }
}
