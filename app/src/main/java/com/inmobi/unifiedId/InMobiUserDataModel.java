package com.inmobi.unifiedId;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJR\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\fR7\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUserDataModel;", "", "Lcom/inmobi/unifiedId/InMobiUserDataTypes;", "phoneNumber", "emailId", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "extras", "<init>", "(Lcom/inmobi/unifiedId/InMobiUserDataTypes;Lcom/inmobi/unifiedId/InMobiUserDataTypes;Ljava/util/HashMap;)V", "component1", "()Lcom/inmobi/unifiedId/InMobiUserDataTypes;", "component2", "component3", "()Ljava/util/HashMap;", "copy", "(Lcom/inmobi/unifiedId/InMobiUserDataTypes;Lcom/inmobi/unifiedId/InMobiUserDataTypes;Ljava/util/HashMap;)Lcom/inmobi/unifiedId/InMobiUserDataModel;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/inmobi/unifiedId/InMobiUserDataTypes;", "getPhoneNumber", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getEmailId", "c", "Ljava/util/HashMap;", "getExtras", "Builder", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiUserDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InMobiUserDataTypes f49786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InMobiUserDataTypes f49787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f49788c;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u0006J5\u0010\u000b\u001a\u00020\u00002&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUserDataModel$Builder;", "", "<init>", "()V", "Lcom/inmobi/unifiedId/InMobiUserDataTypes;", "phoneNumber", "(Lcom/inmobi/unifiedId/InMobiUserDataTypes;)Lcom/inmobi/unifiedId/InMobiUserDataModel$Builder;", "emailId", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "extras", "(Ljava/util/HashMap;)Lcom/inmobi/unifiedId/InMobiUserDataModel$Builder;", "Lcom/inmobi/unifiedId/InMobiUserDataModel;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/inmobi/unifiedId/InMobiUserDataModel;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InMobiUserDataTypes f49789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public InMobiUserDataTypes f49790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HashMap f49791c;

        public Builder() {
        }

        @NotNull
        public final InMobiUserDataModel build() {
            return new InMobiUserDataModel(this.f49789a, this.f49790b, this.f49791c);
        }

        @NotNull
        public final Builder emailId(@Nullable InMobiUserDataTypes r3) {
            this.f49790b = r3;
            return this;
        }

        @NotNull
        public final Builder extras(@Nullable HashMap<String, String> r3) {
            this.f49791c = r3;
            return this;
        }

        @NotNull
        public final Builder phoneNumber(@Nullable InMobiUserDataTypes r3) {
            this.f49789a = r3;
            return this;
        }
    }

    public InMobiUserDataModel(@Nullable InMobiUserDataTypes r3, @Nullable InMobiUserDataTypes r4, @Nullable HashMap<String, String> r5) {
        this.f49786a = r3;
        this.f49787b = r4;
        this.f49788c = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InMobiUserDataModel copy$default(InMobiUserDataModel r3, InMobiUserDataTypes r4, InMobiUserDataTypes r5, HashMap r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.f49786a;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.f49787b;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.f49788c;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @Nullable
    public final InMobiUserDataTypes component1() {
        return this.f49786a;
    }

    @Nullable
    public final InMobiUserDataTypes component2() {
        return this.f49787b;
    }

    @Nullable
    public final HashMap<String, String> component3() {
        return this.f49788c;
    }

    @NotNull
    public final InMobiUserDataModel copy(@Nullable InMobiUserDataTypes r3, @Nullable InMobiUserDataTypes r4, @Nullable HashMap<String, String> r5) {
        return new InMobiUserDataModel(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InMobiUserDataModel) == true) goto L8;
        return false;
    L8:
        InMobiUserDataModel r6 = (InMobiUserDataModel) r5;
        if (Intrinsics.c(this.f49786a, r6.f49786a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f49787b, r6.f49787b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f49788c, r6.f49788c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final InMobiUserDataTypes getEmailId() {
        return this.f49787b;
    }

    @Nullable
    public final HashMap<String, String> getExtras() {
        return this.f49788c;
    }

    @Nullable
    public final InMobiUserDataTypes getPhoneNumber() {
        return this.f49786a;
    }

    public int hashCode() {
        InMobiUserDataTypes r3 = this.f49786a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        InMobiUserDataTypes r7 = this.f49787b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        HashMap r10 = this.f49788c;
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
        return "InMobiUserDataModel(phoneNumber=" + this.f49786a + ", emailId=" + this.f49787b + ", extras=" + this.f49788c + ")";
    }
}
