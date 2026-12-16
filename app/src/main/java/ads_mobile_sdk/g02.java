package ads_mobile_sdk;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public interface g02 extends h02 {

    public interface a extends h02, Cloneable {
        g02 a();
    }

    void a(e00 r3);

    jm2 getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    void writeTo(OutputStream r3);
}
