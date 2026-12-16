package org.jaudiotagger.tag.datatype;

/* JADX INFO: loaded from: classes4.dex */
public class Pair {
    private String key;
    private String value;

    public Pair(String r3, String r4) {
        setKey(r3);
        setValue(r4);
    }

    public String getKey() {
        return this.key;
    }

    public String getPairValue() {
        return getKey() + 0 + getValue();
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String r3) {
        this.key = r3;
    }

    public void setValue(String r3) {
        this.value = r3;
    }
}
