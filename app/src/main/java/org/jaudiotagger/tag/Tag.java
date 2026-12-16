package org.jaudiotagger.tag;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.tag.images.Artwork;

/* JADX INFO: loaded from: classes2.dex */
public interface Tag {
    void addField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException;

    void addField(TagField r3) throws FieldDataInvalidException;

    void addField(Artwork r3) throws FieldDataInvalidException;

    TagField createCompilationField(boolean r3) throws KeyNotFoundException, FieldDataInvalidException;

    TagField createField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException;

    TagField createField(Artwork r3) throws FieldDataInvalidException;

    void deleteArtworkField() throws KeyNotFoundException;

    void deleteField(String r3) throws KeyNotFoundException;

    void deleteField(FieldKey r3) throws KeyNotFoundException;

    List<String> getAll(FieldKey r3) throws KeyNotFoundException;

    List<Artwork> getArtworkList();

    int getFieldCount();

    int getFieldCountIncludingSubValues();

    Iterator<TagField> getFields();

    List<TagField> getFields(String r3);

    List<TagField> getFields(FieldKey r3) throws KeyNotFoundException;

    String getFirst(String r3);

    String getFirst(FieldKey r3) throws KeyNotFoundException;

    Artwork getFirstArtwork();

    TagField getFirstField(String r3);

    TagField getFirstField(FieldKey r3);

    String getValue(FieldKey r3, int r4);

    boolean hasCommonFields();

    boolean hasField(String r3);

    boolean hasField(FieldKey r3);

    boolean isEmpty();

    boolean setEncoding(Charset r3) throws FieldDataInvalidException;

    void setField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException;

    void setField(TagField r3) throws FieldDataInvalidException;

    void setField(Artwork r3) throws FieldDataInvalidException;

    String toString();
}
