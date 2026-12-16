package com.rareprob.core_pulgin.plugins.reward.data.local.entity;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Entity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.core_pulgin.plugins.reward.domain.model.RewardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Entity
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b<\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010 \"\u0004\b/\u00100R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b&\u0010 \"\u0004\b2\u00100R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b,\u0010 \"\u0004\b4\u00100R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010'\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010-\u001a\u0004\b8\u0010 \"\u0004\b9\u00100R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b:\u0010 \"\u0004\b;\u00100R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010-\u001a\u0004\b=\u0010 \"\u0004\b>\u00100R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010-\u001a\u0004\b5\u0010 \"\u0004\b@\u00100R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b?\u0010\"\"\u0004\bC\u0010DR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010'\u001a\u0004\b1\u0010)\"\u0004\bF\u0010+R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010-\u001a\u0004\b<\u0010 \"\u0004\bN\u00100R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010'\u001a\u0004\b3\u0010)\"\u0004\bO\u0010+R\"\u0010\u0014\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010H\u001a\u0004\bE\u0010J\"\u0004\bP\u0010LR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\bM\u0010)\"\u0004\bQ\u0010+R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010'\u001a\u0004\bA\u0010)\"\u0004\bR\u0010+R\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010'\u001a\u0004\bS\u0010)\"\u0004\bT\u0010+R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010'\u001a\u0004\bG\u0010)\"\u0004\bV\u0010+R\"\u0010\u0019\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010H\u001a\u0004\bU\u0010J\"\u0004\bW\u0010L¨\u0006X"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;", "", "", "taskId", "", "title", "actionButtonCaption", "ctaBgColor", "rewardCoins", "rewardIcon", "taskIcon", "taskIconBgColor", "launchTargetScreenAction", "", "sortSequence", "durationOrFileCount", "", "isRewardClaimed", "rewardType", "earnedCoins", "taskCompletionStatus", "taskDurationOrFileCount", "taskAssignedDate", "watchedDurationOrFilesOperatedCount", "taskCompletionTime", "isCoinAnimComplete", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZLjava/lang/String;JZJJJJZ)V", "Lcom/rareprob/core_pulgin/plugins/reward/domain/model/RewardItem;", "z", "()Lcom/rareprob/core_pulgin/plugins/reward/domain/model/RewardItem;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "p", "()J", "setTaskId", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_Q, "setTitle", "(Ljava/lang/String;)V", "c", "setActionButtonCaption", "d", "setCtaBgColor", "e", "f", "setRewardCoins", "g", "setRewardIcon", "n", "setTaskIcon", CmcdData.STREAMING_FORMAT_HLS, "o", "setTaskIconBgColor", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setLaunchTargetScreenAction", "j", "I", "setSortSequence", "(I)V", CampaignEx.JSON_KEY_AD_K, "setDurationOrFileCount", CmcdData.STREAM_TYPE_LIVE, "Z", "t", "()Z", "v", "(Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "setRewardType", "u", "w", "setTaskDurationOrFileCount", "setTaskAssignedDate", "r", "y", CmcdData.STREAMING_FORMAT_SS, "x", "setCoinAnimComplete", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f59383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f59386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f59387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f59388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f59389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f59390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f59391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f59392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f59393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f59394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f59395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f59396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f59398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f59399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f59400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f59401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f59402t;

    public RewardEntity(long r5, String r7, String r8, String r9, long r10, String r12, String r13, String r14, String r15, int r16, long r17, boolean r19, String r20, long r21, boolean r23, long r24, long r26, long r28, long r30, boolean r32) {
        Intrinsics.h(r7, "title");
        Intrinsics.h(r8, "actionButtonCaption");
        Intrinsics.h(r9, "ctaBgColor");
        Intrinsics.h(r12, "rewardIcon");
        Intrinsics.h(r13, "taskIcon");
        Intrinsics.h(r14, "taskIconBgColor");
        Intrinsics.h(r15, "launchTargetScreenAction");
        Intrinsics.h(r20, "rewardType");
        this.f59383a = r5;
        this.f59384b = r7;
        this.f59385c = r8;
        this.f59386d = r9;
        this.f59387e = r10;
        this.f59388f = r12;
        this.f59389g = r13;
        this.f59390h = r14;
        this.f59391i = r15;
        this.f59392j = r16;
        this.f59393k = r17;
        this.f59394l = r19;
        this.f59395m = r20;
        this.f59396n = r21;
        this.f59397o = r23;
        this.f59398p = r24;
        this.f59399q = r26;
        this.f59400r = r28;
        this.f59401s = r30;
        this.f59402t = r32;
    }

    public final String a() {
        return this.f59385c;
    }

    public final String b() {
        return this.f59386d;
    }

    public final long c() {
        return this.f59393k;
    }

    public final long d() {
        return this.f59396n;
    }

    public final String e() {
        return this.f59391i;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof RewardEntity) == true) goto L8;
        return false;
    L8:
        RewardEntity r9 = (RewardEntity) r8;
        if (this.f59383a == r9.f59383a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f59384b, r9.f59384b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f59385c, r9.f59385c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f59386d, r9.f59386d) == true) goto L21;
        return false;
    L21:
        if (this.f59387e == r9.f59387e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f59388f, r9.f59388f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f59389g, r9.f59389g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f59390h, r9.f59390h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f59391i, r9.f59391i) == true) goto L36;
        return false;
    L36:
        if (this.f59392j == r9.f59392j) goto L39;
        return false;
    L39:
        if (this.f59393k == r9.f59393k) goto L42;
        return false;
    L42:
        if (this.f59394l == r9.f59394l) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f59395m, r9.f59395m) == true) goto L48;
        return false;
    L48:
        if (this.f59396n == r9.f59396n) goto L51;
        return false;
    L51:
        if (this.f59397o == r9.f59397o) goto L54;
        return false;
    L54:
        if (this.f59398p == r9.f59398p) goto L57;
        return false;
    L57:
        if (this.f59399q == r9.f59399q) goto L60;
        return false;
    L60:
        if (this.f59400r == r9.f59400r) goto L63;
        return false;
    L63:
        if (this.f59401s == r9.f59401s) goto L66;
        return false;
    L66:
        if (this.f59402t == r9.f59402t) goto L68;
        return false;
    L68:
        return true;
    }

    public final long f() {
        return this.f59387e;
    }

    public final String g() {
        return this.f59388f;
    }

    public final String h() {
        return this.f59395m;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((Long.hashCode(this.f59383a) * 31) + this.f59384b.hashCode()) * 31) + this.f59385c.hashCode()) * 31) + this.f59386d.hashCode()) * 31) + Long.hashCode(this.f59387e)) * 31) + this.f59388f.hashCode()) * 31) + this.f59389g.hashCode()) * 31) + this.f59390h.hashCode()) * 31) + this.f59391i.hashCode()) * 31) + Integer.hashCode(this.f59392j)) * 31) + Long.hashCode(this.f59393k)) * 31) + Boolean.hashCode(this.f59394l)) * 31) + this.f59395m.hashCode()) * 31) + Long.hashCode(this.f59396n)) * 31) + Boolean.hashCode(this.f59397o)) * 31) + Long.hashCode(this.f59398p)) * 31) + Long.hashCode(this.f59399q)) * 31) + Long.hashCode(this.f59400r)) * 31) + Long.hashCode(this.f59401s)) * 31) + Boolean.hashCode(this.f59402t);
    }

    public final int i() {
        return this.f59392j;
    }

    public final long j() {
        return this.f59399q;
    }

    public final boolean k() {
        return this.f59397o;
    }

    public final long l() {
        return this.f59401s;
    }

    public final long m() {
        return this.f59398p;
    }

    public final String n() {
        return this.f59389g;
    }

    public final String o() {
        return this.f59390h;
    }

    public final long p() {
        return this.f59383a;
    }

    public final String q() {
        return this.f59384b;
    }

    public final long r() {
        return this.f59400r;
    }

    public final boolean s() {
        return this.f59402t;
    }

    public final boolean t() {
        return this.f59394l;
    }

    public String toString() {
        return "RewardEntity(taskId=" + this.f59383a + ", title=" + this.f59384b + ", actionButtonCaption=" + this.f59385c + ", ctaBgColor=" + this.f59386d + ", rewardCoins=" + this.f59387e + ", rewardIcon=" + this.f59388f + ", taskIcon=" + this.f59389g + ", taskIconBgColor=" + this.f59390h + ", launchTargetScreenAction=" + this.f59391i + ", sortSequence=" + this.f59392j + ", durationOrFileCount=" + this.f59393k + ", isRewardClaimed=" + this.f59394l + ", rewardType=" + this.f59395m + ", earnedCoins=" + this.f59396n + ", taskCompletionStatus=" + this.f59397o + ", taskDurationOrFileCount=" + this.f59398p + ", taskAssignedDate=" + this.f59399q + ", watchedDurationOrFilesOperatedCount=" + this.f59400r + ", taskCompletionTime=" + this.f59401s + ", isCoinAnimComplete=" + this.f59402t + ")";
    }

    public final void u(long r3) {
        this.f59396n = r3;
    }

    public final void v(boolean r3) {
        this.f59394l = r3;
    }

    public final void w(boolean r3) {
        this.f59397o = r3;
    }

    public final void x(long r3) {
        this.f59401s = r3;
    }

    public final void y(long r3) {
        this.f59400r = r3;
    }

    public final RewardItem z() {
        return new RewardItem(this.f59383a, this.f59384b, this.f59385c, this.f59386d, this.f59387e, this.f59388f, this.f59389g, this.f59390h, this.f59391i, this.f59392j, this.f59393k, this.f59395m, this.f59397o, this.f59394l, this.f59399q, this.f59401s, this.f59402t);
    }

    public /* synthetic */ RewardEntity(long r29, String r31, String r32, String r33, long r34, String r36, String r37, String r38, String r39, int r40, long r41, boolean r43, String r44, long r45, boolean r47, long r48, long r50, long r52, long r54, boolean r56, int r57, DefaultConstructorMarker r58) {
        if ((r57 & 1) == 0) goto L5;
        long r4 = 0;
    L6:
        String r6 = "";
        if ((r57 & 2) == 0) goto L9;
        String r3 = "";
    L11:
        if ((r57 & 4) == 0) goto L13;
        String r7 = "";
    L15:
        if ((r57 & 8) == 0) goto L17;
        String r8 = "";
    L19:
        if ((r57 & 16) == 0) goto L21;
        long r9 = 0;
    L23:
        if ((r57 & 32) == 0) goto L25;
        String r11 = "";
    L27:
        if ((r57 & 64) == 0) goto L29;
        String r12 = "";
    L31:
        if ((r57 & 128) == 0) goto L33;
        String r13 = "";
    L35:
        if ((r57 & 256) == 0) goto L37;
        String r14 = "";
    L39:
        if ((r57 & 512) == 0) goto L41;
        int r15 = 0;
    L43:
        if ((r57 & 1024) == 0) goto L45;
        long r5 = 0;
    L46:
        String r210 = r3;
        if ((r57 & 2048) == 0) goto L49;
        boolean r10 = false;
    L50:
        boolean r30 = r10;
        if ((r57 & 4096) != 0) goto L55;
        r6 = r44;
    L55:
        if ((r57 & 8192) == 0) goto L57;
        long r19 = 0;
    L59:
        if ((r57 & 16384) == 0) goto L61;
        boolean r16 = false;
    L63:
        if ((r57 & 32768) == 0) goto L65;
        long r21 = 0;
    L67:
        if ((r57 & 65536) == 0) goto L69;
        long r23 = 0;
    L71:
        if ((r57 & 131072) == 0) goto L73;
        long r25 = 0;
    L75:
        if ((r57 & 262144) == 0) goto L77;
        long r17 = 0;
    L79:
        if ((r57 & 524288) == 0) goto L82;
        boolean r59 = false;
    L83:
        this(r4, r210, r7, r8, r9, r11, r12, r13, r14, r15, r5, r30, r6, r19, r16, r21, r23, r25, r17, r59);
        return;
    L82:
        r59 = r56;
        goto L83
    L77:
        r17 = r54;
        goto L79
    L73:
        r25 = r52;
        goto L75
    L69:
        r23 = r50;
        goto L71
    L65:
        r21 = r48;
        goto L67
    L61:
        r16 = r47;
        goto L63
    L57:
        r19 = r45;
        goto L59
    L49:
        r10 = r43;
        goto L50
    L45:
        r5 = r41;
        goto L46
    L41:
        r15 = r40;
        goto L43
    L37:
        r14 = r39;
        goto L39
    L33:
        r13 = r38;
        goto L35
    L29:
        r12 = r37;
        goto L31
    L25:
        r11 = r36;
        goto L27
    L21:
        r9 = r34;
        goto L23
    L17:
        r8 = r33;
        goto L19
    L13:
        r7 = r32;
        goto L15
    L9:
        r3 = r31;
        goto L11
    L5:
        r4 = r29;
        goto L6
    }
}
