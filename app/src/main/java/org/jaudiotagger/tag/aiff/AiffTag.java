package org.jaudiotagger.tag.aiff;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.iff.ChunkSummary;
import org.jaudiotagger.logging.Hex;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.id3.ID3v22Tag;
import org.jaudiotagger.tag.id3.ID3v23Tag;
import org.jaudiotagger.tag.id3.ID3v24Tag;
import org.jaudiotagger.tag.id3.Id3SupportingTag;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.reference.ID3V2Version;

/* JADX INFO: loaded from: classes3.dex */
public class AiffTag implements Tag, Id3SupportingTag {
    private List<ChunkSummary> chunkSummaryList;
    private AbstractID3v2Tag id3Tag;
    private boolean isExistingId3Tag;
    private boolean isIncorrectlyAlignedTag;

    public AiffTag() {
        this.chunkSummaryList = new ArrayList();
        this.isIncorrectlyAlignedTag = false;
        this.isExistingId3Tag = false;
    }

    public static AbstractID3v2Tag createDefaultID3Tag() {
        if (TagOptionSingleton.getInstance().getID3V2Version() != ID3V2Version.ID3_V24) goto L7;
        return new ID3v24Tag();
    L7:
        if (TagOptionSingleton.getInstance().getID3V2Version() != ID3V2Version.ID3_V23) goto L11;
        return new ID3v23Tag();
    L11:
        if (TagOptionSingleton.getInstance().getID3V2Version() != ID3V2Version.ID3_V22) goto L15;
        return new ID3v22Tag();
    L15:
        return new ID3v23Tag();
    }

    public void addChunkSummary(ChunkSummary r3) {
        this.chunkSummaryList.add(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(TagField r3) throws FieldDataInvalidException {
        this.id3Tag.addField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createCompilationField(boolean r3) throws KeyNotFoundException, FieldDataInvalidException {
        return createField(FieldKey.IS_COMPILATION, new String[]{String.valueOf(r3)});
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        return this.id3Tag.createField(r3, r4);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void deleteArtworkField() throws KeyNotFoundException {
        this.id3Tag.deleteArtworkField();
    }

    @Override // org.jaudiotagger.tag.Tag
    public void deleteField(FieldKey r3) throws KeyNotFoundException {
        this.id3Tag.deleteField(r3);
    }

    public boolean equals(Object r3) {
        return this.id3Tag.equals(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<String> getAll(FieldKey r3) throws KeyNotFoundException {
        return this.id3Tag.getAll(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<Artwork> getArtworkList() {
        return this.id3Tag.getArtworkList();
    }

    public List<ChunkSummary> getChunkSummaryList() {
        return this.chunkSummaryList;
    }

    public long getEndLocationInFileOfId3Chunk() {
        if (isExistingId3Tag() == true) goto L7;
        return 0;
    L7:
        return this.id3Tag.getEndLocationInFile().longValue();
    }

    @Override // org.jaudiotagger.tag.Tag
    public int getFieldCount() {
        return this.id3Tag.getFieldCount();
    }

    @Override // org.jaudiotagger.tag.Tag
    public int getFieldCountIncludingSubValues() {
        return getFieldCount();
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<TagField> getFields(String r3) {
        return this.id3Tag.getFields(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getFirst(String r3) {
        return this.id3Tag.getFirst(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public Artwork getFirstArtwork() {
        return this.id3Tag.getFirstArtwork();
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField getFirstField(String r3) {
        return this.id3Tag.getFirstField(r3);
    }

    @Override // org.jaudiotagger.tag.id3.Id3SupportingTag
    public AbstractID3v2Tag getID3Tag() {
        return this.id3Tag;
    }

    public long getSizeOfID3TagIncludingChunkHeader() {
        if (isExistingId3Tag() == true) goto L7;
        return 0;
    L7:
        return getSizeOfID3TagOnly() + 8;
    }

    public long getSizeOfID3TagOnly() {
        if (isExistingId3Tag() == true) goto L7;
        return 0;
    L7:
        return this.id3Tag.getEndLocationInFile().longValue() - this.id3Tag.getStartLocationInFile().longValue();
    }

    public long getStartLocationInFileOfId3Chunk() {
        if (isExistingId3Tag() == true) goto L7;
        return 0;
    L7:
        return this.id3Tag.getStartLocationInFile().longValue() - 8;
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getValue(FieldKey r3, int r4) throws KeyNotFoundException {
        return this.id3Tag.getValue(r3, r4);
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasCommonFields() {
        return this.id3Tag.hasCommonFields();
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasField(FieldKey r3) {
        return this.id3Tag.hasField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean isEmpty() {
        AbstractID3v2Tag r3 = this.id3Tag;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isEmpty() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean isExistingId3Tag() {
        return this.isExistingId3Tag;
    }

    public boolean isIncorrectlyAlignedTag() {
        return this.isIncorrectlyAlignedTag;
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean setEncoding(Charset r3) throws FieldDataInvalidException {
        return this.id3Tag.setEncoding(r3);
    }

    public void setExistingId3Tag(boolean r3) {
        this.isExistingId3Tag = r3;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        setField(createField(r3, r4));
    }

    @Override // org.jaudiotagger.tag.id3.Id3SupportingTag
    public void setID3Tag(AbstractID3v2Tag r3) {
        this.id3Tag = r3;
    }

    public void setIncorrectlyAlignedTag(boolean r3) {
        this.isIncorrectlyAlignedTag = r3;
    }

    @Override // org.jaudiotagger.tag.Tag
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator<ChunkSummary> r4 = this.chunkSummaryList.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append(r4.next().toString() + "\n");
        goto L4
    L7:
        if (this.id3Tag == null) goto L16;
        r3.append("Aiff ID3 Tag:\n");
        if (isExistingId3Tag() == true) goto L11;
    L14:
        r3.append(this.id3Tag.toString() + "\n");
        return r3.toString();
    L11:
        if (this.isIncorrectlyAlignedTag == false) goto L13;
        r3.append("\tincorrectly starts as odd byte\n");
    L13:
        r3.append("\tstartLocation:" + Hex.asDecAndHex(getStartLocationInFileOfId3Chunk()) + "\n");
        r3.append("\tendLocation:" + Hex.asDecAndHex(getEndLocationInFileOfId3Chunk()) + "\n");
        goto L14
    L16:
        return "tag:empty";
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        addField(createField(r3, r4));
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createField(Artwork r3) throws FieldDataInvalidException {
        return this.id3Tag.createField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void deleteField(String r3) throws KeyNotFoundException {
        this.id3Tag.deleteField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public Iterator<TagField> getFields() {
        return this.id3Tag.getFields();
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getFirst(FieldKey r3) throws KeyNotFoundException {
        return getValue(r3, 0);
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField getFirstField(FieldKey r3) throws KeyNotFoundException {
        if (r3 == null) goto L6;
        return this.id3Tag.getFirstField(r3);
    L6:
        throw new KeyNotFoundException();
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasField(String r3) {
        return this.id3Tag.hasField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<TagField> getFields(FieldKey r3) throws KeyNotFoundException {
        return this.id3Tag.getFields(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(TagField r3) throws FieldDataInvalidException {
        this.id3Tag.setField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(Artwork r3) throws FieldDataInvalidException {
        this.id3Tag.addField(r3);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(Artwork r3) throws FieldDataInvalidException {
        this.id3Tag.setField(r3);
    }

    public AiffTag(AbstractID3v2Tag r3) {
        this.chunkSummaryList = new ArrayList();
        this.isIncorrectlyAlignedTag = false;
        this.isExistingId3Tag = false;
        this.id3Tag = r3;
    }
}
