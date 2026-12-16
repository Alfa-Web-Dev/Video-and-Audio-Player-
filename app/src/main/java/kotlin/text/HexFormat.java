package kotlin.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.webkit.Profile;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0004\u0019\u001a\u001b\u001cB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u001d"}, d2 = {"Lkotlin/text/HexFormat;", "", "", "upperCase", "Lkotlin/text/HexFormat$BytesHexFormat;", "bytes", "Lkotlin/text/HexFormat$NumberHexFormat;", "number", "<init>", "(ZLkotlin/text/HexFormat$BytesHexFormat;Lkotlin/text/HexFormat$NumberHexFormat;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Z", "getUpperCase", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/text/HexFormat$BytesHexFormat;", "getBytes", "()Lkotlin/text/HexFormat$BytesHexFormat;", "c", "Lkotlin/text/HexFormat$NumberHexFormat;", "()Lkotlin/text/HexFormat$NumberHexFormat;", "d", "BytesHexFormat", "NumberHexFormat", "Builder", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental
public final class HexFormat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f90894d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HexFormat f90895e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HexFormat f90896f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f90897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BytesHexFormat f90898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NumberHexFormat f90899c;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/text/HexFormat$Builder;", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 .2\u00020\u0001:\u0002/0B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\rR\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u001a\u0010-\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&¨\u00061"}, d2 = {"Lkotlin/text/HexFormat$BytesHexFormat;", "", "", "bytesPerLine", "bytesPerGroup", "", "groupSeparator", "byteSeparator", "bytePrefix", "byteSuffix", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "indent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "a", "I", "getBytesPerLine", "()I", "getBytesPerGroup", "c", "Ljava/lang/String;", "getGroupSeparator", "d", "getByteSeparator", "e", "getBytePrefix", "f", "getByteSuffix", "", "g", "Z", "getNoLineAndGroupSeparator$kotlin_stdlib", "()Z", "noLineAndGroupSeparator", CmcdData.STREAMING_FORMAT_HLS, "getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib", "shortByteSeparatorNoPrefixAndSuffix", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getIgnoreCase$kotlin_stdlib", "ignoreCase", "j", "Builder", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BytesHexFormat {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Companion f90900j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final BytesHexFormat f90901k = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f90902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f90904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f90905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f90906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f90907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f90908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f90909h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f90910i;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Builder {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$BytesHexFormat;", Profile.DEFAULT_PROFILE_NAME, "Lkotlin/text/HexFormat$BytesHexFormat;", "a", "()Lkotlin/text/HexFormat$BytesHexFormat;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            public final BytesHexFormat a() {
                return BytesHexFormat.a();
            }

            private Companion() {
            }
        }

