package cz.msebera.android.httpclient.client.cache;

/* JADX INFO: loaded from: classes6.dex */
public class InputLimit {
    private boolean reached;
    private final long value;

    public InputLimit(long r3) {
        this.value = r3;
        this.reached = false;
    }

    public long getValue() {
        return this.value;
    }

    public boolean isReached() {
        return this.reached;
    }

    public void reached() {
        this.reached = true;
    }
}
