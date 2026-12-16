package org.apache.http.impl.auth;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface SpnegoTokenGenerator {
    byte[] generateSpnegoDERObject(byte[] r3) throws IOException;
}
