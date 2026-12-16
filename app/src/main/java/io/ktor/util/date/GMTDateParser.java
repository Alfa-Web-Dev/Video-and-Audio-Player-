package io.ktor.util.date;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Lio/ktor/util/date/GMTDateParser;", "", "", "pattern", "<init>", "(Ljava/lang/String;)V", "Lio/ktor/util/date/GMTDateBuilder;", "", "type", "chunk", "", "a", "(Lio/ktor/util/date/GMTDateBuilder;CLjava/lang/String;)V", "dateString", "Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lio/ktor/util/date/GMTDate;", "Ljava/lang/String;", "Companion", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GMTDateParser {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f84004b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84005a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lio/ktor/util/date/GMTDateParser$Companion;", "", "()V", "ANY", "", "DAY_OF_MONTH", "HOURS", "MINUTES", "MONTH", "SECONDS", "YEAR", "ZONE", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f84004b = new Companion(null);
    }

    public GMTDateParser(String r3) {
        Intrinsics.h(r3, "pattern");
        this.f84005a = r3;
        if (r3.length() <= 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Date parser pattern shouldn't be empty.");
    }

    private final void a(GMTDateBuilder r3, char r4, String r5) {
        if (r4 != 's') goto L7;
        r3.g(Integer.valueOf(Integer.parseInt(r5)));
        return;
    L7:
        if (r4 != 'm') goto L11;
        r3.e(Integer.valueOf(Integer.parseInt(r5)));
        return;
    L11:
        if (r4 != 'h') goto L15;
        r3.d(Integer.valueOf(Integer.parseInt(r5)));
        return;
    L15:
        if (r4 != 'd') goto L19;
        r3.c(Integer.valueOf(Integer.parseInt(r5)));
        return;
    L19:
        if (r4 != 'M') goto L23;
        r3.f(Month.f84006b.b(r5));
        return;
    L23:
        if (r4 != 'Y') goto L27;
        r3.h(Integer.valueOf(Integer.parseInt(r5)));
        return;
    L27:
        if (r4 != 'z') goto L34;
        if (Intrinsics.c(r5, "GMT") == false) goto L32;
        return;
    L32:
        throw new IllegalStateException("Check failed.");
    L34:
        if (r4 == '*') goto L43;
        int r6 = 0;
    L37:
        if (r6 >= r5.length()) goto L47;
        if (r5.charAt(r6) != r4) goto L42;
        r6 = r6 + 1;
        goto L37
    L42:
        throw new IllegalStateException("Check failed.");
    L47:
        return;
    }

    public final GMTDate b(String r9) {
        Intrinsics.h(r9, "dateString");
        GMTDateBuilder r3 = new GMTDateBuilder();
        char r4 = this.f84005a.charAt(0);
        int r5 = 0;
        int r6 = 1;
        int r7 = 0;
    L22:
        if (r6 >= this.f84005a.length()) goto L13;
        if (this.f84005a.charAt(r6) == r4) goto L7;
        int r8 = (r7 + r6) - r5;     // Catch: Throwable -> L19
        String r10 = r9.substring(r7, r8);     // Catch: Throwable -> L19
        Intrinsics.g(r10, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Throwable -> L19
        a(r3, r4, r10);     // Catch: Throwable -> L19
        r4 = this.f84005a.charAt(r6);     // Catch: Throwable -> L11
        r5 = r6;
        r6 = r6 + 1;
        r7 = r8;
    L11:
        r7 = r8;
        goto L18
    L7:
        r6 = r6 + 1;     // Catch: Throwable -> L19
        goto L22
    L13:
        if (r7 >= r9.length()) goto L16;
        String r11 = r9.substring(r7);     // Catch: Throwable -> L19
        Intrinsics.g(r11, "this as java.lang.String).substring(startIndex)");     // Catch: Throwable -> L19
        a(r3, r4, r11);     // Catch: Throwable -> L19
    L16:
        return r3.a();
    L18:
        throw new InvalidDateStringException(r9, r7, this.f84005a);
    }
}
