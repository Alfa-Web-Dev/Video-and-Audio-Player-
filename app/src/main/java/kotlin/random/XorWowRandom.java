package kotlin.random;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0000\u0018\u0000 \u001b2\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u001cB9\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fB\u0019\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006\u001d"}, d2 = {"Lkotlin/random/XorWowRandom;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "x", "y", "z", "w", "v", "addend", "<init>", "(IIIIII)V", "seed1", "seed2", "(II)V", "o", "()I", "bitCount", "f", "(I)I", "c", "I", "d", "e", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class XorWowRandom extends Random implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Companion f86670i = null;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f86671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f86673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f86674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f86675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f86676h;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlin/random/XorWowRandom$Companion;", "", "<init>", "()V", "serialVersionUID", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86670i = new Companion(null);
    }

    public XorWowRandom(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.f86671c = r3;
        this.f86672d = r4;
        this.f86673e = r5;
        this.f86674f = r6;
        this.f86675g = r7;
        this.f86676h = r8;
        if (((((r3 | r4) | r5) | r6) | r7) == 0) goto L10;
        int r9 = 0;
    L6:
        if (r9 >= 64) goto L8;
        o();
        r9 = r9 + 1;
        goto L6
    L8:
        return;
    L10:
        throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
    }

    @Override // kotlin.random.Random
    public int f(int r3) {
        return RandomKt.i(o(), r3);
    }

    @Override // kotlin.random.Random
    public int o() {
        int r3 = this.f86671c;
        int r4 = r3 ^ (r3 >>> 2);
        this.f86671c = this.f86672d;
        this.f86672d = this.f86673e;
        this.f86673e = this.f86674f;
        int r5 = this.f86675g;
        this.f86674f = r5;
        int r6 = ((r4 ^ (r4 << 1)) ^ r5) ^ (r5 << 4);
        this.f86675g = r6;
        int r7 = this.f86676h + 362437;
        this.f86676h = r7;
        return r6 + r7;
    }

    public XorWowRandom(int r8, int r9) {
        this(r8, r9, 0, 0, ~r8, (r8 << 10) ^ (r9 >>> 4));
    }
}
