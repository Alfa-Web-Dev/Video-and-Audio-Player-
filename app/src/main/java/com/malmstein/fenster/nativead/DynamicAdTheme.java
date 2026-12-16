package com.malmstein.fenster.nativead;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001aj\u0002\b\u0017¨\u0006\u001f"}, d2 = {"Lcom/malmstein/fenster/nativead/DynamicAdTheme;", "", "", "mainColor", "gradientStart", "gradientEnd", "liteBgColor", "", "hue", "<init>", "(Ljava/lang/String;IIIIIF)V", "a", "I", "getMainColor", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getGradientStart", "c", "getGradientEnd", "d", "getLiteBgColor", "e", "F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()F", "Lcom/malmstein/fenster/nativead/AdThemeColors;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/malmstein/fenster/nativead/AdThemeColors;", "colors", "f", "g", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum DynamicAdTheme extends Enum<DynamicAdTheme> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DynamicAdTheme f50763f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DynamicAdTheme f50764g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DynamicAdTheme f50765h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final DynamicAdTheme f50766i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ DynamicAdTheme[] f50767j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f50768k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f50769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f50773e;

    static {
        f50763f = new DynamicAdTheme("PURPLE", 0, -7459358, -3902995, -7459358, -528130, 275.0f);
        f50764g = new DynamicAdTheme("ORANGE", 1, -38400, -18594, -38400, -3095, 28.0f);
        f50765h = new DynamicAdTheme("BLUE", 2, -14059009, -9517313, -14059009, -1182465, 215.0f);
        f50766i = new DynamicAdTheme("GREEN", 3, -16735420, -10495604, -16735420, -1312272, 140.0f);
        DynamicAdTheme[] r3 = d();
        f50767j = r3;
        f50768k = EnumEntriesKt.a(r3);
    }

    private DynamicAdTheme(String r3, int r4, int r5, int r6, int r7, int r8, float r9) {
        super(r3, r4);
        this.f50769a = r5;
        this.f50770b = r6;
        this.f50771c = r7;
        this.f50772d = r8;
        this.f50773e = r9;
    }

    private static final /* synthetic */ DynamicAdTheme[] d() {
        return new DynamicAdTheme[]{f50763f, f50764g, f50765h, f50766i};
    }

    public static DynamicAdTheme valueOf(String r3) {
        return (DynamicAdTheme) Enum.valueOf(DynamicAdTheme.class, r3);
    }

    public static DynamicAdTheme[] values() {
        return (DynamicAdTheme[]) f50767j.clone();
    }

    public final AdThemeColors h() {
        return new AdThemeColors(this.f50769a, this.f50770b, this.f50771c, this.f50772d);
    }

    public final float i() {
        return this.f50773e;
    }
}
