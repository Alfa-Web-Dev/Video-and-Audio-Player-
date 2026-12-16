package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.StringValues;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/Parameters;", "Lio/ktor/util/StringValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface Parameters extends StringValues {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f83635b = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lio/ktor/http/Parameters$Companion;", "", "<init>", "()V", "Lio/ktor/http/Parameters;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/Parameters;", "a", "()Lio/ktor/http/Parameters;", "Empty", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f83636a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Parameters f83637b = null;

        static {
            f83636a = new Companion();
            f83637b = EmptyParameters.f83498c;
        }

        private Companion() {
        }

        public final Parameters a() {
            return f83637b;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void a(Parameters r3, Function2 r4) {
            Intrinsics.h(r4, "body");
            StringValues.DefaultImpls.a(r3, r4);
        }
    }

    static {
        f83635b = Companion.f83636a;
    }
}
