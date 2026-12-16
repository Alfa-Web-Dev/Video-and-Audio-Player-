package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class r32 implements u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8 f13499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u8 f13500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f13501c;

    public r32(u8 r3, u8 r4, Function1 r5) {
        Intrinsics.h(r3, "multiFormatAdRendererMap");
        Intrinsics.h(r4, "rendererMap");
        Intrinsics.h(r5, "adWrapper");
        this.f13499a = r3;
        this.f13500b = r4;
        this.f13501c = r5;
    }

    @Override // ads_mobile_sdk.u8
    public final m2 a(String r3) {
        Intrinsics.h(r3, "name");
        m2 r4 = this.f13500b.a(r3);
        if (r4 == null) goto L7;
        return new q32(r4, this);
    L7:
        if (this.f13499a.a(r3) != null) goto L9;
        return null;
    L9:
        return this.f13499a.a(r3);
    }
}
