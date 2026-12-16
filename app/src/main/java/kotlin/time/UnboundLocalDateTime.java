package kotlin.time;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u001a"}, d2 = {"Lkotlin/time/UnboundLocalDateTime;", "", "", "year", "month", "day", "hour", "minute", "second", "nanosecond", "<init>", "(IIIIIII)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "I", "g", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "c", "e", "f", CmcdData.STREAMING_FORMAT_HLS, "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalTime
final class UnboundLocalDateTime {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f91034h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f91035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f91036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f91037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f91038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f91039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f91040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f91041g;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/time/UnboundLocalDateTime$Companion;", "", "<init>", "()V", "Lkotlin/time/Instant;", "instant", "Lkotlin/time/UnboundLocalDateTime;", "a", "(Lkotlin/time/Instant;)Lkotlin/time/UnboundLocalDateTime;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final UnboundLocalDateTime a(Instant r25) {
            Intrinsics.h(r25, "instant");
            long r3 = r25.k();
            long r6 = r3 / 86400;
            if ((r3 ^ 86400) < 0) goto L5;
        L7:
            long r4 = r3 % 86400;
            int r5 = (int) (r4 + (86400 & (((r4 ^ 86400) & ((-r4) | r4)) >> 63)));
            long r7 = (r6 + ((long) 719528)) - ((long) 60);
            if (r7 >= 0) goto L10;
            long r8 = 146097;
            long r14 = ((r7 + 1) / r8) - 1;
            long r12 = ((long) 400) * r14;
            r7 = r7 + ((-r14) * r8);
        L11:
            long r9 = 400;
            long r10 = ((r9 * r7) + ((long) 591)) / ((long) 146097);
            long r11 = 365;
            long r13 = 4;
            long r15 = 100;
            long r16 = r7 - ((((r11 * r10) + (r10 / r13)) - (r10 / r15)) + (r10 / r9));
            if (r16 >= 0) goto L14;
            r10 = r10 - 1;
            r16 = r7 - ((((r11 * r10) + (r10 / r13)) - (r10 / r15)) + (r10 / r9));
        L14:
            long r17 = r10 + r12;
            int r18 = (int) r16;
            int r19 = ((r18 * 5) + 2) / 153;
            int r110 = r5 / 3600;
            int r20 = r5 - (r110 * 3600);
            int r111 = r20 / 60;
            return new UnboundLocalDateTime((int) (r17 + ((long) (r19 / 10))), ((r19 + 2) % 12) + 1, (r18 - (((r19 * 306) + 5) / 10)) + 1, r110, r111, r20 - (r111 * 60), r25.o());
        L10:
            r12 = 0;
            goto L11
        L5:
            if ((r6 * 86400) == r3) goto L7;
            r6 = r6 - 1;
            goto L7
        }

        private Companion() {
        }
    }

    static {
        f91034h = new Companion(null);
    }

    public UnboundLocalDateTime(int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        this.f91035a = r3;
        this.f91036b = r4;
        this.f91037c = r5;
        this.f91038d = r6;
        this.f91039e = r7;
        this.f91040f = r8;
        this.f91041g = r9;
    }

    public final int a() {
        return this.f91037c;
    }

    public final int b() {
        return this.f91038d;
    }

    public final int c() {
        return this.f91039e;
    }

    public final int d() {
        return this.f91036b;
    }

    public final int e() {
        return this.f91041g;
    }

    public final int f() {
        return this.f91040f;
    }

    public final int g() {
        return this.f91035a;
    }

    public String toString() {
        return "UnboundLocalDateTime(" + this.f91035a + '-' + this.f91036b + '-' + this.f91037c + TokenParser.SP + this.f91038d + ':' + this.f91039e + ':' + this.f91040f + '.' + this.f91041g + ')';
    }
}
