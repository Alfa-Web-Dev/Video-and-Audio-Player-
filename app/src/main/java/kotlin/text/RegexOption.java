package kotlin.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bj\u0002\b\u000ej\u0002\b\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lkotlin/text/RegexOption;", "Lkotlin/text/FlagEnum;", "", "", "value", "mask", "<init>", "(Ljava/lang/String;III)V", "a", "I", "getValue", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "c", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum RegexOption extends Enum<RegexOption> implements FlagEnum {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RegexOption f90950c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RegexOption f90951d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RegexOption f90952e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final RegexOption f90953f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final RegexOption f90954g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RegexOption f90955h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final RegexOption f90956i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ RegexOption[] f90957j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f90958k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90960b;

    static {
        String r3 = "IGNORE_CASE";
        int r4 = 0;
        int r5 = 2;
        int r6 = 0;
        f90950c = new RegexOption(r3, r4, r5, r6, 2, null);
        String r7 = "MULTILINE";
        int r8 = 1;
        int r9 = 8;
        int r10 = 0;
        f90951d = new RegexOption(r7, r8, r9, r10, 2, null);
        String r11 = "LITERAL";
        int r12 = 2;
        int r13 = 16;
        int r14 = 0;
        f90952e = new RegexOption(r11, r12, r13, r14, 2, null);
        String r15 = "UNIX_LINES";
        int r16 = 3;
        int r17 = 1;
        int r18 = 0;
        f90953f = new RegexOption(r15, r16, r17, r18, 2, null);
        String r19 = "COMMENTS";
        int r20 = 4;
        int r21 = 4;
        int r22 = 0;
        f90954g = new RegexOption(r19, r20, r21, r22, 2, null);
        String r23 = "DOT_MATCHES_ALL";
        int r24 = 5;
        int r25 = 32;
        int r26 = 0;
        f90955h = new RegexOption(r23, r24, r25, r26, 2, null);
        String r27 = "CANON_EQ";
        int r28 = 6;
        int r29 = 128;
        int r110 = 0;
        f90956i = new RegexOption(r27, r28, r29, r110, 2, null);
        RegexOption[] r30 = h();
        f90957j = r30;
        f90958k = EnumEntriesKt.a(r30);
    }

    private RegexOption(String r3, int r4, int r5, int r6) {
        super(r3, r4);
        this.f90959a = r5;
        this.f90960b = r6;
    }

    private static final /* synthetic */ RegexOption[] h() {
        return new RegexOption[]{f90950c, f90951d, f90952e, f90953f, f90954g, f90955h, f90956i};
    }

    public static RegexOption valueOf(String r3) {
        return (RegexOption) Enum.valueOf(RegexOption.class, r3);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) f90957j.clone();
    }

    @Override // kotlin.text.FlagEnum
    public int d() {
        return this.f90960b;
    }

    @Override // kotlin.text.FlagEnum
    public int getValue() {
        return this.f90959a;
    }

    /* synthetic */ RegexOption(String r3, int r4, int r5, int r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 2) == 0) goto L5;
        r6 = r5;
    L5:
        this(r3, r4, r5, r6);
    }
}
