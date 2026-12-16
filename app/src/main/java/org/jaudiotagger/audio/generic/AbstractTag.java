package org.jaudiotagger.audio.generic;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.images.Artwork;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractTag implements Tag {
    protected int commonNumber;
    protected Map<String, List<TagField>> fields;

    public AbstractTag() {
        this.commonNumber = 0;
        this.fields = new LinkedHashMap();
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(TagField r4) {
        if (r4 == null) goto L13;
        List<TagField> r3 = this.fields.get(r4.getId());
        if (r3 != null) goto L10;
        ArrayList r5 = new ArrayList();
        r5.add(r4);
        this.fields.put(r4.getId(), r5);
        if (r4.isCommon() == false) goto L12;
        this.commonNumber++;
        return;
    L12:
        return;
    L10:
        r3.add(r4);
        return;
    }

    @Override // org.jaudiotagger.tag.Tag
    public abstract TagField createField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException;

    @Override // org.jaudiotagger.tag.Tag
    public void deleteArtworkField() throws KeyNotFoundException {
        deleteField(FieldKey.COVER_ART);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void deleteField(String r3) {
        this.fields.remove(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public abstract void deleteField(FieldKey r3) throws KeyNotFoundException;

    public List<String> getAll(String r3) throws KeyNotFoundException {
        ArrayList r4 = new ArrayList();
        Iterator<TagField> r5 = getFields(r3).iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(r5.next().toString());
        goto L4
    L6:
        return r4;
    }

    @Override // org.jaudiotagger.tag.Tag
    public int getFieldCount() {
        Iterator<TagField> r3 = getFields();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + 1;
        r3.next();
        goto L4
    L6:
        return r4;
    }

    @Override // org.jaudiotagger.tag.Tag
    public int getFieldCountIncludingSubValues() {
        return getFieldCount();
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<TagField> getFields(String r3) {
        List<TagField> r4 = this.fields.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getFirst(FieldKey r3) throws KeyNotFoundException {
        return getValue(r3, 0);
    }

    @Override // org.jaudiotagger.tag.Tag
    public Artwork getFirstArtwork() {
        List<Artwork> r3 = getArtworkList();
        if (r3.size() > 0) goto L5;
        return null;
    L5:
        return r3.get(0);
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField getFirstField(String r3) {
        List<TagField> r4 = getFields(r3);
        if (r4.size() != 0) goto L5;
        return null;
    L5:
        return r4.get(0);
    }

    @Override // org.jaudiotagger.tag.Tag
    public abstract TagField getFirstField(FieldKey r3) throws KeyNotFoundException;

    public String getItem(String r3, int r4) {
        List<TagField> r5 = getFields(r3);
        if (r5.size() > r4) goto L5;
        return "";
    L5:
        return r5.get(r4).toString();
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasCommonFields() {
        if (this.commonNumber == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasField(String r3) {
        if (getFields(r3).size() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract boolean isAllowedEncoding(Charset r3);

    @Override // org.jaudiotagger.tag.Tag
    public boolean isEmpty() {
        if (this.fields.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean setEncoding(Charset r4) {
        if (isAllowedEncoding(r4) == true) goto L6;
        return false;
    L6:
        Iterator<TagField> r3 = getFields();
    L8:
        if (r3.hasNext() == false) goto L12;
        TagField r5 = r3.next();
        if ((r5 instanceof TagTextField) == false) goto L8;
        ((TagTextField) r5).setEncoding(r4);
        goto L8
    L12:
        return true;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        setField(createField(r3, r4));
    }

    @Override // org.jaudiotagger.tag.Tag
    public String toString() {
        StringBuffer r3 = new StringBuffer();
        r3.append("Tag content:\n");
        Iterator<TagField> r4 = getFields();
    L4:
        if (r4.hasNext() == false) goto L7;
        TagField r5 = r4.next();
        r3.append("\t");
        r3.append(r5.getId());
        r3.append(":");
        r3.append(r5.toString());
        r3.append("\n");
        goto L4
    L7:
        return r3.toString().substring(0, r3.length() - 1);
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getFirst(String r3) {
        List<TagField> r4 = getFields(r3);
        if (r4.size() != 0) goto L5;
        return "";
    L5:
        return r4.get(0).toString();
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasField(FieldKey r3) {
        return hasField(r3.name());
    }

    @Override // org.jaudiotagger.tag.Tag
    public Iterator<TagField> getFields() {
        final Iterator<Map.Entry<String, List<TagField>>> r3 = this.fields.entrySet().iterator();
        return new AnonymousClass1(this, r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(TagField r4) {
        if (r4 == null) goto L13;
        List<TagField> r3 = this.fields.get(r4.getId());
        if (r3 == null) goto L8;
        r3.set(0, r4);
        return;
    L8:
        ArrayList r5 = new ArrayList();
        r5.add(r4);
        this.fields.put(r4.getId(), r5);
        if (r4.isCommon() == false) goto L12;
        this.commonNumber++;
        return;
    L12:
        return;
    }

    public List<TagField> getAll() {
        ArrayList r3 = new ArrayList();
        Iterator<List<TagField>> r4 = this.fields.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Iterator<TagField> r5 = r4.next().iterator();
    L7:
        if (r5.hasNext() == false) goto L4;
        r3.add(r5.next());
        goto L7
    L9:
        return r3;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        addField(createField(r3, r4));
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(Artwork r3) throws FieldDataInvalidException {
        addField(createField(r3));
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(Artwork r3) throws FieldDataInvalidException {
        setField(createField(r3));
    }
}
