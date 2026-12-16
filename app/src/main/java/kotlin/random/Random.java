package kotlin.random;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.muxer.MuxerUtil;
import androidx.webkit.Profile;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\b'\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J+\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lkotlin/random/Random;", "", "<init>", "()V", "", "bitCount", "f", "(I)I", "o", "()I", "until", "p", TypedValues.TransitionType.S_FROM, CampaignEx.JSON_KEY_AD_Q, "(II)I", "", "r", "()J", CmcdData.STREAMING_FORMAT_SS, "(J)J", "t", "(JJ)J", "", "g", "()Z", "", "j", "()D", CampaignEx.JSON_KEY_AD_K, "(D)D", CmcdData.OBJECT_TYPE_MANIFEST, "(DD)D", "", "n", "()F", "", "array", "fromIndex", "toIndex", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([BII)[B", CmcdData.STREAMING_FORMAT_HLS, "([B)[B", "a", Profile.DEFAULT_PROFILE_NAME, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public abstract class Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Default f86667a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f86668b = null;

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u00018B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "bitCount", "f", "(I)I", "o", "()I", "until", "p", TypedValues.TransitionType.S_FROM, CampaignEx.JSON_KEY_AD_Q, "(II)I", "", "r", "()J", CmcdData.STREAMING_FORMAT_SS, "(J)J", "t", "(JJ)J", "", "g", "()Z", "", "j", "()D", CampaignEx.JSON_KEY_AD_K, "(D)D", CmcdData.OBJECT_TYPE_MANIFEST, "(DD)D", "", "n", "()F", "", "array", CmcdData.STREAMING_FORMAT_HLS, "([B)[B", "fromIndex", "toIndex", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([BII)[B", "defaultRandom", "Lkotlin/random/Random;", "Serialized", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends Random implements Serializable {

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lkotlin/random/Random$Default$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "serialVersionUID", "", "readResolve", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class Serialized implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Serialized f86669a = null;
            private static final long serialVersionUID = 0;

            static {
                f86669a = new Serialized();
            }

            private Serialized() {
            }

            private final Object readResolve() {
                return Random.f86667a;
            }
        }

        public /* synthetic */ Default(DefaultConstructorMarker r3) {
            this();
        }

        private final void readObject(ObjectInputStream r3) {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() {
            return Serialized.f86669a;
        }

        @Override // kotlin.random.Random
        public int f(int r3) {
            return Random.d().f(r3);
        }

        @Override // kotlin.random.Random
        public boolean g() {
            return Random.d().g();
        }

        @Override // kotlin.random.Random
        public byte[] h(byte[] r3) {
            Intrinsics.h(r3, "array");
            return Random.d().h(r3);
        }

        @Override // kotlin.random.Random
        public byte[] i(byte[] r3, int r4, int r5) {
            Intrinsics.h(r3, "array");
            return Random.d().i(r3, r4, r5);
        }

        @Override // kotlin.random.Random
        public double j() {
            return Random.d().j();
        }

        @Override // kotlin.random.Random
        public double k(double r3) {
            return Random.d().k(r3);
        }

        @Override // kotlin.random.Random
        public double m(double r3, double r4) {
            return Random.d().m(r3, r4);
        }

        @Override // kotlin.random.Random
        public float n() {
            return Random.d().n();
        }

        @Override // kotlin.random.Random
        public int o() {
            return Random.d().o();
        }

        @Override // kotlin.random.Random
        public int p(int r3) {
            return Random.d().p(r3);
        }

        @Override // kotlin.random.Random
        public int q(int r3, int r4) {
            return Random.d().q(r3, r4);
        }

        @Override // kotlin.random.Random
        public long r() {
            return Random.d().r();
        }

        @Override // kotlin.random.Random
        public long s(long r3) {
            return Random.d().s(r3);
        }

        @Override // kotlin.random.Random
        public long t(long r3, long r4) {
            return Random.d().t(r3, r4);
        }

        private Default() {
        }
    }

    static {
        f86667a = new Default(null);
        f86668b = PlatformImplementationsKt.f86428a.b();
    }

    public Random() {
    }

    public static final /* synthetic */ Random d() {
        return f86668b;
    }

    public abstract int f(int r3);

    public boolean g() {
        if (f(1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public byte[] h(byte[] r3) {
        Intrinsics.h(r3, "array");
        return i(r3, 0, r3.length);
    }

    public byte[] i(byte[] r7, int r8, int r9) {
        Intrinsics.h(r7, "array");
        if (r8 < 0) goto L20;
        if (r8 > r7.length) goto L20;
        if (r9 < 0) goto L20;
        if (r9 > r7.length) goto L20;
        if (r8 > r9) goto L18;
        int r3 = (r9 - r8) / 4;
        int r4 = 0;
        int r5 = 0;
    L11:
        if (r5 >= r3) goto L13;
        int r6 = o();
        r7[r8] = (byte) r6;
        r7[r8 + 1] = (byte) (r6 >>> 8);
        r7[r8 + 2] = (byte) (r6 >>> 16);
        r7[r8 + 3] = (byte) (r6 >>> 24);
        r8 = r8 + 4;
        r5 = r5 + 1;
        goto L11
    L13:
        int r10 = r9 - r8;
        int r11 = f(r10 * 8);
    L14:
        if (r4 >= r10) goto L16;
        r7[r8 + r4] = (byte) (r11 >>> (r4 * 8));
        r4 = r4 + 1;
        goto L14
    L16:
        return r7;
    L18:
        throw new IllegalArgumentException(("fromIndex (" + r8 + ") must be not greater than toIndex (" + r9 + ").").toString());
    L20:
        throw new IllegalArgumentException(("fromIndex (" + r8 + ") or toIndex (" + r9 + ") are out of range: 0.." + r7.length + '.').toString());
    }

    public double j() {
        return PlatformRandomKt.a(f(26), f(27));
    }

    public double k(double r3) {
        return m(0.0d, r3);
    }

    public double m(double r7, double r9) {
        RandomKt.d(r7, r9);
        double r3 = r9 - r7;
        if (Double.isInfinite(r3) == true) goto L5;
    L9:
        double r8 = r7 + (j() * r3);
    L11:
        if (r8 >= r9) goto L13;
        return r8;
    L13:
        return Math.nextAfter(r9, Double.NEGATIVE_INFINITY);
    L5:
        if (Math.abs(r7) > Double.MAX_VALUE) goto L9;
        if (Math.abs(r9) > Double.MAX_VALUE) goto L9;
        double r4 = 2;
        double r5 = j() * ((r9 / r4) - (r7 / r4));
        r8 = (r7 + r5) + r5;
        goto L11
    }

    public float n() {
        return f(24) / 1.6777216E7f;
    }

    public int o() {
        return f(32);
    }

    public int p(int r3) {
        return q(0, r3);
    }

    public int q(int r4, int r5) {
        RandomKt.e(r4, r5);
        int r3 = r5 - r4;
        if (r3 > 0) goto L12;
        if (r3 == Integer.MIN_VALUE) goto L12;
    L7:
        int r6 = o();
        if (r4 > r6) goto L7;
        if (r6 >= r5) goto L7;
        return r6;
    L12:
        if (((-r3) & r3) != r3) goto L14;
        int r7 = f(RandomKt.g(r3));
    L18:
        return r4 + r7;
    L14:
        int r8 = o() >>> 1;
        int r9 = r8 % r3;
        if (((r8 - r9) + (r3 - 1)) < 0) goto L14;
        r7 = r9;
        goto L18
    }

    public long r() {
        return (((long) o()) << 32) + ((long) o());
    }

    public long s(long r3) {
        return t(0, r3);
    }

    public long t(long r10, long r12) {
        RandomKt.f(r10, r12);
        long r3 = r12 - r10;
        if (r3 > 0) goto L5;
    L18:
        long r4 = r();
        if (r10 > r4) goto L18;
        if (r4 >= r12) goto L18;
        return r4;
    L5:
        if (((-r3) & r3) != r3) goto L13;
        int r13 = (int) r3;
        int r5 = (int) (r3 >>> 32);
        if (r13 == 0) goto L10;
        int r14 = f(RandomKt.g(r13));
    L9:
        long r15 = ((long) r14) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    L17:
        return r10 + r15;
    L10:
        if (r5 != 1) goto L12;
        r14 = o();
        goto L9
    L12:
        r15 = (((long) f(RandomKt.g(r5))) << 32) + (((long) o()) & MuxerUtil.UNSIGNED_INT_MAX_VALUE);
    L13:
        long r16 = r() >>> 1;
        long r6 = r16 % r3;
        if (((r16 - r6) + (r3 - 1)) < 0) goto L13;
        r15 = r6;
        goto L17
    }
}
