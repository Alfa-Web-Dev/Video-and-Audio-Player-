package org.jaudiotagger.tag.datatype;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.reference.Languages;

/* JADX INFO: loaded from: classes4.dex */
public class StringHashMap extends StringFixedLength implements HashMapInterface<String, String> {
    boolean hasEmptyValue;
    Map<String, String> keyToValue;
    Map<String, String> valueToKey;

    public StringHashMap(String r3, AbstractTagFrameBody r4, int r5) {
        super(r3, r4, r5);
        this.keyToValue = null;
        this.valueToKey = null;
        this.hasEmptyValue = false;
        if (r3.equals(DataTypes.OBJ_LANGUAGE) == false) goto L7;
        this.valueToKey = Languages.getInstanceOf().getValueToIdMap();
        this.keyToValue = Languages.getInstanceOf().getIdToValueMap();
        return;
    L7:
        throw new IllegalArgumentException("Hashmap identifier not defined in this class: " + r3);
    }

    @Override // org.jaudiotagger.tag.datatype.StringFixedLength, org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r5) {
        if ((r5 instanceof StringHashMap) == true) goto L5;
        return false;
    L5:
        StringHashMap r3 = (StringHashMap) r5;
        if (this.hasEmptyValue == r3.hasEmptyValue) goto L8;
        return false;
    L8:
        Map<String, String> r4 = this.keyToValue;
        if (r4 != null) goto L14;
        if (r3.keyToValue == null) goto L17;
        return false;
    L17:
        if (this.keyToValue != null) goto L22;
        if (r3.keyToValue == null) goto L25;
        return false;
    L25:
        return super.equals(r5);
    L22:
        if (this.valueToKey.equals(r3.valueToKey) == true) goto L25;
        return false;
    L14:
        if (r4.equals(r3.keyToValue) == true) goto L17;
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.HashMapInterface
    public Map<String, String> getKeyToValue() {
        return this.keyToValue;
    }

    @Override // org.jaudiotagger.tag.datatype.StringFixedLength, org.jaudiotagger.tag.datatype.AbstractString
    protected Charset getTextEncodingCharSet() {
        return StandardCharsets.ISO_8859_1;
    }

    @Override // org.jaudiotagger.tag.datatype.HashMapInterface
    public Map<String, String> getValueToKey() {
        return this.valueToKey;
    }

    @Override // org.jaudiotagger.tag.datatype.HashMapInterface
    public Iterator<String> iterator() {
        if (this.keyToValue != null) goto L6;
        return null;
    L6:
        TreeSet r3 = new TreeSet(this.keyToValue.values());
        if (this.hasEmptyValue == false) goto L10;
        r3.add("");
    L10:
        return r3.iterator();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void setValue(Object r3) {
        if ((r3 instanceof String) == true) goto L5;
        this.value = r3;
        return;
    L5:
        if (r3.equals(Languages.MEDIA_MONKEY_ID) == false) goto L8;
        this.value = r3.toString();
        return;
    L8:
        this.value = ((String) r3).toLowerCase();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractString
    public String toString() {
        Object r3 = this.value;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (this.keyToValue.get(r3) != null) goto L8;
        return "";
    L8:
        return this.keyToValue.get(this.value);
    }

    public StringHashMap(StringHashMap r3) {
        super(r3);
        this.keyToValue = null;
        this.valueToKey = null;
        this.hasEmptyValue = false;
        this.hasEmptyValue = r3.hasEmptyValue;
        this.keyToValue = r3.keyToValue;
        this.valueToKey = r3.valueToKey;
    }
}
