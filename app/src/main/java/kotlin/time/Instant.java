package kotlin.time;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001&B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001a¨\u0006'"}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "other", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/time/Instant;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "J", CampaignEx.JSON_KEY_AD_K, "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "o", "c", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
@ExperimentalTime
public final class Instant implements Comparable<Instant>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f91013c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Instant f91014d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Instant f91015e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f91016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f91017b;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lkotlin/time/Instant$Companion;", "", "<init>", "()V", "", "epochSeconds", "nanosecondAdjustment", "Lkotlin/time/Instant;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJ)Lkotlin/time/Instant;", "", "a", "(JI)Lkotlin/time/Instant;", "MIN", "Lkotlin/time/Instant;", "d", "()Lkotlin/time/Instant;", "MAX", "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Instant a(long r3, int r5) {
            return b(r3, r5);
        }

        public final Instant b(long r11, long r13) {
            long r3 = r13 / 1000000000;
            if ((r13 ^ 1000000000) < 0) goto L5;
        L7:
            long r4 = r11 + r3;
            if ((r11 ^ r4) >= 0) goto L18;
            if ((r3 ^ r11) < 0) goto L18;
            if (r11 <= 0) goto L16;
            return Instant.f91013c.c();
        L16:
            return Instant.f91013c.d();
        L18:
            if (r4 >= (-31557014167219200L)) goto L22;
            return d();
        L22:
            if (r4 > 31556889864403199L) goto L24;
            long r14 = r13 % 1000000000;
            return new Instant(r4, (int) (r14 + ((((r14 ^ 1000000000) & ((-r14) | r14)) >> 63) & 1000000000)));
        L24:
            return c();
        L5:
            if ((r3 * 1000000000) == r13) goto L7;
            r3 = r3 - 1;
            goto L7
        }

        public final Instant c() {
            return Instant.d();
        }

        public final Instant d() {
            return Instant.h();
        }

        private Companion() {
        }
    }

    static {
        f91013c = new Companion(null);
        f91014d = new Instant(-31557014167219200L, 0);
        f91015e = new Instant(31556889864403199L, 999999999);
    }

    public Instant(long r3, int r5) {
        this.f91016a = r3;
        this.f91017b = r5;
        if ((-31557014167219200L) > r3) goto L8;
        if (r3 >= 31556889864403200L) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
    }

    public static final /* synthetic */ Instant d() {
        return f91015e;
    }

    public static final /* synthetic */ Instant h() {
        return f91014d;
    }

    private final void readObject(ObjectInputStream r3) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return InstantJvmKt.a(this);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Instant r3) {
        return i(r3);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L4;
        return true;
    L4:
        if ((r5 instanceof Instant) == false) goto L10;
        Instant r6 = (Instant) r5;
        if (this.f91016a == r6.f91016a) goto L8;
        return false;
    L8:
        if (this.f91017b == r6.f91017b) goto L16;
        return false;
    L16:
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f91016a) + (this.f91017b * 51);
    }

    public int i(Instant r5) {
        Intrinsics.h(r5, "other");
        int r3 = Intrinsics.k(this.f91016a, r5.f91016a);
        if (r3 == 0) goto L6;
        return r3;
    L6:
        return Intrinsics.j(this.f91017b, r5.f91017b);
    }

    public final long k() {
        return this.f91016a;
    }

    public final int o() {
        return this.f91017b;
    }

    public String toString() {
        return InstantKt.a(this);
    }
}
