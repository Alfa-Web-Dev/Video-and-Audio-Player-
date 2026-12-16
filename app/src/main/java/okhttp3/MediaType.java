package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 !2\u00020\u0001:\u0001\"B/\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lokhttp3/MediaType;", "", "", "mediaType", "type", "subtype", "", "parameterNamesAndValues", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "Ljava/nio/charset/Charset;", "defaultValue", "c", "(Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;", "name", "f", "(Ljava/lang/String;)Ljava/lang/String;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "d", "[Ljava/lang/String;", "e", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MediaType {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f96426e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f96427f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f96428g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f96430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f96431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f96432d;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007R\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0010\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lokhttp3/MediaType$Companion;", "", "<init>", "()V", "", "Lokhttp3/MediaType;", "a", "(Ljava/lang/String;)Lokhttp3/MediaType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "PARAMETER", "Ljava/util/regex/Pattern;", "QUOTED", "Ljava/lang/String;", "TOKEN", "TYPE_SUBTYPE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final MediaType a(String r14) {
            Intrinsics.h(r14, "<this>");
            Matcher r3 = MediaType.b().matcher(r14);
            if (r3.lookingAt() == false) goto L28;
            String r4 = r3.group(1);
            Intrinsics.g(r4, "typeSubtype.group(1)");
            Locale r5 = Locale.US;
            Intrinsics.g(r5, "US");
            String r8 = r4.toLowerCase(r5);
            Intrinsics.g(r8, "this as java.lang.String).toLowerCase(locale)");
            String r7 = r3.group(2);
            Intrinsics.g(r7, "typeSubtype.group(2)");
            Intrinsics.g(r5, "US");
            String r9 = r7.toLowerCase(r5);
            Intrinsics.g(r9, "this as java.lang.String).toLowerCase(locale)");
            ArrayList r6 = new ArrayList();
            Matcher r10 = MediaType.a().matcher(r14);
            int r11 = r3.end();
        L6:
            if (r11 >= r14.length()) goto L26;
            r10.region(r11, r14.length());
            if (r10.lookingAt() == false) goto L23;
            String r12 = r10.group(1);
            if (r12 == null) goto L11;
            String r13 = r10.group(2);
            if (r13 != null) goto L16;
            r13 = r10.group(3);
        L22:
            r6.add(r12);
            r6.add(r13);
            r11 = r10.end();
            goto L6
        L16:
            if (StringsKt.a0(r13, "'", false, 2, null) == false) goto L22;
            if (StringsKt.K(r13, "'", false, 2, null) == false) goto L22;
            if (r13.length() <= 2) goto L22;
            r13 = r13.substring(1, r13.length() - 1);
            Intrinsics.g(r13, "this as java.lang.String…ing(startIndex, endIndex)");
            goto L22
        L11:
            r11 = r10.end();
            goto L6
        L23:
            StringBuilder r15 = new StringBuilder();
            r15.append("Parameter is not formatted correctly: \"");
            String r16 = r14.substring(r11);
            Intrinsics.g(r16, "this as java.lang.String).substring(startIndex)");
            r15.append(r16);
            r15.append("\" for: \"");
            r15.append(r14);
            r15.append(TokenParser.DQUOTE);
            throw new IllegalArgumentException(r15.toString().toString());
        L26:
            return new MediaType(r14, r8, r9, (String[]) r6.toArray(new String[0]), null);
        L28:
            throw new IllegalArgumentException(("No subtype found for: \"" + r14 + TokenParser.DQUOTE).toString());
        }

        public final MediaType b(String r3) {
            Intrinsics.h(r3, "<this>");
            return a(r3);
        L5:
            return null;
        }

        private Companion() {
        }
    }

    static {
        f96426e = new Companion(null);
        f96427f = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        f96428g = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    public /* synthetic */ MediaType(String r3, String r4, String r5, String[] r6, DefaultConstructorMarker r7) {
        this(r3, r4, r5, r6);
    }

    public static final /* synthetic */ Pattern a() {
        return f96428g;
    }

    public static final /* synthetic */ Pattern b() {
        return f96427f;
    }

    public static /* synthetic */ Charset d(MediaType r3, Charset r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = null;
    L6:
        return r3.c(r4);
    }

    public static final MediaType e(String r3) {
        return f96426e.a(r3);
    }

    public static final MediaType g(String r3) {
        return f96426e.b(r3);
    }

    public final Charset c(Charset r3) {
        String r4 = f("charset");
        if (r4 != null) goto L8;
        return r3;
    L8:
        return Charset.forName(r4);
    L10:
        return r3;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MediaType) == true) goto L5;
        return false;
    L5:
        if (Intrinsics.c(((MediaType) r3).f96429a, this.f96429a) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final String f(String r5) {
        Intrinsics.h(r5, "name");
        int r3 = 0;
        int r4 = ProgressionUtilKt.c(0, this.f96432d.length - 1, 2);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        if (StringsKt.L(this.f96432d[r3], r5, true) == true) goto L7;
        if (r3 == r4) goto L14;
        r3 = r3 + 2;
        goto L5
    L14:
        return null;
    L7:
        return this.f96432d[r3 + 1];
    }

    public final String h() {
        return this.f96431c;
    }

    public int hashCode() {
        return this.f96429a.hashCode();
    }

    public final String i() {
        return this.f96430b;
    }

    public String toString() {
        return this.f96429a;
    }

    private MediaType(String r3, String r4, String r5, String[] r6) {
        this.f96429a = r3;
        this.f96430b = r4;
        this.f96431c = r5;
        this.f96432d = r6;
    }
}
