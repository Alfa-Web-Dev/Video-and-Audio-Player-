package kotlin.reflect.jvm.internal.impl.types.model;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;

/* JADX INFO: loaded from: classes7.dex */
public final enum TypeVariance extends Enum<TypeVariance> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeVariance f90527b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TypeVariance f90528c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypeVariance f90529d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ TypeVariance[] f90530e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90531a;

    static {
        f90527b = new TypeVariance(HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, 0, "in");
        f90528c = new TypeVariance(HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, 1, "out");
        f90529d = new TypeVariance("INV", 2, "");
        f90530e = d();
    }

    private TypeVariance(String r3, int r4, String r5) {
        super(r3, r4);
        this.f90531a = r5;
    }

    private static final /* synthetic */ TypeVariance[] d() {
        return new TypeVariance[]{f90527b, f90528c, f90529d};
    }

    public static TypeVariance valueOf(String r3) {
        return (TypeVariance) Enum.valueOf(TypeVariance.class, r3);
    }

    public static TypeVariance[] values() {
        return (TypeVariance[]) f90530e.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f90531a;
    }
}
