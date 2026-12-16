package com.simplemobiletools.filemanager.pro.models;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.malmstein.fenster.model.BaseFile;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.simplemobiletools.commons.models.FileDirItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010.R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u0010.R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u0010)\"\u0004\b9\u0010:R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010$\u001a\u0004\bB\u0010\u0019\"\u0004\bC\u0010DR\"\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010$\u001a\u0004\bF\u0010\u0019\"\u0004\bG\u0010D¨\u0006H"}, d2 = {"Lcom/simplemobiletools/filemanager/pro/models/ListItem;", "Lcom/simplemobiletools/commons/models/FileDirItem;", "", "mPath", "mName", "", "mIsDirectory", "", "mChildren", "", "mSize", "mModified", "isSectionTitle", "Landroid/net/Uri;", "audioImageUri", "isSelected", "Lcom/malmstein/fenster/model/BaseFile$FileInfo;", "fileInfo", "positionInDuplicate", "groupNoInDuplicate", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZIJJZLandroid/net/Uri;ZLcom/malmstein/fenster/model/BaseFile$FileInfo;II)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "J", "setMPath", "(Ljava/lang/String;)V", "j", "I", "setMName", CampaignEx.JSON_KEY_AD_K, "Z", "getMIsDirectory", "()Z", CmcdData.STREAM_TYPE_LIVE, "getMChildren", CmcdData.OBJECT_TYPE_MANIFEST, "K", "()J", "n", "getMModified", "o", "N", "p", "Landroid/net/Uri;", "F", "()Landroid/net/Uri;", CampaignEx.JSON_KEY_AD_Q, "O", "R", "(Z)V", "r", "Lcom/malmstein/fenster/model/BaseFile$FileInfo;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Lcom/malmstein/fenster/model/BaseFile$FileInfo;", "setFileInfo", "(Lcom/malmstein/fenster/model/BaseFile$FileInfo;)V", CmcdData.STREAMING_FORMAT_SS, "L", "Q", "(I)V", "t", "H", "P", "file-manager_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListItem extends FileDirItem {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f79434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f79435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f79436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f79437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f79438m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f79439n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f79440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Uri f79441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f79442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BaseFile.FileInfo f79443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f79444s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f79445t;

    public /* synthetic */ ListItem(String r18, String r19, boolean r20, int r21, long r22, long r24, boolean r26, Uri r27, boolean r28, BaseFile.FileInfo r29, int r30, int r31, int r32, DefaultConstructorMarker r33) {
        if ((r32 & 2) == 0) goto L5;
        String r4 = "";
    L7:
        if ((r32 & 4) == 0) goto L9;
        boolean r5 = false;
    L11:
        if ((r32 & 8) == 0) goto L13;
        int r6 = 0;
    L14:
        long r7 = 0;
        if ((r32 & 16) == 0) goto L17;
        long r9 = 0;
    L19:
        if ((r32 & 32) != 0) goto L23;
        r7 = r24;
    L23:
        if ((r32 & 256) == 0) goto L25;
        boolean r13 = false;
    L27:
        if ((r32 & 512) == 0) goto L30;
        BaseFile.FileInfo r14 = null;
    L31:
        this(r18, r4, r5, r6, r9, r7, r26, r27, r13, r14, r30, r31);
        return;
    L30:
        r14 = r29;
        goto L31
    L25:
        r13 = r28;
        goto L27
    L17:
        r9 = r22;
        goto L19
    L13:
        r6 = r21;
        goto L14
    L9:
        r5 = r20;
        goto L11
    L5:
        r4 = r19;
        goto L7
    }

    public final Uri F() {
        return this.f79441p;
    }

    public final BaseFile.FileInfo G() {
        return this.f79443r;
    }

    public final int H() {
        return this.f79445t;
    }

    public final String I() {
        return this.f79435j;
    }

    public final String J() {
        return this.f79434i;
    }

    public final long K() {
        return this.f79438m;
    }

    public final int L() {
        return this.f79444s;
    }

    public final boolean N() {
        return this.f79440o;
    }

    public final boolean O() {
        return this.f79442q;
    }

    public final void P(int r3) {
        this.f79445t = r3;
    }

    public final void Q(int r3) {
        this.f79444s = r3;
    }

    public final void R(boolean r3) {
        this.f79442q = r3;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ListItem) == true) goto L8;
        return false;
    L8:
        ListItem r9 = (ListItem) r8;
        if (Intrinsics.c(this.f79434i, r9.f79434i) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f79435j, r9.f79435j) == true) goto L15;
        return false;
    L15:
        if (this.f79436k == r9.f79436k) goto L18;
        return false;
    L18:
        if (this.f79437l == r9.f79437l) goto L21;
        return false;
    L21:
        if (this.f79438m == r9.f79438m) goto L24;
        return false;
    L24:
        if (this.f79439n == r9.f79439n) goto L27;
        return false;
    L27:
        if (this.f79440o == r9.f79440o) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f79441p, r9.f79441p) == true) goto L33;
        return false;
    L33:
        if (this.f79442q == r9.f79442q) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f79443r, r9.f79443r) == true) goto L39;
        return false;
    L39:
        if (this.f79444s == r9.f79444s) goto L42;
        return false;
    L42:
        if (this.f79445t == r9.f79445t) goto L44;
        return false;
    L44:
        return true;
    }

    public int hashCode() {
        int r3 = ((((((((((((this.f79434i.hashCode() * 31) + this.f79435j.hashCode()) * 31) + Boolean.hashCode(this.f79436k)) * 31) + Integer.hashCode(this.f79437l)) * 31) + Long.hashCode(this.f79438m)) * 31) + Long.hashCode(this.f79439n)) * 31) + Boolean.hashCode(this.f79440o)) * 31;
        Uri r4 = this.f79441p;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 + r6) * 31) + Boolean.hashCode(this.f79442q)) * 31;
        BaseFile.FileInfo r8 = this.f79443r;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return ((((r7 + r5) * 31) + Integer.hashCode(this.f79444s)) * 31) + Integer.hashCode(this.f79445t);
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @Override // com.simplemobiletools.commons.models.FileDirItem
    public String toString() {
        return "ListItem(mPath=" + this.f79434i + ", mName=" + this.f79435j + ", mIsDirectory=" + this.f79436k + ", mChildren=" + this.f79437l + ", mSize=" + this.f79438m + ", mModified=" + this.f79439n + ", isSectionTitle=" + this.f79440o + ", audioImageUri=" + this.f79441p + ", isSelected=" + this.f79442q + ", fileInfo=" + this.f79443r + ", positionInDuplicate=" + this.f79444s + ", groupNoInDuplicate=" + this.f79445t + ")";
    }

    public ListItem(String r3, String r4, boolean r5, int r6, long r7, long r8, boolean r10, Uri r11, boolean r12, BaseFile.FileInfo r13, int r14, int r15) {
        Intrinsics.h(r3, "mPath");
        Intrinsics.h(r4, "mName");
        super(r3, r4, r5, r6, r7, r8);
        this.f79434i = r3;
        this.f79435j = r4;
        this.f79436k = r5;
        this.f79437l = r6;
        this.f79438m = r7;
        this.f79439n = r8;
        this.f79440o = r10;
        this.f79441p = r11;
        this.f79442q = r12;
        this.f79443r = r13;
        this.f79444s = r14;
        this.f79445t = r15;
    }
}
