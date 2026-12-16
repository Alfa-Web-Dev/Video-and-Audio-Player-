package retrofit2;

import okhttp3.Request;

/* JADX INFO: loaded from: classes8.dex */
public interface Call<T> extends Cloneable {
    Request H();

    boolean I();

    void cancel();

    /* JADX INFO: renamed from: clone */
    Call mo483clone();

    void d(Callback r3);
}
