package kotlinx.serialization.json;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001Bµ\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b.\u0010\u001eR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u001eR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u00101\u0012\u0004\b3\u0010,\u001a\u0004\b/\u00102R \u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010\u001c\u0012\u0004\b4\u0010,\u001a\u0004\b-\u0010\u001eR \u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010\u001c\u0012\u0004\b5\u0010,\u001a\u0004\b#\u0010\u001eR \u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010\u001c\u0012\u0004\b6\u0010,\u001a\u0004\b\u001b\u0010\u001eR0\u0010\u0016\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u00158\u0006@GX\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u00108\u0012\u0004\b<\u0010,\u001a\u0004\b&\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Lkotlinx/serialization/json/JsonConfiguration;", "", "", "encodeDefaults", "ignoreUnknownKeys", "isLenient", "allowStructuredMapKeys", "prettyPrint", "explicitNulls", "", "prettyPrintIndent", "coerceInputValues", "useArrayPolymorphism", "classDiscriminator", "allowSpecialFloatingPointValues", "useAlternativeNames", "Lkotlinx/serialization/json/JsonNamingStrategy;", "namingStrategy", "decodeEnumsCaseInsensitive", "allowTrailingComma", "allowComments", "Lkotlinx/serialization/json/ClassDiscriminatorMode;", "classDiscriminatorMode", "<init>", "(ZZZZZZLjava/lang/String;ZZLjava/lang/String;ZZLkotlinx/serialization/json/JsonNamingStrategy;ZZZLkotlinx/serialization/json/ClassDiscriminatorMode;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "c", CampaignEx.JSON_KEY_AD_Q, "d", "e", CmcdData.OBJECT_TYPE_MANIFEST, "f", "j", "g", "Ljava/lang/String;", "n", "getPrettyPrintIndent$annotations", "()V", CmcdData.STREAMING_FORMAT_HLS, "p", CmcdData.STREAM_TYPE_LIVE, "o", "Lkotlinx/serialization/json/JsonNamingStrategy;", "()Lkotlinx/serialization/json/JsonNamingStrategy;", "getNamingStrategy$annotations", "getDecodeEnumsCaseInsensitive$annotations", "getAllowTrailingComma$annotations", "getAllowComments$annotations", "value", "Lkotlinx/serialization/json/ClassDiscriminatorMode;", "()Lkotlinx/serialization/json/ClassDiscriminatorMode;", "setClassDiscriminatorMode", "(Lkotlinx/serialization/json/ClassDiscriminatorMode;)V", "getClassDiscriminatorMode$annotations", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JsonConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f93194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f93195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f93196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f93197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f93198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f93199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f93200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f93201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f93202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f93203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f93204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f93205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final JsonNamingStrategy f93206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f93207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f93208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f93209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ClassDiscriminatorMode f93210q;

    public JsonConfiguration(boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, String r9, boolean r10, boolean r11, String r12, boolean r13, boolean r14, JsonNamingStrategy r15, boolean r16, boolean r17, boolean r18, ClassDiscriminatorMode r19) {
        Intrinsics.h(r9, "prettyPrintIndent");
        Intrinsics.h(r12, "classDiscriminator");
        Intrinsics.h(r19, "classDiscriminatorMode");
        this.f93194a = r3;
        this.f93195b = r4;
        this.f93196c = r5;
        this.f93197d = r6;
        this.f93198e = r7;
        this.f93199f = r8;
        this.f93200g = r9;
        this.f93201h = r10;
        this.f93202i = r11;
        this.f93203j = r12;
        this.f93204k = r13;
        this.f93205l = r14;
        this.f93206m = r15;
        this.f93207n = r16;
        this.f93208o = r17;
        this.f93209p = r18;
        this.f93210q = r19;
    }

    public final boolean a() {
        return this.f93209p;
    }

    public final boolean b() {
        return this.f93204k;
    }

    public final boolean c() {
        return this.f93197d;
    }

    public final boolean d() {
        return this.f93208o;
    }

    public final String e() {
        return this.f93203j;
    }

    public final ClassDiscriminatorMode f() {
        return this.f93210q;
    }

    public final boolean g() {
        return this.f93201h;
    }

    public final boolean h() {
        return this.f93207n;
    }

    public final boolean i() {
        return this.f93194a;
    }

    public final boolean j() {
        return this.f93199f;
    }

    public final boolean k() {
        return this.f93195b;
    }

    public final JsonNamingStrategy l() {
        return this.f93206m;
    }

    public final boolean m() {
        return this.f93198e;
    }

    public final String n() {
        return this.f93200g;
    }

    public final boolean o() {
        return this.f93205l;
    }

    public final boolean p() {
        return this.f93202i;
    }

    public final boolean q() {
        return this.f93196c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f93194a + ", ignoreUnknownKeys=" + this.f93195b + ", isLenient=" + this.f93196c + ", allowStructuredMapKeys=" + this.f93197d + ", prettyPrint=" + this.f93198e + ", explicitNulls=" + this.f93199f + ", prettyPrintIndent='" + this.f93200g + "', coerceInputValues=" + this.f93201h + ", useArrayPolymorphism=" + this.f93202i + ", classDiscriminator='" + this.f93203j + "', allowSpecialFloatingPointValues=" + this.f93204k + ", useAlternativeNames=" + this.f93205l + ", namingStrategy=" + this.f93206m + ", decodeEnumsCaseInsensitive=" + this.f93207n + ", allowTrailingComma=" + this.f93208o + ", allowComments=" + this.f93209p + ", classDiscriminatorMode=" + this.f93210q + ')';
    }

    public /* synthetic */ JsonConfiguration(boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, String r25, boolean r26, boolean r27, String r28, boolean r29, boolean r30, JsonNamingStrategy r31, boolean r32, boolean r33, boolean r34, ClassDiscriminatorMode r35, int r36, DefaultConstructorMarker r37) {
        if ((r36 & 1) == 0) goto L5;
        boolean r3 = false;
    L7:
        if ((r36 & 2) == 0) goto L9;
        boolean r4 = false;
    L11:
        if ((r36 & 4) == 0) goto L13;
        boolean r5 = false;
    L15:
        if ((r36 & 8) == 0) goto L17;
        boolean r6 = false;
    L19:
        if ((r36 & 16) == 0) goto L21;
        boolean r7 = false;
    L22:
        boolean r8 = true;
        if ((r36 & 32) == 0) goto L25;
        boolean r9 = true;
    L27:
        if ((r36 & 64) == 0) goto L29;
        String r10 = "    ";
    L31:
        if ((r36 & 128) == 0) goto L33;
        boolean r11 = false;
    L35:
        if ((r36 & 256) == 0) goto L37;
        boolean r12 = false;
    L39:
        if ((r36 & 512) == 0) goto L41;
        String r13 = "type";
    L43:
        if ((r36 & 1024) == 0) goto L45;
        boolean r14 = false;
    L47:
        if ((r36 & 2048) != 0) goto L51;
        r8 = r30;
    L51:
        if ((r36 & 4096) == 0) goto L53;
        JsonNamingStrategy r15 = null;
    L55:
        if ((r36 & 8192) == 0) goto L57;
        boolean r16 = false;
    L59:
        if ((r36 & 16384) == 0) goto L61;
        boolean r17 = false;
    L63:
        if ((r36 & 32768) == 0) goto L65;
        boolean r18 = false;
    L67:
        if ((r36 & 65536) == 0) goto L70;
        ClassDiscriminatorMode r38 = ClassDiscriminatorMode.f93157c;
    L71:
        this(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r8, r15, r16, r17, r18, r38);
        return;
    L70:
        r38 = r35;
        goto L71
    L65:
        r18 = r34;
        goto L67
    L61:
        r17 = r33;
        goto L63
    L57:
        r16 = r32;
        goto L59
    L53:
        r15 = r31;
        goto L55
    L45:
        r14 = r29;
        goto L47
    L41:
        r13 = r28;
        goto L43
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
        r7 = r23;
        goto L22
    L17:
        r6 = r22;
        goto L19
    L13:
        r5 = r21;
        goto L15
    L9:
        r4 = r20;
        goto L11
    L5:
        r3 = r19;
        goto L7
    }
}
