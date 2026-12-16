package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001dR\u0014\u0010!\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\"¨\u0006$"}, d2 = {"Lkotlin/text/MatcherMatchResult;", "Lkotlin/text/MatchResult;", "Ljava/util/regex/Matcher;", "matcher", "", "input", "<init>", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V", "next", "()Lkotlin/text/MatchResult;", "a", "Ljava/util/regex/Matcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/CharSequence;", "Lkotlin/text/MatchGroupCollection;", "c", "Lkotlin/text/MatchGroupCollection;", "()Lkotlin/text/MatchGroupCollection;", "groups", "", "", "d", "Ljava/util/List;", "groupValues_", "Ljava/util/regex/MatchResult;", "f", "()Ljava/util/regex/MatchResult;", "matchResult", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "range", "getValue", "()Ljava/lang/String;", "value", "()Ljava/util/List;", "groupValues", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class MatcherMatchResult implements MatchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f90929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f90930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MatchGroupCollection f90931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f90932d;

    public MatcherMatchResult(Matcher r3, CharSequence r4) {
        Intrinsics.h(r3, "matcher");
        Intrinsics.h(r4, "input");
        this.f90929a = r3;
        this.f90930b = r4;
        this.f90931c = new MatcherMatchResult$groups$1(this);
    }

    public static final /* synthetic */ java.util.regex.MatchResult e(MatcherMatchResult r3) {
        return r3.f();
    }

    private final java.util.regex.MatchResult f() {
        return this.f90929a;
    }

    @Override // kotlin.text.MatchResult
    public MatchResult.Destructured a() {
        return MatchResult.DefaultImpls.a(this);
    }

    @Override // kotlin.text.MatchResult
    public MatchGroupCollection b() {
        return this.f90931c;
    }

    @Override // kotlin.text.MatchResult
    public List c() {
        if (this.f90932d != null) goto L5;
        this.f90932d = new MatcherMatchResult$groupValues$1(this);
    L5:
        List r3 = this.f90932d;
        Intrinsics.e(r3);
        return r3;
    }

    @Override // kotlin.text.MatchResult
    public IntRange d() {
        return RegexKt.c(f());
    }

    @Override // kotlin.text.MatchResult
    public String getValue() {
        String r3 = f().group();
        Intrinsics.g(r3, "group(...)");
        return r3;
    }

    @Override // kotlin.text.MatchResult
    public MatchResult next() {
        int r3 = f().end();
        if (f().end() != f().start()) goto L5;
        int r4 = 1;
    L6:
        int r5 = r3 + r4;
        if (r5 > this.f90930b.length()) goto L10;
        Matcher r6 = this.f90929a.pattern().matcher(this.f90930b);
        Intrinsics.g(r6, "matcher(...)");
        return RegexKt.a(r6, r5, this.f90930b);
    L10:
        return null;
    L5:
        r4 = 0;
        goto L6
    }
}
