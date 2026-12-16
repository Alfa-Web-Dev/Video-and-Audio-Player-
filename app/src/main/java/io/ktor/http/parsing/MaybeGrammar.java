package io.ktor.http.parsing;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/ktor/http/parsing/MaybeGrammar;", "Lio/ktor/http/parsing/Grammar;", "Lio/ktor/http/parsing/SimpleGrammar;", "grammar", "<init>", "(Lio/ktor/http/parsing/Grammar;)V", "a", "Lio/ktor/http/parsing/Grammar;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/http/parsing/Grammar;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MaybeGrammar extends Grammar implements SimpleGrammar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Grammar f83790a;

    public MaybeGrammar(Grammar r3) {
        Intrinsics.h(r3, "grammar");
        super(null);
        this.f83790a = r3;
    }

    @Override // io.ktor.http.parsing.SimpleGrammar
    public Grammar b() {
        return this.f83790a;
    }
}
