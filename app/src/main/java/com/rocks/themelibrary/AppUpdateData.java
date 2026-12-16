package com.rocks.themelibrary;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006)"}, d2 = {"Lcom/rocks/themelibrary/AppUpdateData;", "", "app_version", "", "app_version_name", "", "main_heading", "sub_heading", "sub_head1", "sub_head2", "sub_head3", "sub_head4", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApp_version", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getApp_version_name", "()Ljava/lang/String;", "getMain_heading", "getSub_heading", "getSub_head1", "getSub_head2", "getSub_head3", "getSub_head4", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/rocks/themelibrary/AppUpdateData;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppUpdateData {

    @Nullable
    private final Long app_version;

    @Nullable
    private final String app_version_name;

    @Nullable
    private final String main_heading;

    @Nullable
    private final String sub_head1;

    @Nullable
    private final String sub_head2;

    @Nullable
    private final String sub_head3;

    @Nullable
    private final String sub_head4;

    @Nullable
    private final String sub_heading;

    public AppUpdateData() {
        Long r3 = null;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        this(r3, r4, r5, r6, r7, r8, r9, r10, 255, null);
    }

    public static /* synthetic */ AppUpdateData copy$default(AppUpdateData r3, Long r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L6;
        r4 = r3.app_version;
    L6:
        if ((r12 & 2) == 0) goto L9;
        r5 = r3.app_version_name;
    L9:
        if ((r12 & 4) == 0) goto L12;
        r6 = r3.main_heading;
    L12:
        if ((r12 & 8) == 0) goto L15;
        r7 = r3.sub_heading;
    L15:
        if ((r12 & 16) == 0) goto L18;
        r8 = r3.sub_head1;
    L18:
        if ((r12 & 32) == 0) goto L21;
        r9 = r3.sub_head2;
    L21:
        if ((r12 & 64) == 0) goto L24;
        r10 = r3.sub_head3;
    L24:
        if ((r12 & 128) == 0) goto L26;
        r11 = r3.sub_head4;
    L26:
        String r14 = r10;
        String r15 = r11;
        String r16 = r8;
        String r17 = r9;
        String r18 = r6;
        String r19 = r7;
        return r3.copy(r4, r5, r18, r19, r16, r17, r14, r15);
    }

    @Nullable
    public final Long component1() {
        return this.app_version;
    }

    @Nullable
    public final String component2() {
        return this.app_version_name;
    }

    @Nullable
    public final String component3() {
        return this.main_heading;
    }

    @Nullable
    public final String component4() {
        return this.sub_heading;
    }

    @Nullable
    public final String component5() {
        return this.sub_head1;
    }

    @Nullable
    public final String component6() {
        return this.sub_head2;
    }

    @Nullable
    public final String component7() {
        return this.sub_head3;
    }

    @Nullable
    public final String component8() {
        return this.sub_head4;
    }

    @NotNull
    public final AppUpdateData copy(@Nullable Long r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17) {
        return new AppUpdateData(r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AppUpdateData) == true) goto L8;
        return false;
    L8:
        AppUpdateData r6 = (AppUpdateData) r5;
        if (Intrinsics.c(this.app_version, r6.app_version) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.app_version_name, r6.app_version_name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.main_heading, r6.main_heading) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.sub_heading, r6.sub_heading) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.sub_head1, r6.sub_head1) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.sub_head2, r6.sub_head2) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.sub_head3, r6.sub_head3) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.sub_head4, r6.sub_head4) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @Nullable
    public final Long getApp_version() {
        return this.app_version;
    }

    @Nullable
    public final String getApp_version_name() {
        return this.app_version_name;
    }

    @Nullable
    public final String getMain_heading() {
        return this.main_heading;
    }

    @Nullable
    public final String getSub_head1() {
        return this.sub_head1;
    }

    @Nullable
    public final String getSub_head2() {
        return this.sub_head2;
    }

    @Nullable
    public final String getSub_head3() {
        return this.sub_head3;
    }

    @Nullable
    public final String getSub_head4() {
        return this.sub_head4;
    }

    @Nullable
    public final String getSub_heading() {
        return this.sub_heading;
    }

    public int hashCode() {
        Long r3 = this.app_version;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.app_version_name;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.main_heading;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.sub_heading;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.sub_head1;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.sub_head2;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        String r22 = this.sub_head3;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.sub_head4;
        if (r25 == null) goto L35;
        r4 = r25.hashCode();
    L35:
        return r24 + r4;
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "AppUpdateData(app_version=" + this.app_version + ", app_version_name=" + this.app_version_name + ", main_heading=" + this.main_heading + ", sub_heading=" + this.sub_heading + ", sub_head1=" + this.sub_head1 + ", sub_head2=" + this.sub_head2 + ", sub_head3=" + this.sub_head3 + ", sub_head4=" + this.sub_head4 + ")";
    }

    public AppUpdateData(@Nullable Long r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10) {
        this.app_version = r3;
        this.app_version_name = r4;
        this.main_heading = r5;
        this.sub_heading = r6;
        this.sub_head1 = r7;
        this.sub_head2 = r8;
        this.sub_head3 = r9;
        this.sub_head4 = r10;
    }

    public /* synthetic */ AppUpdateData(Long r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, int r11, DefaultConstructorMarker r12) {
        if ((r11 & 1) == 0) goto L6;
        r3 = 0L;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r4 = "";
    L9:
        if ((r11 & 4) == 0) goto L12;
        r5 = "";
    L12:
        if ((r11 & 8) == 0) goto L15;
        r6 = "";
    L15:
        if ((r11 & 16) == 0) goto L18;
        r7 = "";
    L18:
        if ((r11 & 32) == 0) goto L21;
        r8 = "";
    L21:
        if ((r11 & 64) == 0) goto L24;
        r9 = "";
    L24:
        if ((r11 & 128) == 0) goto L26;
        String r13 = "";
    L27:
        this(r3, r4, r5, r6, r7, r8, r9, r13);
        return;
    L26:
        r13 = r10;
        goto L27
    }
}
