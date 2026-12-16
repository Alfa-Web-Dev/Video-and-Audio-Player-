package io.ktor.http.parsing.regex;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lio/ktor/http/parsing/regex/GrammarRegex;", "", "", "regexRaw", "", "groupsCountRaw", "", "group", "<init>", "(Ljava/lang/String;IZ)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "regex", "I", "()I", "groupsCount", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class GrammarRegex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83803b;

    public GrammarRegex(String r3, int r4, boolean r5) {
        Intrinsics.h(r3, "regexRaw");
        if (r5 == false) goto L5;
        r3 = '(' + r3 + ')';
    L5:
        this.f83802a = r3;
        if (r5 == false) goto L8;
        r4 = r4 + 1;
    L8:
        this.f83803b = r4;
    }

    public final int a() {
        return this.f83803b;
    }

    public final String b() {
        return this.f83802a;
    }

    public /* synthetic */ GrammarRegex(String r3, int r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = false;
    L8:
        this(r3, r4, r5);
    }
}
