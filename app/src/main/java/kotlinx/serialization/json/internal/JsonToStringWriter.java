package kotlinx.serialization.json.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%¨\u0006'"}, d2 = {"Lkotlinx/serialization/json/internal/JsonToStringWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "<init>", "()V", "", "firstEscapedChar", "currentSize", "", TypedValues.Custom.S_STRING, "", "d", "(IILjava/lang/String;)V", "expected", "e", "(I)V", "oldSize", "additional", "f", "(II)I", "", "value", "writeLong", "(J)V", "", "char", "a", "(C)V", "text", "c", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "[C", "array", "I", "size", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JsonToStringWriter implements InternalJsonWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f93314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93315b;

    public JsonToStringWriter() {
        this.f93314a = CharArrayPool.f93264c.d();
    }

    private final void d(int r6, int r7, String r8) {
        int r3 = r8.length();
    L4:
        if (r6 >= r3) goto L16;
        int r9 = f(r7, 2);
        char r4 = r8.charAt(r6);
        if (r4 >= StringOpsKt.a().length) goto L14;
        byte r5 = StringOpsKt.a()[r4];
        if (r5 != 0) goto L11;
        int r10 = r9 + 1;
        this.f93314a[r9] = r4;
    L10:
        r7 = r10;
    L15:
        r6 = r6 + 1;
        goto L4
    L11:
        if (r5 != 1) goto L13;
        String r11 = StringOpsKt.b()[r4];
        Intrinsics.e(r11);
        int r12 = f(r9, r11.length());
        r11.getChars(0, r11.length(), this.f93314a, r12);
        r7 = r12 + r11.length();
        this.f93315b = r7;
        goto L15
    L13:
        char[] r13 = this.f93314a;
        r13[r9] = TokenParser.ESCAPE;
        r13[r9 + 1] = (char) r5;
        r7 = r9 + 2;
        this.f93315b = r7;
        goto L15
    L14:
        r10 = r9 + 1;
        this.f93314a[r9] = r4;
        goto L10
    L16:
        int r14 = f(r7, 1);
        this.f93314a[r14] = TokenParser.DQUOTE;
        this.f93315b = r14 + 1;
    }

    private final void e(int r3) {
        f(this.f93315b, r3);
    }

    private final int f(int r3, int r4) {
        int r5 = r4 + r3;
        char[] r6 = this.f93314a;
        if (r6.length > r5) goto L5;
        char[] r7 = Arrays.copyOf(r6, RangesKt.e(r5, r3 * 2));
        Intrinsics.g(r7, "copyOf(...)");
        this.f93314a = r7;
    L5:
        return r3;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void a(char r4) {
        e(1);
        char[] r3 = this.f93314a;
        int r5 = this.f93315b;
        this.f93315b = r5 + 1;
        r3[r5] = r4;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void b(String r8) {
        Intrinsics.h(r8, "text");
        e(r8.length() + 2);
        char[] r3 = this.f93314a;
        int r4 = this.f93315b;
        int r5 = r4 + 1;
        r3[r4] = TokenParser.DQUOTE;
        int r6 = r8.length();
        r8.getChars(0, r6, r3, r5);
        int r7 = r6 + r5;
        int r9 = r5;
    L3:
        if (r9 >= r7) goto L11;
        char r10 = r3[r9];
        if (r10 >= StringOpsKt.a().length) goto L10;
        if (StringOpsKt.a()[r10] == 0) goto L10;
        d(r9 - r5, r9, r8);
        return;
    L10:
        r9 = r9 + 1;
        goto L3
    L11:
        r3[r7] = TokenParser.DQUOTE;
        this.f93315b = r7 + 1;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void c(String r6) {
        Intrinsics.h(r6, "text");
        int r3 = r6.length();
        if (r3 != 0) goto L5;
        return;
    L5:
        e(r3);
        r6.getChars(0, r6.length(), this.f93314a, this.f93315b);
        this.f93315b += r3;
    }

    public void g() {
        CharArrayPool.f93264c.c(this.f93314a);
    }

    public String toString() {
        return new String(this.f93314a, 0, this.f93315b);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeLong(long r3) {
        c(String.valueOf(r3));
    }
}
