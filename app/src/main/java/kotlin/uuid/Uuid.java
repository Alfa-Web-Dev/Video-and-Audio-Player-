package kotlin.uuid;

import androidx.collection.a;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001)B\u0019\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0000H\u0097\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R \u0010\u0006\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b%\u0010 \u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\"¨\u0006*"}, d2 = {"Lkotlin/uuid/Uuid;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "mostSignificantBits", "leastSignificantBits", "<init>", "(JJ)V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "other", "", "equals", "(Ljava/lang/Object;)Z", "", "f", "(Lkotlin/uuid/Uuid;)I", "hashCode", "()I", "a", "J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "getMostSignificantBits$annotations", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CmcdData.STREAMING_FORMAT_HLS, "getLeastSignificantBits$annotations", "c", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalUuidApi
public final class Uuid implements Comparable<Uuid>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f91044c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Uuid f91045d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f91046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f91047b;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lkotlin/uuid/Uuid$Companion;", "", "<init>", "()V", "", "mostSignificantBits", "leastSignificantBits", "Lkotlin/uuid/Uuid;", "a", "(JJ)Lkotlin/uuid/Uuid;", "", "uuidString", "c", "(Ljava/lang/String;)Lkotlin/uuid/Uuid;", "NIL", "Lkotlin/uuid/Uuid;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/uuid/Uuid;", "", "SIZE_BYTES", "I", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Uuid a(long r7, long r9) {
            if (r7 != 0) goto L9;
            if (r9 != 0) goto L9;
            return b();
        L9:
            return new Uuid(r7, r9, null);
        }

        public final Uuid b() {
            return Uuid.d();
        }

        public final Uuid c(String r4) {
            Intrinsics.h(r4, "uuidString");
            int r3 = r4.length();
            if (r3 == 32) goto L11;
            if (r3 != 36) goto L9;
            return UuidKt__UuidJVMKt.d(r4);
        L9:
            throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + UuidKt__UuidKt.e(r4, 64) + "\" of length " + r4.length());
        L11:
            return UuidKt__UuidJVMKt.c(r4);
        }

        private Companion() {
        }
    }

    static {
        f91044c = new Companion(null);
        f91045d = new Uuid(0, 0);
    }

    public /* synthetic */ Uuid(long r3, long r4, DefaultConstructorMarker r5) {
        this(r3, r4);
    }

    public static final /* synthetic */ Uuid d() {
        return f91045d;
    }

    private final void readObject(ObjectInputStream r3) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return UuidKt__UuidJVMKt.b(this);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Uuid r3) {
        return f(r3);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Uuid) == true) goto L8;
        return false;
    L8:
        Uuid r9 = (Uuid) r8;
        if (this.f91046a == r9.f91046a) goto L11;
    L13:
        return false;
    L11:
        if (this.f91047b != r9.f91047b) goto L13;
        return true;
    }

    public int f(Uuid r5) {
        Intrinsics.h(r5, "other");
        long r3 = this.f91046a;
        if (r3 == r5.f91046a) goto L7;
        return a.a(ULong.b(r3), ULong.b(r5.f91046a));
    L7:
        return a.a(ULong.b(this.f91047b), ULong.b(r5.f91047b));
    }

    public final long h() {
        return this.f91047b;
    }

    public int hashCode() {
        return Long.hashCode(this.f91046a ^ this.f91047b);
    }

    public final long i() {
        return this.f91046a;
    }

    public final String k() {
        byte[] r3 = new byte[36];
        UuidKt__UuidJVMKt.a(this.f91046a, r3, 0, 0, 4);
        r3[8] = 45;
        UuidKt__UuidJVMKt.a(this.f91046a, r3, 9, 4, 6);
        r3[13] = 45;
        UuidKt__UuidJVMKt.a(this.f91046a, r3, 14, 6, 8);
        r3[18] = 45;
        UuidKt__UuidJVMKt.a(this.f91047b, r3, 19, 0, 2);
        r3[23] = 45;
        UuidKt__UuidJVMKt.a(this.f91047b, r3, 24, 2, 8);
        return StringsKt.H(r3);
    }

    public String toString() {
        return k();
    }

    private Uuid(long r3, long r4) {
        this.f91046a = r3;
        this.f91047b = r4;
    }
}
