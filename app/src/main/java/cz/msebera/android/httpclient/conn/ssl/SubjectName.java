package cz.msebera.android.httpclient.conn.ssl;

import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
final class SubjectName {
    static final int DNS = 2;
    static final int IP = 7;
    private final int type;
    private final String value;

    SubjectName(String r3, int r4) {
        this.value = (String) Args.notNull(r3, "Value");
        this.type = Args.positive(r4, "Type");
    }

    static SubjectName DNS(String r3) {
        return new SubjectName(r3, 2);
    }

    static SubjectName IP(String r3) {
        return new SubjectName(r3, 7);
    }

    public int getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}
