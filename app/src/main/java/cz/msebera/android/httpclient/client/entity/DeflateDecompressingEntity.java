package cz.msebera.android.httpclient.client.entity;

import cz.msebera.android.httpclient.HttpEntity;

/* JADX INFO: loaded from: classes6.dex */
public class DeflateDecompressingEntity extends DecompressingEntity {
    public DeflateDecompressingEntity(HttpEntity r3) {
        super(r3, DeflateInputStreamFactory.getInstance());
    }
}
