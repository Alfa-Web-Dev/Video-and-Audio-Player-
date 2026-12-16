package org.jaudiotagger.tag.datatype;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractValuePair<I, V> {
    protected final Map<I, V> idToValue;
    protected Iterator<I> iterator;
    protected String value;
    protected final List<V> valueList;
    protected final Map<V, I> valueToId;

    public AbstractValuePair() {
        LinkedHashMap r3 = new LinkedHashMap();
        this.idToValue = r3;
        this.valueToId = new LinkedHashMap();
        this.valueList = new ArrayList();
        this.iterator = r3.keySet().iterator();
    }

    public List<V> getAlphabeticalValueList() {
        return this.valueList;
    }

    public Map<I, V> getIdToValueMap() {
        return this.idToValue;
    }

    public int getSize() {
        return this.valueList.size();
    }

    public Map<V, I> getValueToIdMap() {
        return this.valueToId;
    }
}
