package io.ktor.http.parsing.regex;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.parsing.Parser;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/http/parsing/regex/RegexParser;", "Lio/ktor/http/parsing/Parser;", "Lkotlin/text/Regex;", "expression", "", "", "", "", "indexes", "<init>", "(Lkotlin/text/Regex;Ljava/util/Map;)V", "input", "", "a", "(Ljava/lang/String;)Z", "Lkotlin/text/Regex;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RegexParser implements Parser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Regex f83804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f83805b;

    public RegexParser(Regex r3, Map r4) {
        Intrinsics.h(r3, "expression");
        Intrinsics.h(r4, "indexes");
        this.f83804a = r3;
        this.f83805b = r4;
    }

    @Override // io.ktor.http.parsing.Parser
    public boolean a(String r3) {
        Intrinsics.h(r3, "input");
        return this.f83804a.k(r3);
    }
}
