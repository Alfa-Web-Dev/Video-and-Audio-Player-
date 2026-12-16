package kotlin.random;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlin/random/AbstractPlatformRandom;", "Lkotlin/random/Random;", "<init>", "()V", "", "bitCount", "f", "(I)I", "o", "()I", "until", "p", "", "r", "()J", "", "g", "()Z", "", "j", "()D", "", "n", "()F", "", "array", CmcdData.STREAMING_FORMAT_HLS, "([B)[B", "Ljava/util/Random;", "u", "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractPlatformRandom extends Random {
    public AbstractPlatformRandom() {
    }

    @Override // kotlin.random.Random
    public int f(int r3) {
        return RandomKt.i(u().nextInt(), r3);
    }

    @Override // kotlin.random.Random
    public boolean g() {
        return u().nextBoolean();
    }

    @Override // kotlin.random.Random
    public byte[] h(byte[] r3) {
        Intrinsics.h(r3, "array");
        u().nextBytes(r3);
        return r3;
    }

    @Override // kotlin.random.Random
    public double j() {
        return u().nextDouble();
    }

    @Override // kotlin.random.Random
    public float n() {
        return u().nextFloat();
    }

    @Override // kotlin.random.Random
    public int o() {
        return u().nextInt();
    }

    @Override // kotlin.random.Random
    public int p(int r3) {
        return u().nextInt(r3);
    }

    @Override // kotlin.random.Random
    public long r() {
        return u().nextLong();
    }

    public abstract java.util.Random u();
}
