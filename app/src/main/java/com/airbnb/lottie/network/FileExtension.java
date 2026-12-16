package com.airbnb.lottie.network;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final enum FileExtension extends Enum<FileExtension> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileExtension f23082b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FileExtension f23083c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FileExtension f23084d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ FileExtension[] f23085e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23086a;

    static {
        f23082b = new FileExtension("JSON", 0, ".json");
        f23083c = new FileExtension("ZIP", 1, ".zip");
        f23084d = new FileExtension("GZIP", 2, ".gz");
        f23085e = d();
    }

    private FileExtension(String r3, int r4, String r5) {
        super(r3, r4);
        this.f23086a = r5;
    }

    private static /* synthetic */ FileExtension[] d() {
        return new FileExtension[]{f23082b, f23083c, f23084d};
    }

    public static FileExtension valueOf(String r3) {
        return (FileExtension) Enum.valueOf(FileExtension.class, r3);
    }

    public static FileExtension[] values() {
        return (FileExtension[]) f23085e.clone();
    }

    public String h() {
        return ".temp" + this.f23086a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f23086a;
    }
}
