package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.StringValues;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/Headers;", "Lio/ktor/util/StringValues;", "a", "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface Headers extends StringValues {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f83513a = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lio/ktor/http/Headers$Companion;", "", "<init>", "()V", "Lio/ktor/http/Headers;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/Headers;", "a", "()Lio/ktor/http/Headers;", "getEmpty$annotations", "Empty", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f83514a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Headers f83515b = null;

        static {
            f83514a = new Companion();
            f83515b = EmptyHeaders.f83497c;
        }

        private Companion() {
        }

        public final Headers a() {
            return f83515b;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void a(Headers r3, Function2 r4) {
            Intrinsics.h(r4, "body");
            StringValues.DefaultImpls.a(r3, r4);
        }

        public static String b(Headers r3, String r4) {
            Intrinsics.h(r4, "name");
            return StringValues.DefaultImpls.b(r3, r4);
        }
    }

    static {
        f83513a = Companion.f83514a;
    }
}
