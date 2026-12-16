package org.jaudiotagger.tag.datatype;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Logger;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDataType {
    protected static final String TYPE_ELEMENT = "element";
    public static Logger logger;
    protected AbstractTagFrameBody frameBody;
    protected String identifier;
    protected int size;
    protected Object value;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.datatype");
    }

    protected AbstractDataType(String r3, AbstractTagFrameBody r4) {
        this.value = null;
        this.identifier = r3;
        this.frameBody = r4;
    }

    public void createStructure() {
        MP3File.getStructureFormatter().addElement(this.identifier, getValue().toString());
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AbstractDataType) == true) goto L8;
        return false;
    L8:
        AbstractDataType r6 = (AbstractDataType) r5;
        if (this.identifier.equals(r6.identifier) == true) goto L11;
        return false;
    L11:
        Object r3 = this.value;
        if (r3 == null) goto L14;
    L16:
        if (r3 == null) goto L87;
        Object r7 = r6.value;
        if (r7 == null) goto L87;
        if ((r3 instanceof boolean[]) == false) goto L28;
        if ((r7 instanceof boolean[]) == false) goto L28;
        if (Arrays.equals((boolean[]) r3, (boolean[]) r7) == true) goto L86;
        return false;
    L86:
        return true;
    L28:
        if ((r3 instanceof byte[]) == false) goto L35;
        if ((r7 instanceof byte[]) == false) goto L35;
        if (Arrays.equals((byte[]) r3, (byte[]) r7) == true) goto L86;
        return false;
    L35:
        if ((r3 instanceof char[]) == false) goto L42;
        if ((r7 instanceof char[]) == false) goto L42;
        if (Arrays.equals((char[]) r3, (char[]) r7) == true) goto L86;
        return false;
    L42:
        if ((r3 instanceof double[]) == false) goto L49;
        if ((r7 instanceof double[]) == false) goto L49;
        if (Arrays.equals((double[]) r3, (double[]) r7) == true) goto L86;
        return false;
    L49:
        if ((r3 instanceof float[]) == false) goto L56;
        if ((r7 instanceof float[]) == false) goto L56;
        if (Arrays.equals((float[]) r3, (float[]) r7) == true) goto L86;
        return false;
    L56:
        if ((r3 instanceof int[]) == false) goto L63;
        if ((r7 instanceof int[]) == false) goto L63;
        if (Arrays.equals((int[]) r3, (int[]) r7) == true) goto L86;
        return false;
    L63:
        if ((r3 instanceof long[]) == false) goto L70;
        if ((r7 instanceof long[]) == false) goto L70;
        if (Arrays.equals((long[]) r3, (long[]) r7) == true) goto L86;
        return false;
    L70:
        if ((r3 instanceof Object[]) == false) goto L77;
        if ((r7 instanceof Object[]) == false) goto L77;
        if (Arrays.equals((Object[]) r3, (Object[]) r7) == true) goto L86;
        return false;
    L77:
        if ((r3 instanceof short[]) == false) goto L84;
        if ((r7 instanceof short[]) == false) goto L84;
        if (Arrays.equals((short[]) r3, (short[]) r7) == true) goto L86;
        return false;
    L84:
        if (r3.equals(r7) == true) goto L86;
        return false;
    L87:
        return false;
    L14:
        if (r6.value != null) goto L16;
        return true;
    }

    public AbstractTagFrameBody getBody() {
        return this.frameBody;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public abstract int getSize();

    public Object getValue() {
        return this.value;
    }

    public final void readByteArray(byte[] r3) throws InvalidDataTypeException {
        readByteArray(r3, 0);
    }

    public abstract void readByteArray(byte[] r3, int r4) throws InvalidDataTypeException;

    public void setBody(AbstractTagFrameBody r3) {
        this.frameBody = r3;
    }

    public void setValue(Object r3) {
        this.value = r3;
    }

    public abstract byte[] writeByteArray();

    protected AbstractDataType(String r3, AbstractTagFrameBody r4, Object r5) {
        this.value = null;
        this.identifier = r3;
        this.frameBody = r4;
        setValue(r5);
    }

    public AbstractDataType(AbstractDataType r4) {
        this.value = null;
        this.identifier = "";
        this.frameBody = null;
        this.identifier = r4.identifier;
        Object r3 = r4.value;
        if (r3 != null) goto L7;
        this.value = null;
        return;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        this.value = r3;
        return;
    L11:
        if ((r3 instanceof Boolean) == false) goto L15;
        this.value = r3;
        return;
    L15:
        if ((r3 instanceof Byte) == false) goto L19;
        this.value = r3;
        return;
    L19:
        if ((r3 instanceof Character) == false) goto L23;
        this.value = r3;
        return;
    L23:
        if ((r3 instanceof Double) == false) goto L27;
        this.value = r3;
        return;
    L27:
        if ((r3 instanceof Float) == false) goto L31;
        this.value = r3;
        return;
    L31:
        if ((r3 instanceof Integer) == false) goto L35;
        this.value = r3;
        return;
    L35:
        if ((r3 instanceof Long) == false) goto L39;
        this.value = r3;
        return;
    L39:
        if ((r3 instanceof Short) == false) goto L43;
        this.value = r3;
        return;
    L43:
        if ((r3 instanceof MultipleTextEncodedStringNullTerminated.Values) == false) goto L47;
        this.value = r3;
        return;
    L47:
        if ((r3 instanceof PairedTextEncodedStringNullTerminated.ValuePairs) == false) goto L51;
        this.value = r3;
        return;
    L51:
        if ((r3 instanceof PartOfSet.PartOfSetValue) == false) goto L55;
        this.value = r3;
        return;
    L55:
        if ((r3 instanceof boolean[]) == false) goto L59;
        this.value = ((boolean[]) r3).clone();
        return;
    L59:
        if ((r3 instanceof byte[]) == false) goto L63;
        this.value = ((byte[]) r3).clone();
        return;
    L63:
        if ((r3 instanceof char[]) == false) goto L67;
        this.value = ((char[]) r3).clone();
        return;
    L67:
        if ((r3 instanceof double[]) == false) goto L71;
        this.value = ((double[]) r3).clone();
        return;
    L71:
        if ((r3 instanceof float[]) == false) goto L75;
        this.value = ((float[]) r3).clone();
        return;
    L75:
        if ((r3 instanceof int[]) == false) goto L79;
        this.value = ((int[]) r3).clone();
        return;
    L79:
        if ((r3 instanceof long[]) == false) goto L83;
        this.value = ((long[]) r3).clone();
        return;
    L83:
        if ((r3 instanceof short[]) == false) goto L87;
        this.value = ((short[]) r3).clone();
        return;
    L87:
        if ((r3 instanceof Object[]) == false) goto L91;
        this.value = ((Object[]) r3).clone();
        return;
    L91:
        if ((r3 instanceof ArrayList) == false) goto L95;
        this.value = ((ArrayList) r3).clone();
        return;
    L95:
        if ((r3 instanceof LinkedList) == false) goto L99;
        this.value = ((LinkedList) r3).clone();
        return;
    L99:
        throw new UnsupportedOperationException("Unable to create copy of class " + r4.getClass());
    }
}
