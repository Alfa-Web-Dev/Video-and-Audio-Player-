package okhttp3.internal.http;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import cz.msebera.android.httpclient.message.TokenParser;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/http/StatusLine;", "", "Lokhttp3/Protocol;", "protocol", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Lokhttp3/Protocol;ILjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Lokhttp3/Protocol;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "Ljava/lang/String;", "d", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StatusLine {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f96848d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Protocol f96849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f96850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f96851c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/http/StatusLine$Companion;", "", "<init>", "()V", "", "statusLine", "Lokhttp3/internal/http/StatusLine;", "a", "(Ljava/lang/String;)Lokhttp3/internal/http/StatusLine;", "", "HTTP_CONTINUE", "I", "HTTP_MISDIRECTED_REQUEST", "HTTP_PERM_REDIRECT", "HTTP_TEMP_REDIRECT", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final StatusLine a(String r9) {
            Intrinsics.h(r9, "statusLine");
            if (StringsKt.a0(r9, "HTTP/1.", false, 2, null) == false) goto L19;
            int r3 = 9;
            if (r9.length() < 9) goto L17;
            if (r9.charAt(8) != ' ') goto L17;
            int r4 = r9.charAt(7) - '0';
            if (r4 != 0) goto L11;
            Protocol r5 = Protocol.f96518c;
        L21:
            int r6 = r3 + 3;
            if (r9.length() < r6) goto L37;
            String r7 = r9.substring(r3, r6);     // Catch: NumberFormatException -> L34
            Intrinsics.g(r7, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: NumberFormatException -> L34
            int r8 = Integer.parseInt(r7);     // Catch: NumberFormatException -> L34
            if (r9.length() > r6) goto L27;
            String r10 = "";
        L33:
            return new StatusLine(r5, r8, r10);
        L27:
            if (r9.charAt(r6) != ' ') goto L30;
            r10 = r9.substring(r3 + 4);
            Intrinsics.g(r10, "this as java.lang.String).substring(startIndex)");
            goto L33
        L30:
            throw new ProtocolException("Unexpected status line: " + r9);
        L35:
            throw new ProtocolException("Unexpected status line: " + r9);
        L37:
            throw new ProtocolException("Unexpected status line: " + r9);
        L11:
            if (r4 != 1) goto L14;
            r5 = Protocol.f96519d;
            goto L21
        L14:
            throw new ProtocolException("Unexpected status line: " + r9);
        L17:
            throw new ProtocolException("Unexpected status line: " + r9);
        L19:
            if (StringsKt.a0(r9, "ICY ", false, 2, null) == false) goto L39;
            r5 = Protocol.f96518c;
            r3 = 4;
            goto L21
        L39:
            throw new ProtocolException("Unexpected status line: " + r9);
        }

        private Companion() {
        }
    }

    static {
        f96848d = new Companion(null);
    }

    public StatusLine(Protocol r3, int r4, String r5) {
        Intrinsics.h(r3, "protocol");
        Intrinsics.h(r5, PglCryptUtils.KEY_MESSAGE);
        this.f96849a = r3;
        this.f96850b = r4;
        this.f96851c = r5;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        if (this.f96849a != Protocol.f96518c) goto L5;
        r3.append("HTTP/1.0");
    L6:
        r3.append(TokenParser.SP);
        r3.append(this.f96850b);
        r3.append(TokenParser.SP);
        r3.append(this.f96851c);
        String r4 = r3.toString();
        Intrinsics.g(r4, "StringBuilder().apply(builderAction).toString()");
        return r4;
    L5:
        r3.append("HTTP/1.1");
        goto L6
    }
}
