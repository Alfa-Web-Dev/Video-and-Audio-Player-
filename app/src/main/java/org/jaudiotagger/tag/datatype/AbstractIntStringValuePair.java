package org.jaudiotagger.tag.datatype;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractIntStringValuePair extends AbstractValuePair<Integer, String> {
    protected Integer key;

    public AbstractIntStringValuePair() {
        this.key = null;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    protected void createMaps() {
        Iterator r3 = this.idToValue.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r3.next();
        Map<V, I> r5 = this.valueToId;
        Object r6 = r4.getValue();
        r5.put((V) r6, (I) r4.getKey());
        goto L4
    L6:
        this.valueList.addAll((Collection<? extends V>) this.idToValue.values());
        Collections.sort(this.valueList);
    }

    public Integer getIdForValue(String r3) {
        return (Integer) this.valueToId.get(r3);
    }

    public String getValueForId(int r3) {
        return (String) this.idToValue.get(Integer.valueOf(r3));
    }
}
