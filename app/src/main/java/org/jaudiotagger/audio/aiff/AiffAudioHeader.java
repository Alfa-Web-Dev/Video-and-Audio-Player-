package org.jaudiotagger.audio.aiff;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.generic.GenericAudioHeader;

/* JADX INFO: loaded from: classes7.dex */
public class AiffAudioHeader extends GenericAudioHeader {
    private List<String> annotations;
    private List<String> applicationIdentifiers;
    private String audioEncoding;
    private String author;
    private List<String> comments;
    private String copyright;
    private Endian endian;
    private AiffType fileType;
    private String name;
    private Date timestamp;

    public static final enum Endian extends Enum<Endian> {
        private static final /* synthetic */ Endian[] $VALUES = null;
        public static final Endian BIG_ENDIAN = null;
        public static final Endian LITTLE_ENDIAN = null;

        static {
            Endian r3 = new Endian("BIG_ENDIAN", 0);
            BIG_ENDIAN = r3;
            Endian r4 = new Endian("LITTLE_ENDIAN", 1);
            LITTLE_ENDIAN = r4;
            $VALUES = new Endian[]{r3, r4};
        }

        private Endian(String r3, int r4) {
            super(r3, r4);
        }

        public static Endian valueOf(String r3) {
            return (Endian) Enum.valueOf(Endian.class, r3);
        }

        public static Endian[] values() {
            return (Endian[]) $VALUES.clone();
        }
    }

    public AiffAudioHeader() {
        this.applicationIdentifiers = new ArrayList();
        this.comments = new ArrayList();
        this.annotations = new ArrayList();
        this.endian = Endian.BIG_ENDIAN;
    }

    public void addAnnotation(String r3) {
        this.annotations.add(r3);
    }

    public void addApplicationIdentifier(String r3) {
        this.applicationIdentifiers.add(r3);
    }

    public void addComment(String r3) {
        this.comments.add(r3);
    }

    public List<String> getAnnotations() {
        return this.annotations;
    }

    public List<String> getApplicationIdentifiers() {
        return this.applicationIdentifiers;
    }

    public String getAuthor() {
        return this.author;
    }

    public List<String> getComments() {
        return this.comments;
    }

    public String getCopyright() {
        return this.copyright;
    }

    public Endian getEndian() {
        return this.endian;
    }

    public AiffType getFileType() {
        return this.fileType;
    }

    public String getName() {
        return this.name;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public void setAuthor(String r3) {
        this.author = r3;
    }

    public void setCopyright(String r3) {
        this.copyright = r3;
    }

    public void setEndian(Endian r3) {
        this.endian = r3;
    }

    public void setFileType(AiffType r3) {
        this.fileType = r3;
    }

    public void setName(String r3) {
        this.name = r3;
    }

    public void setTimestamp(Date r3) {
        this.timestamp = r3;
    }

    @Override // org.jaudiotagger.audio.generic.GenericAudioHeader
    public String toString() {
        StringBuilder r3 = new StringBuilder("\n");
        String r4 = this.name;
        if (r4 != null) goto L5;
    L7:
        String r5 = this.author;
        if (r5 != null) goto L10;
    L12:
        String r6 = this.copyright;
        if (r6 == null) goto L18;
        if (r6.isEmpty() == true) goto L18;
        r3.append("\tCopyright:" + this.copyright + "\n");
    L18:
        if (this.comments.size() <= 0) goto L24;
        r3.append("Comments:\n");
        Iterator<String> r7 = this.comments.iterator();
    L21:
        if (r7.hasNext() == false) goto L24;
        r3.append("\t" + r7.next() + "\n");
    L24:
        if (this.applicationIdentifiers.size() <= 0) goto L30;
        r3.append("ApplicationIds:\n");
        Iterator<String> r8 = this.applicationIdentifiers.iterator();
    L27:
        if (r8.hasNext() == false) goto L30;
        r3.append("\t" + r8.next() + "\n");
    L30:
        if (this.annotations.size() <= 0) goto L36;
        r3.append("Annotations:\n");
        Iterator<String> r9 = this.annotations.iterator();
    L33:
        if (r9.hasNext() == false) goto L36;
        r3.append("\t" + r9.next() + "\n");
    L36:
        return super.toString() + r3.toString();
    L10:
        if (r5.isEmpty() == true) goto L12;
        r3.append("\tAuthor:" + this.author + "\n");
        goto L12
    L5:
        if (r4.isEmpty() == true) goto L7;
        r3.append("\tName:" + this.name + "\n");
        goto L7
    }
}
