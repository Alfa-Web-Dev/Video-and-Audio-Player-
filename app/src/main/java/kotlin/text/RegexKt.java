package kotlin.text;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljava/util/regex/Matcher;", "", TypedValues.TransitionType.S_FROM, "", "input", "Lkotlin/text/MatchResult;", "e", "(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Lkotlin/text/MatchResult;", "f", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)Lkotlin/text/MatchResult;", "Ljava/util/regex/MatchResult;", "Lkotlin/ranges/IntRange;", "g", "(Ljava/util/regex/MatchResult;)Lkotlin/ranges/IntRange;", "groupIndex", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/regex/MatchResult;I)Lkotlin/ranges/IntRange;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class RegexKt {
    public static final /* synthetic */ MatchResult a(Matcher r3, int r4, CharSequence r5) {
        return e(r3, r4, r5);
    }

    public static final /* synthetic */ MatchResult b(Matcher r3, CharSequence r4) {
        return f(r3, r4);
    }

    public static final /* synthetic */ IntRange c(java.util.regex.MatchResult r3) {
        return g(r3);
    }

    public static final /* synthetic */ IntRange d(java.util.regex.MatchResult r3, int r4) {
        return h(r3, r4);
    }

    private static final MatchResult e(Matcher r3, int r4, CharSequence r5) {
        if (r3.find(r4) == true) goto L7;
        return null;
    L7:
        return new MatcherMatchResult(r3, r5);
    }

    private static final MatchResult f(Matcher r3, CharSequence r4) {
        if (r3.matches() == true) goto L7;
        return null;
    L7:
        return new MatcherMatchResult(r3, r4);
    }

    private static final IntRange g(java.util.regex.MatchResult r3) {
        return RangesKt.u(r3.start(), r3.end());
    }

    private static final IntRange h(java.util.regex.MatchResult r3, int r4) {
        return RangesKt.u(r3.start(r4), r3.end(r4));
    }
}
