package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.vungle.ads.internal.protos.Sdk;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\b\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001a"}, d2 = {"Lkotlinx/serialization/json/internal/CharMappings;", "", "<init>", "()V", "", "f", "e", "", "c", "", "esc", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IC)V", "a", "(CC)V", "", "cl", "d", "(IB)V", "(CB)V", "", "[C", "ESCAPE_2_CHAR", "", "[B", "CHAR_TO_TOKEN", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CharMappings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CharMappings f93268a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f93269b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f93270c = null;

    static {
        CharMappings r3 = new CharMappings();
        f93268a = r3;
        f93269b = new char[Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE];
        f93270c = new byte[Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE];
        r3.f();
        r3.e();
    }

    private CharMappings() {
    }

    private final void a(char r3, char r4) {
        b(r3, r4);
    }

    private final void b(int r3, char r4) {
        if (r4 == 'u') goto L6;
        f93269b[r4] = (char) r3;
        return;
    }

    private final void c(char r3, byte r4) {
        d(r3, r4);
    }

    private final void d(int r3, byte r4) {
        f93270c[r3] = r4;
    }

    private final void e() {
        int r3 = 0;
    L4:
        if (r3 >= 33) goto L6;
        d(r3, (byte) 127);
        r3 = r3 + 1;
        goto L4
    L6:
        d(9, (byte) 3);
        d(10, (byte) 3);
        d(13, (byte) 3);
        d(32, (byte) 3);
        c(',', (byte) 4);
        c(':', (byte) 5);
        c('{', (byte) 6);
        c('}', (byte) 7);
        c('[', (byte) 8);
        c(']', (byte) 9);
        c(TokenParser.DQUOTE, (byte) 1);
        c(TokenParser.ESCAPE, (byte) 2);
    }

    private final void f() {
        int r3 = 0;
    L4:
        if (r3 >= 32) goto L6;
        b(r3, 'u');
        r3 = r3 + 1;
        goto L4
    L6:
        b(8, 'b');
        b(9, 't');
        b(10, 'n');
        b(12, 'f');
        b(13, 'r');
        a('/', '/');
        a(TokenParser.DQUOTE, TokenParser.DQUOTE);
        a(TokenParser.ESCAPE, TokenParser.ESCAPE);
    }
}
