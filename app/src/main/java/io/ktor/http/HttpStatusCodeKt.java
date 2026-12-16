package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "Lio/ktor/http/HttpStatusCode;", "a", "()Ljava/util/List;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/HttpStatusCode;)Z", "ktor-http"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpStatusCodeKt {
    public static final List a() {
        HttpStatusCode.Companion r3 = HttpStatusCode.f83593c;
        return CollectionsKt.q(new HttpStatusCode[]{r3.f(), r3.R(), r3.H(), r3.B(), r3.g(), r3.b(), r3.w(), r3.v(), r3.N(), r3.C(), r3.t(), r3.u(), r3.s(), r3.k(), r3.O(), r3.A(), r3.Y(), r3.Q(), r3.S(), r3.F(), r3.d(), r3.U(), r3.E(), r3.j(), r3.y(), r3.r(), r3.x(), r3.I(), r3.K(), r3.e(), r3.m(), r3.p(), r3.G(), r3.D(), r3.L(), r3.W(), r3.M(), r3.h(), r3.V(), r3.q(), r3.i(), r3.X(), r3.T(), r3.J(), r3.o(), r3.z(), r3.c(), r3.P(), r3.l(), r3.a0(), r3.Z(), r3.n()});
    }

    public static final boolean b(HttpStatusCode r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.b0();
        if (200 <= r4) goto L5;
    L8:
        return false;
    L5:
        if (r4 >= 300) goto L8;
        return true;
    }
}
