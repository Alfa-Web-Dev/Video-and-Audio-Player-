package com.bytedance.sdk.openadsdk.core.settings;

import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface jdl {
    public static final nf<Set<String>> nf = null;
    public static final nf<JSONObject> qam = null;

    public interface nf<T> {
        T nf(String r3);
    }

    public interface qam {
        qam qam(String r3);

        qam qam(String r3, float r4);

        qam qam(String r3, int r4);

        qam qam(String r3, long r4);

        qam qam(String r3, String r4);

        qam qam(String r3, boolean r4);

        void qam();
    }

    static {
        qam = new AnonymousClass1();
        nf = new AnonymousClass2();
    }

    void qam(JSONObject r3);
}
