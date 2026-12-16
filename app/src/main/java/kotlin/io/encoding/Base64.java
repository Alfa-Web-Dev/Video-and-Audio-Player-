package kotlin.io.encoding;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.webkit.Profile;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.AbstractList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0017\u0018\u0000 #2\u00020\u0001:\u000256B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010!J;\u0010\"\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0014J;\u0010#\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b#\u0010\u0014J7\u0010$\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b$\u0010\u0014J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0000¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b(\u0010\u001dJ'\u0010)\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b)\u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b-\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010.¨\u00067"}, d2 = {"Lkotlin/io/encoding/Base64;", "", "", "isUrlSafe", "isMimeScheme", "", "mimeLineLength", "Lkotlin/io/encoding/Base64$PaddingOption;", "paddingOption", "<init>", "(ZZILkotlin/io/encoding/Base64$PaddingOption;)V", "n", "()Z", "", "source", "destination", "destinationOffset", "startIndex", "endIndex", "e", "([B[BIII)I", "padIndex", "byteStart", CmcdData.STREAM_TYPE_LIVE, "([BIII)I", "", "c", "(I)V", "o", "([BII)I", "destinationSize", "capacityNeeded", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(III)V", CmcdData.STREAMING_FORMAT_HLS, "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sourceSize", "j", "(I)I", "g", "d", "a", "Z", "isUrlSafe$kotlin_stdlib", CmcdData.OBJECT_TYPE_MANIFEST, "I", CampaignEx.JSON_KEY_AD_K, "()I", "Lkotlin/io/encoding/Base64$PaddingOption;", "getPaddingOption$kotlin_stdlib", "()Lkotlin/io/encoding/Base64$PaddingOption;", "mimeGroupsPerLine", "PaddingOption", Profile.DEFAULT_PROFILE_NAME, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental
public class Base64 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Default f86488f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f86489g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Base64 f86490h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Base64 f86491i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Base64 f86492j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f86493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f86494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f86495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PaddingOption f86496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f86497e;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lkotlin/io/encoding/Base64$Default;", "Lkotlin/io/encoding/Base64;", "<init>", "()V", "", "mimeLineSeparatorSymbols", "[B", "p", "()[B", "", "bitsPerByte", "I", "bitsPerSymbol", "bytesPerGroup", "symbolsPerGroup", "", "padSymbol", "B", "lineLengthMime", "lineLengthPem", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends Base64 {
        public /* synthetic */ Default(DefaultConstructorMarker r3) {
            this();
        }

        public final byte[] p() {
            return Base64.a();
        }

        private Default() {
            boolean r3 = false;
            boolean r4 = false;
            int r5 = -1;
            super(r3, r4, r5, PaddingOption.f86498a, null);
        }
    }

    @SinceKotlin
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/io/encoding/Base64$PaddingOption;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final enum PaddingOption extends Enum<PaddingOption> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PaddingOption f86498a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PaddingOption f86499b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PaddingOption f86500c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final PaddingOption f86501d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ PaddingOption[] f86502e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f86503f = null;

        static {
            f86498a = new PaddingOption("PRESENT", 0);
            f86499b = new PaddingOption("ABSENT", 1);
            f86500c = new PaddingOption("PRESENT_OPTIONAL", 2);
            f86501d = new PaddingOption("ABSENT_OPTIONAL", 3);
            PaddingOption[] r3 = d();
            f86502e = r3;
            f86503f = EnumEntriesKt.a(r3);
        }

        private PaddingOption(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ PaddingOption[] d() {
            return new PaddingOption[]{f86498a, f86499b, f86500c, f86501d};
        }

        public static PaddingOption valueOf(String r3) {
            return (PaddingOption) Enum.valueOf(PaddingOption.class, r3);
        }

        public static PaddingOption[] values() {
            return (PaddingOption[]) f86502e.clone();
        }
    }

    static {
        f86488f = new Default(null);
        f86489g = new byte[]{13, 10};
        PaddingOption r3 = PaddingOption.f86498a;
        f86490h = new Base64(true, false, -1, r3);
        f86491i = new Base64(false, true, 76, r3);
        f86492j = new Base64(false, true, 64, r3);
    }

    public /* synthetic */ Base64(boolean r3, boolean r4, int r5, PaddingOption r6, DefaultConstructorMarker r7) {
        this(r3, r4, r5, r6);
    }

    public static final /* synthetic */ byte[] a() {
        return f86489g;
    }

    private final void b(int r5, int r6, int r7) {
        if (r6 < 0) goto L12;
        if (r6 > r5) goto L12;
        int r3 = r6 + r7;
        if (r3 < 0) goto L10;
        if (r3 > r5) goto L10;
        return;
    L10:
        throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + r6 + ", destination size: " + r5 + ", capacity needed: " + r7);
    L12:
        throw new IndexOutOfBoundsException("destination offset: " + r6 + ", destination size: " + r5);
    }

    private final void c(int r4) {
        if (this.f86496d == PaddingOption.f86499b) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + r4);
    }

    private final int e(byte[] r20, byte[] r21, int r22, int r23, int r24) {
        if (this.f86493a == false) goto L5;
        int[] r3 = Base64Kt.c();
    L6:
        int r5 = -8;
        int r9 = r22;
        int r6 = r23;
        int r7 = -8;
        int r8 = 0;
    L8:
        if (r6 >= r24) goto L30;
        if (r7 == r5) goto L11;
    L16:
        int r25 = 8;
        int r18 = 1;
    L17:
        int r4 = r20[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r10 = r3[r4];
        if (r10 >= 0) goto L26;
        if (r10 == (-2)) goto L20;
        if (this.f86494b == false) goto L24;
        r6 = r6 + 1;
    L15:
        r5 = -8;
        goto L8
    L24:
        StringBuilder r11 = new StringBuilder();
        r11.append("Invalid symbol '");
        r11.append((char) r4);
        r11.append("'(");
        String r12 = Integer.toString(r4, CharsKt.a(r25));
        Intrinsics.g(r12, "toString(...)");
        r11.append(r12);
        r11.append(") at index ");
        r11.append(r6);
        throw new IllegalArgumentException(r11.toString());
    L20:
        r6 = l(r20, r6, r24, r7);
        int r13 = r18;
    L31:
        if (r7 == (-2)) goto L50;
        if (r7 == (-8)) goto L40;
        if (r13 != 0) goto L40;
        if (this.f86496d != PaddingOption.f86498a) goto L40;
        throw new IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
    L40:
        if (r8 != 0) goto L48;
        int r14 = o(r20, r6, r24);
        if (r14 >= r24) goto L44;
        int r15 = r20[r14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        StringBuilder r16 = new StringBuilder();
        r16.append("Symbol '");
        r16.append((char) r15);
        r16.append("'(");
        String r17 = Integer.toString(r15, CharsKt.a(r25));
        Intrinsics.g(r17, "toString(...)");
        r16.append(r17);
        r16.append(") at index ");
        r16.append(r14 - 1);
        r16.append(" is prohibited after the pad character");
        throw new IllegalArgumentException(r16.toString());
    L44:
        return r9 - r22;
    L48:
        throw new IllegalArgumentException("The pad bits must be zeros");
    L50:
        throw new IllegalArgumentException("The last unit of input does not have enough bits");
    L26:
        r6 = r6 + 1;
        r8 = (r8 << 6) | r10;
        int r19 = r7 + 6;
        if (r19 < 0) goto L29;
        r21[r9] = (byte) (r8 >>> r19);
        r8 = r8 & ((r18 << r19) - 1);
        r7 = r7 - 2;
        r9 = r9 + 1;
        goto L15
    L29:
        r7 = r19;
        goto L15
    L11:
        if ((r6 + 3) >= r24) goto L16;
        r25 = 8;
        int r110 = r3[r20[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        int r26 = r3[r20[r6 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        r18 = 1;
        int r111 = r6 + 4;
        int r27 = r26 << 12;
        int r28 = ((r27 | (r110 << 18)) | (r3[r20[r6 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED] << 6)) | r3[r20[r6 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        if (r28 < 0) goto L17;
        r21[r9] = (byte) (r28 >> 16);
        int r29 = r9 + 2;
        r21[r9 + 1] = (byte) (r28 >> 8);
        r9 = r9 + 3;
        r21[r29] = (byte) r28;
        r6 = r111;
        goto L15
    L30:
        r25 = 8;
        r13 = 0;
        goto L31
    L5:
        r3 = Base64Kt.a();
        goto L6
    }

    private final int l(byte[] r3, int r4, int r5, int r6) {
        if (r6 == (-8)) goto L25;
        if (r6 != (-6)) goto L7;
        c(r4);
        return r4 + 1;
    L7:
        if (r6 != (-4)) goto L9;
        c(r4);
        int r7 = o(r3, r4 + 1, r5);
        if (r7 == r5) goto L21;
        if (r3[r7] != 61) goto L21;
        return r7 + 1;
    L21:
        throw new IllegalArgumentException("Missing one pad character at index " + r7);
    L9:
        if (r6 != (-2)) goto L13;
        return r4 + 1;
    L13:
        throw new IllegalStateException("Unreachable");
    L25:
        throw new IllegalArgumentException("Redundant pad character at index " + r4);
    }

    private final boolean n() {
        PaddingOption r3 = this.f86496d;
        if (r3 != PaddingOption.f86498a) goto L5;
        return true;
    L5:
        if (r3 == PaddingOption.f86500c) goto L11;
        return false;
    L11:
        return true;
    }

    private final int o(byte[] r3, int r4, int r5) {
        if (this.f86494b == true) goto L5;
        return r4;
    L5:
        if (r4 >= r5) goto L10;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (Base64Kt.a()[r6] != (-1)) goto L10;
        r4 = r4 + 1;
    L10:
        return r4;
    }

    public final void d(int r3, int r4, int r5) {
        AbstractList.f86191a.a(r4, r5, r3);
    }

    public final int f(byte[] r3, byte[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "source");
        Intrinsics.h(r4, "destination");
        d(r3.length, r6, r7);
        b(r4.length, r5, g(r3, r6, r7));
        return e(r3, r4, r5, r6, r7);
    }

    public final int g(byte[] r4, int r5, int r6) {
        Intrinsics.h(r4, "source");
        int r3 = r6 - r5;
        if (r3 != 0) goto L7;
        return 0;
    L7:
        if (r3 == 1) goto L27;
        if (this.f86494b == false) goto L19;
    L10:
        if (r5 >= r6) goto L25;
        int r7 = Base64Kt.a()[r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        if (r7 >= 0) goto L17;
        if (r7 == (-2)) goto L15;
        r3 = r3 - 1;
        goto L17
    L15:
        r3 = r3 - (r6 - r5);
    L17:
        r5 = r5 + 1;
    L25:
        return (int) ((((long) r3) * ((long) 6)) / ((long) 8));
    L19:
        if (r4[r6 - 1] != 61) goto L25;
        int r8 = r3 - 1;
        if (r4[r6 - 2] != 61) goto L23;
        r3 = r3 - 2;
        goto L25
    L23:
        r3 = r8;
        goto L25
    L27:
        throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + r5 + ", endIndex: " + r6);
    }

    public final int h(byte[] r3, byte[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "source");
        Intrinsics.h(r4, "destination");
        return i(r3, r4, r5, r6, r7);
    }

    public final int i(byte[] r18, byte[] r19, int r20, int r21, int r22) {
        int r4 = r21;
        Intrinsics.h(r18, "source");
        Intrinsics.h(r19, "destination");
        d(r18.length, r4, r22);
        b(r19.length, r20, j(r22 - r4));
        if (this.f86493a == false) goto L5;
        byte[] r6 = Base64Kt.d();
    L7:
        if (this.f86494b == false) goto L9;
        int r7 = this.f86497e;
    L10:
        int r8 = r20;
    L12:
        if ((r4 + 2) >= r22) goto L19;
        int r9 = Math.min((r22 - r4) / 3, r7);
        int r12 = 0;
    L14:
        if (r12 >= r9) goto L16;
        int r14 = r18[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r15 = r4 + 2;
        int r13 = r18[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r4 = r4 + 3;
        int r16 = ((r13 << 8) | (r14 << 16)) | (r18[r15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r19[r8] = r6[r16 >>> 18];
        r19[r8 + 1] = r6[(r16 >>> 12) & 63];
        int r17 = r8 + 3;
        r19[r8 + 2] = r6[(r16 >>> 6) & 63];
        r8 = r8 + 4;
        r19[r17] = r6[r16 & 63];
        r12 = r12 + 1;
        goto L14
    L16:
        if (r9 != r7) goto L12;
        if (r4 == r22) goto L12;
        int r10 = r8 + 1;
        byte[] r110 = f86489g;
        r19[r8] = r110[0];
        r8 = r8 + 2;
        r19[r10] = r110[1];
        goto L12
    L19:
        int r11 = r22 - r4;
        if (r11 != 1) goto L22;
        int r23 = r4 + 1;
        int r3 = (r18[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
        r19[r8] = r6[r3 >>> 6];
        int r111 = r8 + 2;
        r19[r8 + 1] = r6[r3 & 63];
        if (n() == false) goto L31;
        int r5 = r8 + 3;
        r19[r111] = 61;
        r8 = r8 + 4;
        r19[r5] = 61;
        r4 = r23;
    L32:
        if (r4 != r22) goto L36;
        return r8 - r20;
    L36:
        throw new IllegalStateException("Check failed.");
    L31:
        r4 = r23;
        r8 = r111;
        goto L32
    L22:
        if (r11 != 2) goto L32;
        int r24 = r4 + 1;
        int r112 = r18[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r4 = r4 + 2;
        int r25 = ((r18[r24] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2) | (r112 << 10);
        r19[r8] = r6[r25 >>> 12];
        r19[r8 + 1] = r6[(r25 >>> 6) & 63];
        int r26 = r8 + 3;
        r19[r8 + 2] = r6[r25 & 63];
        if (n() == false) goto L27;
        r8 = r8 + 4;
        r19[r26] = 61;
        goto L32
    L27:
        r8 = r26;
        goto L32
    L9:
        r7 = Integer.MAX_VALUE;
        goto L10
    L5:
        r6 = Base64Kt.b();
        goto L7
    }

    public final int j(int r4) {
        int r3 = r4 / 3;
        int r5 = r4 % 3;
        int r6 = 4;
        int r7 = r3 * 4;
        if (r5 == 0) goto L10;
        if (n() == true) goto L8;
        r6 = r5 + 1;
    L8:
        r7 = r7 + r6;
    L10:
        if (r7 < 0) goto L19;
        if (this.f86494b == false) goto L14;
        r7 = r7 + (((r7 - 1) / this.f86495c) * 2);
    L14:
        if (r7 < 0) goto L17;
        return r7;
    L17:
        throw new IllegalArgumentException("Input is too big");
    L19:
        throw new IllegalArgumentException("Input is too big");
    }

    public final int k() {
        return this.f86495c;
    }

    public final boolean m() {
        return this.f86494b;
    }

    private Base64(boolean r3, boolean r4, int r5, PaddingOption r6) {
        this.f86493a = r3;
        this.f86494b = r4;
        this.f86495c = r5;
        this.f86496d = r6;
        if (r3 == false) goto L8;
        if (r4 == false) goto L8;
        throw new IllegalArgumentException("Failed requirement.");
    L8:
        this.f86497e = r5 / 4;
    }
}
