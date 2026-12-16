package ads_mobile_sdk;

import com.google.common.io.ByteStreams;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class rt0 implements ut0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f13992a;

    public rt0(byte[] r3) {
        this.f13992a = r3;
    }

    @Override // ads_mobile_sdk.ut0
    public final Object a() {
        return this.f13992a;
    }

    @Override // ads_mobile_sdk.ut0
    public final Object a(FileInputStream r3) {
        return ByteStreams.j(r3);
    L4:
        e = move-exception;
        throw new st0("Cannot read bytes.", e);
    }

    @Override // ads_mobile_sdk.ut0
    public final void a(Object r3, FileOutputStream r4) {
        r4.write((byte[]) r3);
    }
}
