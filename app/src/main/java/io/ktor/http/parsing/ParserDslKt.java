package io.ktor.http.parsing;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0080\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\f\u0010\b\u001a\u001c\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0080\u0004¢\u0006\u0004\b\r\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0080\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/ktor/http/parsing/Grammar;", "grammar", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "", "g", "(Ljava/lang/String;Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "e", "(Lio/ktor/http/parsing/Grammar;Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "value", "f", "(Lio/ktor/http/parsing/Grammar;Ljava/lang/String;)Lio/ktor/http/parsing/Grammar;", "c", "d", "a", "", "other", CmcdData.STREAMING_FORMAT_HLS, "(CC)Lio/ktor/http/parsing/Grammar;", "ktor-http"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ParserDslKt {
    public static final Grammar a(Grammar r3) {
        Intrinsics.h(r3, "grammar");
        return new AtLeastOne(r3);
    }

    public static final Grammar b(Grammar r3) {
        Intrinsics.h(r3, "grammar");
        return new MaybeGrammar(r3);
    }

    public static final Grammar c(Grammar r3, Grammar r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "grammar");
        return new OrGrammar(CollectionsKt.q(new Grammar[]{r3, r4}));
    }

    public static final Grammar d(Grammar r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "value");
        return c(r3, new StringGrammar(r4));
    }

    public static final Grammar e(Grammar r3, Grammar r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "grammar");
        return new SequenceGrammar(CollectionsKt.q(new Grammar[]{r3, r4}));
    }

    public static final Grammar f(Grammar r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "value");
        return e(r3, new StringGrammar(r4));
    }

    public static final Grammar g(String r3, Grammar r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "grammar");
        return e(new StringGrammar(r3), r4);
    }

    public static final Grammar h(char r3, char r4) {
        return new RangeGrammar(r3, r4);
    }
}
