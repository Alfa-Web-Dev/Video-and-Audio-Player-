package io.ktor.http.parsing;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lio/ktor/http/parsing/RangeGrammar;", "Lio/ktor/http/parsing/Grammar;", "", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "<init>", "(CC)V", "a", "C", "c", "()C", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RangeGrammar extends Grammar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f83797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f83798b;

    public RangeGrammar(char r3, char r4) {
        super(null);
        this.f83797a = r3;
        this.f83798b = r4;
    }

    public final char c() {
        return this.f83797a;
    }

    public final char d() {
        return this.f83798b;
    }
}
