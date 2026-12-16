package org.jaudiotagger.tag.id3;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.logging.Level;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.PaddingException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyEncrypted;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.utils.EqualsUtil;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractID3v2Frame extends AbstractTagFrame implements TagTextField {
    protected static final String TYPE_FRAME = "frame";
    protected static final String TYPE_FRAME_SIZE = "frameSize";
    protected static final String UNSUPPORTED_ID = "Unsupported";
    EncodingFlags encodingFlags;
    protected int frameSize;
    protected String identifier;
    private String loggingFilename;
    StatusFlags statusFlags;

    class EncodingFlags {
        protected static final String TYPE_FLAGS = "encodingFlags";
        protected byte flags;
        final /* synthetic */ AbstractID3v2Frame this$0;

        protected EncodingFlags(AbstractID3v2Frame r3) {
            this.this$0 = r3;
            resetFlags();
        }

        public void createStructure() {
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof EncodingFlags) == true) goto L10;
            return false;
        L10:
            return EqualsUtil.areEqual(getFlags(), ((EncodingFlags) r5).getFlags());
        }

        public byte getFlags() {
            return this.flags;
        }

        public void resetFlags() {
            setFlags((byte) 0);
        }

        public void setFlags(byte r3) {
            this.flags = r3;
        }

        protected EncodingFlags(AbstractID3v2Frame r3, byte r4) {
            this.this$0 = r3;
            setFlags(r4);
        }
    }

    public class StatusFlags {
        protected static final String TYPE_FLAGS = "statusFlags";
        protected byte originalFlags;
        final /* synthetic */ AbstractID3v2Frame this$0;
        protected byte writeFlags;

        protected StatusFlags(AbstractID3v2Frame r3) {
            this.this$0 = r3;
        }

        public void createStructure() {
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof StatusFlags) == true) goto L8;
            return false;
        L8:
            StatusFlags r9 = (StatusFlags) r8;
            if (EqualsUtil.areEqual(getOriginalFlags(), r9.getOriginalFlags()) == true) goto L11;
        L13:
            return false;
        L11:
            if (EqualsUtil.areEqual(getWriteFlags(), r9.getWriteFlags()) == false) goto L13;
            return true;
        }

        public byte getOriginalFlags() {
            return this.originalFlags;
        }

        public byte getWriteFlags() {
            return this.writeFlags;
        }
    }

    protected AbstractID3v2Frame() {
        this.identifier = "";
        this.loggingFilename = "";
        this.statusFlags = null;
        this.encodingFlags = null;
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
    }

    public void createStructure() {
        MP3File.getStructureFormatter().openHeadingElement("frame", getIdentifier());
        MP3File.getStructureFormatter().closeHeadingElement("frame");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrame, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof AbstractID3v2Frame) == true) goto L10;
        return false;
    L10:
        return super.equals((AbstractID3v2Frame) r3);
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public String getContent() {
        return getBody().getUserFriendlyValue();
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public Charset getEncoding() {
        byte r3 = getBody().getTextEncoding();
        return TextEncoding.getInstanceOf().getCharsetForId(r3);
    }

    public EncodingFlags getEncodingFlags() {
        return this.encodingFlags;
    }

    protected abstract int getFrameHeaderSize();

    protected abstract int getFrameIdSize();

    protected abstract int getFrameSizeSize();

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        return getIdentifier();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return this.identifier;
    }

    protected String getLoggingFilename() {
        return this.loggingFilename;
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        write(r3);
        return r3.toByteArray();
    }

    public StatusFlags getStatusFlags() {
        return this.statusFlags;
    }

    @Override // org.jaudiotagger.tag.TagField
    public void isBinary(boolean r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        if (getBody() != null) goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean isPadding(byte[] r4) {
        if (r4[0] == 0) goto L5;
    L11:
        return false;
    L5:
        if (r4[1] != 0) goto L11;
        if (r4[2] != 0) goto L11;
        if (r4[3] != 0) goto L11;
        return true;
    }

    protected AbstractID3v2FrameBody readBody(String r5, ByteBuffer r6, int r7) throws InvalidFrameException, InvalidDataTypeException {
        AbstractTagItem.logger.finest("Creating framebody:start");
        Class<?> r3 = Class.forName("org.jaudiotagger.tag.id3.framebody.FrameBody" + r5);     // Catch: IllegalAccessException -> L5 InstantiationException -> L7 NoSuchMethodException -> L9 InvocationTargetException -> L11 ClassNotFoundException -> L37
        Class<?>[] r4 = {Class.forName("java.nio.ByteBuffer"), Integer.TYPE};     // Catch: IllegalAccessException -> L5 InstantiationException -> L7 NoSuchMethodException -> L9 InvocationTargetException -> L11 ClassNotFoundException -> L37
        AbstractID3v2FrameBody r8 = (AbstractID3v2FrameBody) r3.getConstructor(r4).newInstance(new Object[]{r6, Integer.valueOf(r7)});     // Catch: IllegalAccessException -> L5 InstantiationException -> L7 NoSuchMethodException -> L9 InvocationTargetException -> L11 ClassNotFoundException -> L37
    L39:
        AbstractTagItem.logger.finest(getLoggingFilename() + ":Created framebody:end" + r8.getIdentifier());
        r8.setHeader(this);
        return r8;
    L37:
        AbstractTagItem.logger.config(getLoggingFilename() + ":Identifier not recognised:" + r5 + " using FrameBodyUnsupported");
        r8 = new FrameBodyUnsupported(r6, r7);     // Catch: InvalidTagException -> L41 InvalidFrameException -> L43
    L43:
        e = move-exception;
        throw e;
    L41:
        e = move-exception;
        throw new InvalidFrameException(e.getMessage());
    L5:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, getLoggingFilename() + ":Illegal access exception :" + e.getMessage(), e);
        throw new RuntimeException(e.getMessage());
    L7:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, getLoggingFilename() + ":Instantiation exception:" + e.getMessage(), e);
        throw new RuntimeException(e.getMessage());
    L9:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, getLoggingFilename() + ":No such method:" + e.getMessage(), e);
        throw new RuntimeException(e.getMessage());
    L11:
        e = move-exception;
        AbstractTagItem.logger.severe(getLoggingFilename() + ":An error occurred within abstractID3v2FrameBody for identifier:" + r5 + ":" + e.getCause().getMessage());
        if ((e.getCause() instanceof Error) == true) goto L36;
        if ((e.getCause() instanceof RuntimeException) == true) goto L34;
        if ((e.getCause() instanceof InvalidFrameException) == true) goto L32;
        if ((e.getCause() instanceof InvalidDataTypeException) == false) goto L30;
        throw ((InvalidDataTypeException) e.getCause());
    L30:
        throw new InvalidFrameException(e.getCause().getMessage());
    L32:
        throw ((InvalidFrameException) e.getCause());
    L34:
        throw ((RuntimeException) e.getCause());
    L36:
        throw ((Error) e.getCause());
    }

    protected AbstractID3v2FrameBody readEncryptedBody(String r3, ByteBuffer r4, int r5) throws InvalidFrameException, InvalidDataTypeException {
        FrameBodyEncrypted r6 = new FrameBodyEncrypted(r3, r4, r5);     // Catch: InvalidTagException -> L4
        r6.setHeader(this);     // Catch: InvalidTagException -> L4
        return r6;
    L4:
        e = move-exception;
        throw new InvalidDataTypeException(e);
    }

    protected String readIdentifier(ByteBuffer r4) throws PaddingException, InvalidFrameException {
        byte[] r3 = new byte[getFrameIdSize()];
        if (getFrameIdSize() > r4.remaining()) goto L6;
        r4.get(r3, 0, getFrameIdSize());
    L6:
        if (isPadding(r3) == true) goto L14;
        if ((getFrameHeaderSize() - getFrameIdSize()) > r4.remaining()) goto L11;
        this.identifier = new String(r3);
        AbstractTagItem.logger.fine(getLoggingFilename() + ":Identifier is" + this.identifier);
        return this.identifier;
    L11:
        AbstractTagItem.logger.warning(getLoggingFilename() + ":No space to find another frame:");
        throw new InvalidFrameException(getLoggingFilename() + ":No space to find another frame");
    L14:
        throw new PaddingException(getLoggingFilename() + ":only padding found");
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setContent(String r3) {
        throw new UnsupportedOperationException("Not implemented please use the generic tag methods for setting content");
    }

    protected void setLoggingFilename(String r3) {
        this.loggingFilename = r3;
    }

    public abstract void write(ByteArrayOutputStream r3);

    public AbstractID3v2Frame(AbstractID3v2Frame r3) {
        super(r3);
        this.identifier = "";
        this.loggingFilename = "";
        this.statusFlags = null;
        this.encodingFlags = null;
    }

    public AbstractID3v2Frame(AbstractID3v2FrameBody r3) {
        this.identifier = "";
        this.loggingFilename = "";
        this.statusFlags = null;
        this.encodingFlags = null;
        this.frameBody = r3;
        r3.setHeader(this);
    }

    public AbstractID3v2Frame(String r6) {
        this.identifier = "";
        this.loggingFilename = "";
        this.statusFlags = null;
        this.encodingFlags = null;
        AbstractTagItem.logger.config("Creating empty frame of type" + r6);
        this.identifier = r6;
        this.frameBody = (AbstractTagFrameBody) Class.forName("org.jaudiotagger.tag.id3.framebody.FrameBody" + r6).newInstance();     // Catch: IllegalAccessException -> L5 InstantiationException -> L7 ClassNotFoundException -> L9
    L16:
        this.frameBody.setHeader(this);
        if ((this instanceof ID3v24Frame) == false) goto L20;
        this.frameBody.setTextEncoding(TagOptionSingleton.getInstance().getId3v24DefaultTextEncoding());
    L22:
        AbstractTagItem.logger.config("Created empty frame of type" + r6);
        return;
    L20:
        if ((this instanceof ID3v23Frame) == false) goto L22;
        this.frameBody.setTextEncoding(TagOptionSingleton.getInstance().getId3v23DefaultTextEncoding());
        goto L22
    L9:
        e = move-exception;
        AbstractTagItem.logger.severe(e.getMessage());
        this.frameBody = new FrameBodyUnsupported(r6);
    L5:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, "IllegalAccessException:" + r6, e);
        throw new RuntimeException(e);
    L7:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, "InstantiationException:" + r6, e);
        throw new RuntimeException(e);
    }

    protected AbstractID3v2FrameBody readBody(String r7, AbstractID3v2FrameBody r8) throws InvalidFrameException {
        AbstractID3v2FrameBody r3 = (AbstractID3v2FrameBody) Class.forName("org.jaudiotagger.tag.id3.framebody.FrameBody" + r7).getConstructor(new Class[]{r8.getClass()}).newInstance(new Object[]{r8});     // Catch: IllegalAccessException -> L6 InstantiationException -> L8 InvocationTargetException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L30
        AbstractTagItem.logger.finer("frame Body created" + r3.getIdentifier());
        r3.setHeader(this);
        return r3;
    L30:
        AbstractTagItem.logger.config("Identifier not recognised:" + r7 + " unable to create framebody");
        throw new InvalidFrameException("FrameBody" + r7 + " does not exist");
    L6:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, "Illegal access exception :" + e.getMessage(), e);
        throw new RuntimeException(e.getMessage());
    L8:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, "Instantiation exception:" + e.getMessage(), e);
        throw new RuntimeException(e.getMessage());
    L12:
        e = move-exception;
        AbstractTagItem.logger.log(Level.SEVERE, "No such method:" + e.getMessage(), e);
        throw new InvalidFrameException("FrameBody" + r7 + " does not have a constructor that takes:" + r8.getClass().getName());
    L10:
        e = move-exception;
        AbstractTagItem.logger.severe("An error occurred within abstractID3v2FrameBody");
        AbstractTagItem.logger.log(Level.SEVERE, "Invocation target exception:" + e.getCause().getMessage(), e.getCause());
        if ((e.getCause() instanceof Error) == true) goto L27;
        if ((e.getCause() instanceof RuntimeException) == false) goto L25;
        throw ((RuntimeException) e.getCause());
    L25:
        throw new InvalidFrameException(e.getCause().getMessage());
    L27:
        throw ((Error) e.getCause());
    }
}
