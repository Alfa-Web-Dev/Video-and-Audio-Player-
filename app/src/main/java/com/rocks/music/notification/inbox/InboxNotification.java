package com.rocks.music.notification.inbox;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Entity;
import androidx.room.Index;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Entity(indices = {@Index(unique = true, value = {"dedupe_key"}), @Index({"category"})}, tableName = "inbox_notification")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b-\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0001GB¯\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010+R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b'\u0010\u001a\"\u0004\b-\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010(\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010(\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010+R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010(\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010+R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010(\u001a\u0004\b!\u0010\u001a\"\u0004\b;\u0010+R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010(\u001a\u0004\b4\u0010\u001a\"\u0004\b<\u0010+R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010(\u001a\u0004\b,\u0010\u001a\"\u0004\b=\u0010+R\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u0010+R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\"\u001a\u0004\b.\u0010$\"\u0004\bE\u0010&R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010(\u001a\u0004\b1\u0010\u001a\"\u0004\bF\u0010+¨\u0006H"}, d2 = {"Lcom/rocks/music/notification/inbox/InboxNotification;", "", "", "id", "", "title", "body", "imageUrl", "iconUrl", "landingType", "landingValue", "toolbarTitle", "appVersion", "extra", "category", "source", "", "isRead", "createdAt", "dedupeKey", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;)V", "Lcom/rocks/music/notification/inbox/InboxCategory;", "o", "()Lcom/rocks/music/notification/inbox/InboxCategory;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", CmcdData.STREAMING_FORMAT_HLS, "()J", "r", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "setTitle", "(Ljava/lang/String;)V", "c", "setBody", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setImageUrl", "e", "g", "setIconUrl", "f", "j", "setLandingType", CampaignEx.JSON_KEY_AD_K, "setLandingValue", "n", "setToolbarTitle", "setAppVersion", "setExtra", "setCategory", CmcdData.STREAM_TYPE_LIVE, "setSource", "Z", "p", "()Z", CmcdData.STREAMING_FORMAT_SS, "(Z)V", CampaignEx.JSON_KEY_AD_Q, "setDedupeKey", "Companion", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InboxNotification {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Companion f67056p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f67057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f67058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f67059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f67060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f67061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f67062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f67063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f67064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f67065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f67066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f67067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f67068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f67069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f67070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f67071o;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/rocks/music/notification/inbox/InboxNotification$Companion;", "", "<init>", "()V", "SOURCE_PUSH", "", "SOURCE_LOCAL", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f67056p = new Companion(null);
    }

    public InboxNotification(long r5, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, String r15, String r16, String r17, boolean r18, long r19, String r21) {
        Intrinsics.h(r16, "category");
        Intrinsics.h(r17, "source");
        Intrinsics.h(r21, "dedupeKey");
        this.f67057a = r5;
        this.f67058b = r7;
        this.f67059c = r8;
        this.f67060d = r9;
        this.f67061e = r10;
        this.f67062f = r11;
        this.f67063g = r12;
        this.f67064h = r13;
        this.f67065i = r14;
        this.f67066j = r15;
        this.f67067k = r16;
        this.f67068l = r17;
        this.f67069m = r18;
        this.f67070n = r19;
        this.f67071o = r21;
    }

    public final String a() {
        return this.f67065i;
    }

    public final String b() {
        return this.f67059c;
    }

    public final String c() {
        return this.f67067k;
    }

    public final long d() {
        return this.f67070n;
    }

    public final String e() {
        return this.f67071o;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof InboxNotification) == true) goto L8;
        return false;
    L8:
        InboxNotification r9 = (InboxNotification) r8;
        if (this.f67057a == r9.f67057a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f67058b, r9.f67058b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f67059c, r9.f67059c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f67060d, r9.f67060d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f67061e, r9.f67061e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f67062f, r9.f67062f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f67063g, r9.f67063g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f67064h, r9.f67064h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f67065i, r9.f67065i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f67066j, r9.f67066j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f67067k, r9.f67067k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.f67068l, r9.f67068l) == true) goto L45;
        return false;
    L45:
        if (this.f67069m == r9.f67069m) goto L48;
        return false;
    L48:
        if (this.f67070n == r9.f67070n) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.f67071o, r9.f67071o) == true) goto L53;
        return false;
    L53:
        return true;
    }

    public final String f() {
        return this.f67066j;
    }

    public final String g() {
        return this.f67061e;
    }

    public final long h() {
        return this.f67057a;
    }

    public int hashCode() {
        int r3 = Long.hashCode(this.f67057a) * 31;
        String r4 = this.f67058b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f67059c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f67060d;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.f67061e;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        String r17 = this.f67062f;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        String r20 = this.f67063g;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (r19 + r21) * 31;
        String r23 = this.f67064h;
        if (r23 != null) goto L29;
        int r24 = 0;
    L30:
        int r25 = (r22 + r24) * 31;
        String r26 = this.f67065i;
        if (r26 != null) goto L33;
        int r27 = 0;
    L34:
        int r28 = (r25 + r27) * 31;
        String r29 = this.f67066j;
        if (r29 == null) goto L39;
        r5 = r29.hashCode();
    L39:
        return ((((((((((r28 + r5) * 31) + this.f67067k.hashCode()) * 31) + this.f67068l.hashCode()) * 31) + Boolean.hashCode(this.f67069m)) * 31) + Long.hashCode(this.f67070n)) * 31) + this.f67071o.hashCode();
    L33:
        r27 = r26.hashCode();
        goto L34
    L29:
        r24 = r23.hashCode();
        goto L30
    L25:
        r21 = r20.hashCode();
        goto L26
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String i() {
        return this.f67060d;
    }

    public final String j() {
        return this.f67062f;
    }

    public final String k() {
        return this.f67063g;
    }

    public final String l() {
        return this.f67068l;
    }

    public final String m() {
        return this.f67058b;
    }

    public final String n() {
        return this.f67064h;
    }

    public final InboxCategory o() {
        return InboxCategory.f67029a.b(this.f67067k);
    }

    public final boolean p() {
        return this.f67069m;
    }

    public final void q(long r3) {
        this.f67070n = r3;
    }

    public final void r(long r3) {
        this.f67057a = r3;
    }

    public final void s(boolean r3) {
        this.f67069m = r3;
    }

    public String toString() {
        return "InboxNotification(id=" + this.f67057a + ", title=" + this.f67058b + ", body=" + this.f67059c + ", imageUrl=" + this.f67060d + ", iconUrl=" + this.f67061e + ", landingType=" + this.f67062f + ", landingValue=" + this.f67063g + ", toolbarTitle=" + this.f67064h + ", appVersion=" + this.f67065i + ", extra=" + this.f67066j + ", category=" + this.f67067k + ", source=" + this.f67068l + ", isRead=" + this.f67069m + ", createdAt=" + this.f67070n + ", dedupeKey=" + this.f67071o + ")";
    }

    public /* synthetic */ InboxNotification(long r18, String r20, String r21, String r22, String r23, String r24, String r25, String r26, String r27, String r28, String r29, String r30, boolean r31, long r32, String r34, int r35, DefaultConstructorMarker r36) {
        if ((r35 & 1) == 0) goto L5;
        long r3 = 0;
    L6:
        String r4 = null;
        if ((r35 & 2) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r35 & 4) == 0) goto L13;
        String r6 = null;
    L15:
        if ((r35 & 8) == 0) goto L17;
        String r7 = null;
    L19:
        if ((r35 & 16) == 0) goto L21;
        String r8 = null;
    L23:
        if ((r35 & 32) == 0) goto L25;
        String r9 = null;
    L27:
        if ((r35 & 64) == 0) goto L29;
        String r10 = null;
    L31:
        if ((r35 & 128) == 0) goto L33;
        String r11 = null;
    L35:
        if ((r35 & 256) == 0) goto L37;
        String r12 = null;
    L39:
        if ((r35 & 512) != 0) goto L43;
        r4 = r28;
    L43:
        if ((r35 & 1024) == 0) goto L45;
        String r13 = "OTHER";
    L47:
        if ((r35 & 2048) == 0) goto L49;
        String r14 = "push";
    L51:
        if ((r35 & 4096) == 0) goto L53;
        boolean r15 = false;
    L55:
        if ((r35 & 8192) == 0) goto L57;
        long r16 = System.currentTimeMillis();
    L59:
        if ((r35 & 16384) == 0) goto L62;
        String r37 = "";
    L63:
        this(r3, r5, r6, r7, r8, r9, r10, r11, r12, r4, r13, r14, r15, r16, r37);
        return;
    L62:
        r37 = r34;
        goto L63
    L57:
        r16 = r32;
        goto L59
    L53:
        r15 = r31;
        goto L55
    L49:
        r14 = r30;
        goto L51
    L45:
        r13 = r29;
        goto L47
    L37:
        r12 = r27;
        goto L39
    L33:
        r11 = r26;
        goto L35
    L29:
        r10 = r25;
        goto L31
    L25:
        r9 = r24;
        goto L27
    L21:
        r8 = r23;
        goto L23
    L17:
        r7 = r22;
        goto L19
    L13:
        r6 = r21;
        goto L15
    L9:
        r5 = r20;
        goto L11
    L5:
        r3 = r18;
        goto L6
    }
}
