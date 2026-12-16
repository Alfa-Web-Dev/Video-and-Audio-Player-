package io.ktor.http;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "size", "Lio/ktor/http/ParametersBuilder;", "a", "(I)Lio/ktor/http/ParametersBuilder;", "ktor-http"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ParametersKt {
    public static final ParametersBuilder a(int r3) {
        return new ParametersBuilderImpl(r3);
    }

    public static /* synthetic */ ParametersBuilder b(int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r3 = 8;
    L6:
        return a(r3);
    }
}
