package kotlin.text;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\u0018\u0000 32\u00060\u0001j\u0002`\u0002:\u000245B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0015H\u0086\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0011\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f2\u0006\u0010\u0011\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0011\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00152\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00150'¢\u0006\u0004\b)\u0010*J%\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070,2\u0006\u0010\u0011\u001a\u00020\u00152\b\b\u0002\u0010+\u001a\u00020\u001a¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "Lkotlin/text/RegexOption;", "option", "(Ljava/lang/String;Lkotlin/text/RegexOption;)V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/CharSequence;)Z", "c", "", "startIndex", "Lkotlin/text/MatchResult;", "d", "(Ljava/lang/CharSequence;I)Lkotlin/text/MatchResult;", "Lkotlin/sequences/Sequence;", "g", "(Ljava/lang/CharSequence;I)Lkotlin/sequences/Sequence;", "j", "(Ljava/lang/CharSequence;)Lkotlin/text/MatchResult;", "replacement", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", "n", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "limit", "", "o", "(Ljava/lang/CharSequence;I)Ljava/util/List;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/util/regex/Pattern;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Serialized", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class Regex implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f90935b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f90936a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/text/Regex$Companion;", "", "<init>", "()V", "", "flags", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", "literal", "c", "(Ljava/lang/String;)Ljava/lang/String;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ int a(Companion r3, int r4) {
            return r3.b(r4);
        }

        private final int b(int r3) {
            if ((r3 & 2) != 0) goto L5;
            return r3;
        L5:
            return r3 | 64;
        }

        public final String c(String r3) {
            Intrinsics.h(r3, "literal");
            String r4 = Pattern.quote(r3);
            Intrinsics.g(r4, "quote(...)");
            return r4;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0002\u0018\u0000 \u00142\u00060\u0001j\u0002`\u0002:\u0001\u0015B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "pattern", "", "flags", "<init>", "(Ljava/lang/String;I)V", "", "readResolve", "()Ljava/lang/Object;", "a", "Ljava/lang/String;", "getPattern", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getFlags", "()I", "c", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Serialized implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Companion f90937c = null;
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f90938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90939b;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/text/Regex$Serialized$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            private Companion() {
            }
        }

        static {
            f90937c = new Companion(null);
        }

        public Serialized(String r3, int r4) {
            Intrinsics.h(r3, "pattern");
            this.f90938a = r3;
            this.f90939b = r4;
        }

        private final Object readResolve() {
            Pattern r3 = Pattern.compile(this.f90938a, this.f90939b);
            Intrinsics.g(r3, "compile(...)");
            return new Regex(r3);
        }
    }

    static {
        f90935b = new Companion(null);
    }

    public Regex(Pattern r3) {
        Intrinsics.h(r3, "nativePattern");
        this.f90936a = r3;
    }

    public static /* synthetic */ MatchResult a(Regex r3, CharSequence r4, int r5) {
        return i(r3, r4, r5);
    }

    public static final /* synthetic */ Pattern b(Regex r3) {
        return r3.f90936a;
    }

    public static /* synthetic */ MatchResult f(Regex r3, CharSequence r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        return r3.d(r4, r5);
    }

    public static /* synthetic */ Sequence h(Regex r3, CharSequence r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        return r3.g(r4, r5);
    }

    private static final MatchResult i(Regex r3, CharSequence r4, int r5) {
        return r3.d(r4, r5);
    }

    private final void readObject(ObjectInputStream r3) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        String r3 = this.f90936a.pattern();
        Intrinsics.g(r3, "pattern(...)");
        return new Serialized(r3, this.f90936a.flags());
    }

    public final boolean c(CharSequence r3) {
        Intrinsics.h(r3, "input");
        return this.f90936a.matcher(r3).find();
    }

    public final MatchResult d(CharSequence r3, int r4) {
        Intrinsics.h(r3, "input");
        Matcher r5 = this.f90936a.matcher(r3);
        Intrinsics.g(r5, "matcher(...)");
        return RegexKt.a(r5, r4, r3);
    }

    public final Sequence g(final CharSequence r4, final int r5) {
        Intrinsics.h(r4, "input");
        if (r5 < 0) goto L9;
        if (r5 > r4.length()) goto L9;
        return SequencesKt.p(new c(this, r4, r5), Regex$findAll$2.f90940b);
    L9:
        throw new IndexOutOfBoundsException("Start index out of bounds: " + r5 + ", input length: " + r4.length());
    }

    public final MatchResult j(CharSequence r3) {
        Intrinsics.h(r3, "input");
        Matcher r4 = this.f90936a.matcher(r3);
        Intrinsics.g(r4, "matcher(...)");
        return RegexKt.b(r4, r3);
    }

    public final boolean k(CharSequence r3) {
        Intrinsics.h(r3, "input");
        return this.f90936a.matcher(r3).matches();
    }

    public final String m(CharSequence r3, String r4) {
        Intrinsics.h(r3, "input");
        Intrinsics.h(r4, "replacement");
        String r5 = this.f90936a.matcher(r3).replaceAll(r4);
        Intrinsics.g(r5, "replaceAll(...)");
        return r5;
    }

    public final String n(CharSequence r6, Function1 r7) {
        Intrinsics.h(r6, "input");
        Intrinsics.h(r7, "transform");
        int r3 = 0;
        MatchResult r4 = f(this, r6, 0, 2, null);
        if (r4 == null) goto L5;
        int r5 = r6.length();
        StringBuilder r8 = new StringBuilder(r5);
    L7:
        r8.append(r6, r3, r4.d().p().intValue());
        r8.append((CharSequence) r7.invoke(r4));
        r3 = r4.d().o().intValue() + 1;
        r4 = r4.next();
        if (r3 >= r5) goto L10;
        if (r4 != null) goto L7;
    L10:
        if (r3 >= r5) goto L12;
        r8.append(r6, r3, r5);
    L12:
        String r9 = r8.toString();
        Intrinsics.g(r9, "toString(...)");
        return r9;
    L5:
        return r6.toString();
    }

    public final List o(CharSequence r5, int r6) {
        Intrinsics.h(r5, "input");
        StringsKt__StringsKt.U0(r6);
        Matcher r3 = this.f90936a.matcher(r5);
        if (r6 == 1) goto L20;
        if (r3.find() == false) goto L20;
        int r4 = 10;
        if (r6 <= 0) goto L10;
        r4 = RangesKt.h(r6, 10);
    L10:
        ArrayList r7 = new ArrayList(r4);
        int r8 = r6 - 1;
        int r9 = 0;
    L11:
        r7.add(r5.subSequence(r9, r3.start()).toString());
        r9 = r3.end();
        if (r8 < 0) goto L16;
        if (r7.size() != r8) goto L16;
    L17:
        r7.add(r5.subSequence(r9, r5.length()).toString());
        return r7;
    L16:
        if (r3.find() == true) goto L11;
    L20:
        return CollectionsKt.e(r5.toString());
    }

    public String toString() {
        String r3 = this.f90936a.toString();
        Intrinsics.g(r3, "toString(...)");
        return r3;
    }

    public Regex(String r3) {
        Intrinsics.h(r3, "pattern");
        Pattern r4 = Pattern.compile(r3);
        Intrinsics.g(r4, "compile(...)");
        this(r4);
    }

    public Regex(String r3, RegexOption r4) {
        Intrinsics.h(r3, "pattern");
        Intrinsics.h(r4, "option");
        Pattern r5 = Pattern.compile(r3, Companion.a(f90935b, r4.getValue()));
        Intrinsics.g(r5, "compile(...)");
        this(r5);
    }
}
