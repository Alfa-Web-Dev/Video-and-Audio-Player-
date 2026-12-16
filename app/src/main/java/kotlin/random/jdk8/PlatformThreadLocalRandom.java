package kotlin.random.jdk8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.AbstractPlatformRandom;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlin/random/jdk8/PlatformThreadLocalRandom;", "Lkotlin/random/AbstractPlatformRandom;", "<init>", "()V", "", TypedValues.TransitionType.S_FROM, "until", CampaignEx.JSON_KEY_AD_Q, "(II)I", "", CmcdData.STREAMING_FORMAT_SS, "(J)J", "t", "(JJ)J", "", CampaignEx.JSON_KEY_AD_K, "(D)D", "Ljava/util/Random;", "u", "()Ljava/util/Random;", "impl", "kotlin-stdlib-jdk8"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlatformThreadLocalRandom extends AbstractPlatformRandom {
    public PlatformThreadLocalRandom() {
    }

    @Override // kotlin.random.Random
    public double k(double r3) {
        return ThreadLocalRandom.current().nextDouble(r3);
    }

    @Override // kotlin.random.Random
    public int q(int r3, int r4) {
        return ThreadLocalRandom.current().nextInt(r3, r4);
    }

    @Override // kotlin.random.Random
    public long s(long r3) {
        return ThreadLocalRandom.current().nextLong(r3);
    }

    @Override // kotlin.random.Random
    public long t(long r3, long r4) {
        return ThreadLocalRandom.current().nextLong(r3, r4);
    }

    @Override // kotlin.random.AbstractPlatformRandom
    public Random u() {
        ThreadLocalRandom r3 = ThreadLocalRandom.current();
        Intrinsics.g(r3, "current(...)");
        return r3;
    }
}
