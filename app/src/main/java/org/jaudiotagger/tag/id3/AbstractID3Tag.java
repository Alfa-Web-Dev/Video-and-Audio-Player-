package org.jaudiotagger.tag.id3;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractID3Tag extends AbstractTag {
    protected static final String TAG_RELEASE = "ID3v";
    public static Logger logger;
    private String loggingFilename;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.id3");
    }

    public AbstractID3Tag() {
        this.loggingFilename = "";
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return TAG_RELEASE + getRelease() + "." + getMajorVersion() + "." + getRevision();
    }

    protected String getLoggingFilename() {
        return this.loggingFilename;
    }

    public abstract byte getMajorVersion();

    public abstract byte getRelease();

    public abstract byte getRevision();

    protected void setLoggingFilename(String r3) {
        this.loggingFilename = r3;
    }

    public AbstractID3Tag(AbstractID3Tag r3) {
        super(r3);
        this.loggingFilename = "";
    }
}
