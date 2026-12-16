package cz.msebera.android.httpclient.entity.mime;

/* JADX INFO: loaded from: classes6.dex */
public class MinimalField {
    private final String name;
    private final String value;

    public MinimalField(String r3, String r4) {
        this.name = r3;
        this.value = r4;
    }

    public String getBody() {
        return this.value;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name + ": " + this.value;
    }
}
