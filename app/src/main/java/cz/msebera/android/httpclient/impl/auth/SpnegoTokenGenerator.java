package cz.msebera.android.httpclient.impl.auth;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface SpnegoTokenGenerator {
    byte[] generateSpnegoDERObject(byte[] r3) throws IOException;
}
