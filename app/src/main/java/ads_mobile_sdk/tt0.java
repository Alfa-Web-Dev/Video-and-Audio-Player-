package ads_mobile_sdk;

import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class tt0 implements ut0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g02 f15621a;

    public tt0(sz2 r3) {
        this.f15621a = r3;
    }

    @Override // ads_mobile_sdk.ut0
    public final Object a() {
        return this.f15621a;
    }

    @Override // ads_mobile_sdk.ut0
    public final Object a(FileInputStream r3) {
        return (g02) this.f15621a.getParserForType().a(r3, bt0.a());
    L4:
        e = move-exception;
        throw new st0("Cannot read proto.", e);
    }

    @Override // ads_mobile_sdk.ut0
    public final void a(Object r3, FileOutputStream r4) {
        ((g02) r3).writeTo(r4);
    }
}
