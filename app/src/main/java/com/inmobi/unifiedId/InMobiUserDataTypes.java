package com.inmobi.unifiedId;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUserDataTypes;", "", "md5", "", "sha1", "sha256", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "getSha1", "getSha256", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Builder", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiUserDataTypes {

    @Nullable
    private final String md5;

    @Nullable
    private final String sha1;

    @Nullable
    private final String sha256;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUserDataTypes$Builder;", "", "<init>", "()V", "", "md5", "(Ljava/lang/String;)Lcom/inmobi/unifiedId/InMobiUserDataTypes$Builder;", "sha1", "sha256", "Lcom/inmobi/unifiedId/InMobiUserDataTypes;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/inmobi/unifiedId/InMobiUserDataTypes;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f49792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f49793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f49794c;

        public Builder() {
        }

        @NotNull
        public final InMobiUserDataTypes build() {
            return new InMobiUserDataTypes(this.f49792a, this.f49793b, this.f49794c);
        }

        @NotNull
        public final Builder md5(@Nullable String r3) {
            this.f49792a = r3;
            return this;
        }

        @NotNull
        public final Builder sha1(@Nullable String r3) {
            this.f49793b = r3;
            return this;
        }

        @NotNull
        public final Builder sha256(@Nullable String r3) {
            this.f49794c = r3;
            return this;
        }
    }

    public InMobiUserDataTypes(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
        this.md5 = r3;
        this.sha1 = r4;
        this.sha256 = r5;
    }

    public static /* synthetic */ InMobiUserDataTypes copy$default(InMobiUserDataTypes r3, String r4, String r5, String r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.md5;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.sha1;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.sha256;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @Nullable
    public final String component1() {
        return this.md5;
    }

    @Nullable
    public final String component2() {
        return this.sha1;
    }

    @Nullable
    public final String component3() {
        return this.sha256;
    }

    @NotNull
    public final InMobiUserDataTypes copy(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
        return new InMobiUserDataTypes(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InMobiUserDataTypes) == true) goto L8;
        return false;
    L8:
        InMobiUserDataTypes r6 = (InMobiUserDataTypes) r5;
        if (Intrinsics.c(this.md5, r6.md5) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.sha1, r6.sha1) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.sha256, r6.sha256) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    public final String getSha1() {
        return this.sha1;
    }

    @Nullable
    public final String getSha256() {
        return this.sha256;
    }

    public int hashCode() {
        String r3 = this.md5;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.sha1;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.sha256;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "InMobiUserDataTypes(md5=" + this.md5 + ", sha1=" + this.sha1 + ", sha256=" + this.sha256 + ")";
    }
}
