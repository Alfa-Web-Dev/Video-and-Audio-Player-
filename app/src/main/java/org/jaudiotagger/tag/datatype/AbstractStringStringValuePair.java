package org.jaudiotagger.tag.datatype;

import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractStringStringValuePair extends AbstractValuePair<String, String> {
    protected String lkey;

    public AbstractStringStringValuePair() {
        this.lkey = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    protected void createMaps() {
        this.iterator = this.idToValue.keySet().iterator();
    L4:
        if (this.iterator.hasNext() == false) goto L6;
        String r3 = (String) this.iterator.next();
        this.lkey = r3;
        String r4 = (String) this.idToValue.get(r3);
        this.value = r4;
        this.valueToId.put((V) r4, (I) this.lkey);
        goto L4
    L6:
        this.iterator = this.idToValue.keySet().iterator();
    L8:
        if (this.iterator.hasNext() == false) goto L10;
        this.valueList.add((V) this.idToValue.get(this.iterator.next()));
        goto L8
    L10:
        Collections.sort(this.valueList);
    }

    public String getIdForValue(String r3) {
        return (String) this.valueToId.get(r3);
    }

    public String getValueForId(String r3) {
        return (String) this.idToValue.get(r3);
    }
}