        static {
            f90900j = new Companion(null);
            f90901k = new BytesHexFormat(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");
        }

        public BytesHexFormat(int r4, int r5, String r6, String r7, String r8, String r9) {
            Intrinsics.h(r6, "groupSeparator");
            Intrinsics.h(r7, "byteSeparator");
            Intrinsics.h(r8, "bytePrefix");
            Intrinsics.h(r9, "byteSuffix");
            this.f90902a = r4;
            this.f90903b = r5;
            this.f90904c = r6;
            this.f90905d = r7;
            this.f90906e = r8;
            this.f90907f = r9;
            boolean r3 = false;
            if (r4 != Integer.MAX_VALUE) goto L6;
            if (r5 != Integer.MAX_VALUE) goto L6;
            boolean r10 = true;
        L7:
            this.f90908g = r10;
            if (r8.length() == 0) goto L10;
        L14:
            boolean r11 = false;
        L15:
            this.f90909h = r11;
            if (HexFormatKt.a(r6) == false) goto L18;
        L23:
            r3 = true;
        L24:
            this.f90910i = r3;
            return;
        L18:
            if (HexFormatKt.a(r7) == true) goto L23;
            if (HexFormatKt.a(r8) == true) goto L23;
            if (HexFormatKt.a(r9) == false) goto L24;
        L10:
            if (r9.length() != 0) goto L14;
            if (r7.length() > 1) goto L14;
            r11 = true;
        L6:
            r10 = false;
            goto L7
        }

        public static final /* synthetic */ BytesHexFormat a() {
            return f90901k;
        }

        public final StringBuilder b(StringBuilder r4, String r5) {
            Intrinsics.h(r4, "sb");
            Intrinsics.h(r5, "indent");
            r4.append(r5);
            r4.append("bytesPerLine = ");
            r4.append(this.f90902a);
            r4.append(",");
            r4.append('\n');
            r4.append(r5);
            r4.append("bytesPerGroup = ");
            r4.append(this.f90903b);
            r4.append(",");
            r4.append('\n');
            r4.append(r5);
            r4.append("groupSeparator = \"");
            r4.append(this.f90904c);
            r4.append("\",");
            r4.append('\n');
            r4.append(r5);
            r4.append("byteSeparator = \"");
            r4.append(this.f90905d);
            r4.append("\",");
            r4.append('\n');
            r4.append(r5);
            r4.append("bytePrefix = \"");
            r4.append(this.f90906e);
            r4.append("\",");
            r4.append('\n');
            r4.append(r5);
            r4.append("byteSuffix = \"");
            r4.append(this.f90907f);
            r4.append("\"");
            return r4;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append("BytesHexFormat(");
            r3.append('\n');
            b(r3, "    ").append('\n');
            r3.append(")");
            return r3.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/text/HexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat;", Profile.DEFAULT_PROFILE_NAME, "Lkotlin/text/HexFormat;", "a", "()Lkotlin/text/HexFormat;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final HexFormat a() {
            return HexFormat.a();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 &2\u00020\u0001:\u0002'(B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00060\rj\u0002`\u000e2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010#\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001a\u0010%\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006)"}, d2 = {"Lkotlin/text/HexFormat$NumberHexFormat;", "", "", "prefix", "suffix", "", "removeLeadingZeros", "", "minLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "indent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "a", "Ljava/lang/String;", "d", "e", "c", "Z", "getRemoveLeadingZeros", "()Z", "I", "getMinLength", "()I", "getMinLength$annotations", "()V", "f", "isDigitsOnly", "isDigitsOnlyAndNoPadding$kotlin_stdlib", "isDigitsOnlyAndNoPadding", "g", "ignoreCase", CmcdData.STREAMING_FORMAT_HLS, "Builder", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NumberHexFormat {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Companion f90911h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final NumberHexFormat f90912i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f90913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f90914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f90915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f90916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f90917e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f90918f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f90919g;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Builder {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$NumberHexFormat;", Profile.DEFAULT_PROFILE_NAME, "Lkotlin/text/HexFormat$NumberHexFormat;", "a", "()Lkotlin/text/HexFormat$NumberHexFormat;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            public final NumberHexFormat a() {
                return NumberHexFormat.a();
            }

            private Companion() {
            }
        }

        static {
            f90911h = new Companion(null);
            f90912i = new NumberHexFormat("", "", false, 1);
        }

        public NumberHexFormat(String r3, String r4, boolean r5, int r6) {
            Intrinsics.h(r3, "prefix");
            Intrinsics.h(r4, "suffix");
            this.f90913a = r3;
            this.f90914b = r4;
            this.f90915c = r5;
            this.f90916d = r6;
            boolean r7 = false;
            if (r3.length() == 0) goto L5;
        L7:
            boolean r8 = false;
        L8:
            this.f90917e = r8;
            if (r8 == false) goto L12;
            if (r6 != 1) goto L12;
            boolean r9 = true;
        L13:
            this.f90918f = r9;
            if (HexFormatKt.a(r3) == false) goto L16;
        L17:
            r7 = true;
        L18:
            this.f90919g = r7;
            return;
        L16:
            if (HexFormatKt.a(r4) == false) goto L18;
        L12:
            r9 = false;
            goto L13
        L5:
            if (r4.length() != 0) goto L7;
            r8 = true;
            goto L8
        }

        public static final /* synthetic */ NumberHexFormat a() {
            return f90912i;
        }

        public final StringBuilder b(StringBuilder r4, String r5) {
            Intrinsics.h(r4, "sb");
            Intrinsics.h(r5, "indent");
            r4.append(r5);
            r4.append("prefix = \"");
            r4.append(this.f90913a);
            r4.append("\",");
            r4.append('\n');
            r4.append(r5);
            r4.append("suffix = \"");
            r4.append(this.f90914b);
            r4.append("\",");
            r4.append('\n');
            r4.append(r5);
            r4.append("removeLeadingZeros = ");
            r4.append(this.f90915c);
            r4.append(',');
            r4.append('\n');
            r4.append(r5);
            r4.append("minLength = ");
            r4.append(this.f90916d);
            return r4;
        }

        public final boolean c() {
            return this.f90919g;
        }

        public final String d() {
            return this.f90913a;
        }

        public final String e() {
            return this.f90914b;
        }

        public final boolean f() {
            return this.f90917e;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append("NumberHexFormat(");
            r3.append('\n');
            b(r3, "    ").append('\n');
            r3.append(")");
            return r3.toString();
        }
    }

    static {
        f90894d = new Companion(null);
        BytesHexFormat.Companion r3 = BytesHexFormat.f90900j;
        BytesHexFormat r4 = r3.a();
        NumberHexFormat.Companion r5 = NumberHexFormat.f90911h;
        f90895e = new HexFormat(false, r4, r5.a());
        f90896f = new HexFormat(true, r3.a(), r5.a());
    }

    public HexFormat(boolean r3, BytesHexFormat r4, NumberHexFormat r5) {
        Intrinsics.h(r4, "bytes");
        Intrinsics.h(r5, "number");
        this.f90897a = r3;
        this.f90898b = r4;
        this.f90899c = r5;
    }

    public static final /* synthetic */ HexFormat a() {
        return f90895e;
    }

    public final NumberHexFormat b() {
        return this.f90899c;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("HexFormat(");
        r3.append('\n');
        r3.append("    upperCase = ");
        r3.append(this.f90897a);
        r3.append(",");
        r3.append('\n');
        r3.append("    bytes = BytesHexFormat(");
        r3.append('\n');
        this.f90898b.b(r3, "        ").append('\n');
        r3.append("    ),");
        r3.append('\n');
        r3.append("    number = NumberHexFormat(");
        r3.append('\n');
        this.f90899c.b(r3, "        ").append('\n');
        r3.append("    )");
        r3.append('\n');
        r3.append(")");
        return r3.toString();
    }
}
