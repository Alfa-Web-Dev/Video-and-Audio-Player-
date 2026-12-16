package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CLContainer extends CLElement {
    ArrayList<CLElement> mElements;

    public CLContainer(char[] r3) {
        super(r3);
        this.mElements = new ArrayList();
    }

    public static CLElement allocate(char[] r3) {
        return new CLContainer(r3);
    }

    public void add(CLElement r4) {
        this.mElements.add(r4);
        if (CLParser.sDebug == false) goto L6;
        System.out.println("added element " + r4 + " to " + this);
        return;
    }

    public void clear() {
        this.mElements.clear();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    @NonNull
    public /* bridge */ /* synthetic */ CLElement clone() {
        return clone();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof CLContainer) == true) goto L10;
        return false;
    L10:
        return this.mElements.equals(((CLContainer) r3).mElements);
    }

    public CLElement get(String r4) throws CLParsingException {
        Iterator<CLElement> r3 = this.mElements.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        CLKey r5 = (CLKey) r3.next();
        if (r5.content().equals(r4) == false) goto L4;
        return r5.getValue();
    L10:
        throw new CLParsingException("no element for key <" + r4 + ">", this);
    }

    public CLArray getArray(String r5) throws CLParsingException {
        CLElement r3 = get(r5);
        if ((r3 instanceof CLArray) == false) goto L7;
        return (CLArray) r3;
    L7:
        throw new CLParsingException("no array found for key <" + r5 + ">, found [" + r3.getStrClass() + "] : " + r3, this);
    }

    public CLArray getArrayOrCreate(String r3) {
        CLArray r4 = getArrayOrNull(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        CLArray r5 = new CLArray(new char[0]);
        put(r3, r5);
        return r5;
    }

    public CLArray getArrayOrNull(String r3) {
        CLElement r4 = getOrNull(r3);
        if ((r4 instanceof CLArray) == true) goto L5;
        return null;
    L5:
        return (CLArray) r4;
    }

    public boolean getBoolean(String r5) throws CLParsingException {
        CLElement r3 = get(r5);
        if ((r3 instanceof CLToken) == false) goto L7;
        return ((CLToken) r3).getBoolean();
    L7:
        throw new CLParsingException("no boolean found for key <" + r5 + ">, found [" + r3.getStrClass() + "] : " + r3, this);
    }

    public float getFloat(String r5) throws CLParsingException {
        CLElement r3 = get(r5);
        if (r3 == null) goto L7;
        return r3.getFloat();
    L7:
        throw new CLParsingException("no float found for key <" + r5 + ">, found [" + r3.getStrClass() + "] : " + r3, this);
    }

    public float getFloatOrNaN(String r3) {
        CLElement r4 = getOrNull(r3);
        if ((r4 instanceof CLNumber) == true) goto L5;
        return Float.NaN;
    L5:
        return r4.getFloat();
    }

    public int getInt(String r5) throws CLParsingException {
        CLElement r3 = get(r5);
        if (r3 == null) goto L7;
        return r3.getInt();
    L7:
        throw new CLParsingException("no int found for key <" + r5 + ">, found [" + r3.getStrClass() + "] : " + r3, this);
    }

    public CLObject getObject(String r5) throws CLParsingException {
        CLElement r3 = get(r5);
        if ((r3 instanceof CLObject) == false) goto L7;
        return (CLObject) r3;
    L7:
        throw new CLParsingException("no object found for key <" + r5 + ">, found [" + r3.getStrClass() + "] : " + r3, this);
    }

    public CLObject getObjectOrNull(String r3) {
        CLElement r4 = getOrNull(r3);
        if ((r4 instanceof CLObject) == true) goto L5;
        return null;
    L5:
        return (CLObject) r4;
    }

    public CLElement getOrNull(String r4) {
        Iterator<CLElement> r3 = this.mElements.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        CLKey r5 = (CLKey) r3.next();
        if (r5.content().equals(r4) == false) goto L4;
        return r5.getValue();
    L9:
        return null;
    }

    public String getString(String r6) throws CLParsingException {
        CLElement r3 = get(r6);
        if ((r3 instanceof CLString) == true) goto L5;
        if (r3 == null) goto L8;
        String r4 = r3.getStrClass();
    L10:
        throw new CLParsingException("no string found for key <" + r6 + ">, found [" + r4 + "] : " + r3, this);
    L8:
        r4 = null;
        goto L10
    L5:
        return r3.content();
    }

    public String getStringOrNull(String r3) {
        CLElement r4 = getOrNull(r3);
        if ((r4 instanceof CLString) == true) goto L5;
        return null;
    L5:
        return r4.content();
    }

    public boolean has(String r4) {
        Iterator<CLElement> r3 = this.mElements.iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        CLElement r5 = r3.next();
        if ((r5 instanceof CLKey) == false) goto L4;
        if (((CLKey) r5).content().equals(r4) == false) goto L4;
        return true;
    L11:
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        return Objects.hash(new Object[]{this.mElements, Integer.valueOf(super.hashCode())});
    }

    public ArrayList<String> names() {
        ArrayList<String> r3 = new ArrayList();
        Iterator<CLElement> r4 = this.mElements.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        CLElement r5 = r4.next();
        if ((r5 instanceof CLKey) == false) goto L4;
        r3.add(((CLKey) r5).content());
        goto L4
    L8:
        return r3;
    }

    public void put(String r4, CLElement r5) {
        Iterator<CLElement> r3 = this.mElements.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        CLKey r6 = (CLKey) r3.next();
        if (r6.content().equals(r4) == false) goto L4;
        r6.set(r5);
        return;
    L9:
        CLKey r7 = (CLKey) CLKey.allocate(r4, r5);
        this.mElements.add(r7);
    }

    public void putNumber(String r3, float r4) {
        put(r3, new CLNumber(r4));
    }

    public void putString(String r4, String r5) {
        CLString r3 = new CLString(r5.toCharArray());
        r3.setStart(0);
        r3.setEnd(r5.length() - 1);
        put(r4, r3);
    }

    public void remove(String r5) {
        ArrayList r3 = new ArrayList();
        Iterator<CLElement> r4 = this.mElements.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        CLElement r6 = r4.next();
        if (((CLKey) r6).content().equals(r5) == false) goto L4;
        r3.add(r6);
        goto L4
    L8:
        Iterator r7 = r3.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        CLElement r8 = (CLElement) r7.next();
        this.mElements.remove(r8);
        goto L10
    }

    public int size() {
        return this.mElements.size();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator<CLElement> r4 = this.mElements.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        CLElement r5 = r4.next();
        if (r3.length() <= 0) goto L8;
        r3.append("; ");
    L8:
        r3.append(r5);
        goto L4
    L10:
        return super.toString() + " = <" + r3 + " >";
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    @NonNull
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo40clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    @NonNull
    public CLContainer clone() {
        CLContainer r3 = (CLContainer) super.clone();
        ArrayList<CLElement> r4 = new ArrayList(this.mElements.size());
        Iterator<CLElement> r5 = this.mElements.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        CLElement r6 = r5.next().clone();
        r6.setContainer(r3);
        r4.add(r6);
        goto L4
    L6:
        r3.mElements = r4;
        return r3;
    }

    public String getStringOrNull(int r3) {
        CLElement r4 = getOrNull(r3);
        if ((r4 instanceof CLString) == true) goto L5;
        return null;
    L5:
        return r4.content();
    }

    public float getFloat(int r4) throws CLParsingException {
        CLElement r3 = get(r4);
        if (r3 == null) goto L7;
        return r3.getFloat();
    L7:
        throw new CLParsingException("no float at index " + r4, this);
    }

    public int getInt(int r4) throws CLParsingException {
        CLElement r3 = get(r4);
        if (r3 == null) goto L7;
        return r3.getInt();
    L7:
        throw new CLParsingException("no int at index " + r4, this);
    }

    public CLElement getOrNull(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.mElements.size()) goto L6;
        return null;
    L6:
        return this.mElements.get(r3);
    }

    public CLElement get(int r4) throws CLParsingException {
        if (r4 < 0) goto L8;
        if (r4 >= this.mElements.size()) goto L8;
        return this.mElements.get(r4);
    L8:
        throw new CLParsingException("no element at index " + r4, this);
    }

    public CLArray getArray(int r4) throws CLParsingException {
        CLElement r3 = get(r4);
        if ((r3 instanceof CLArray) == false) goto L7;
        return (CLArray) r3;
    L7:
        throw new CLParsingException("no array at index " + r4, this);
    }

    public boolean getBoolean(int r4) throws CLParsingException {
        CLElement r3 = get(r4);
        if ((r3 instanceof CLToken) == false) goto L7;
        return ((CLToken) r3).getBoolean();
    L7:
        throw new CLParsingException("no boolean at index " + r4, this);
    }

    public CLObject getObject(int r4) throws CLParsingException {
        CLElement r3 = get(r4);
        if ((r3 instanceof CLObject) == false) goto L7;
        return (CLObject) r3;
    L7:
        throw new CLParsingException("no object at index " + r4, this);
    }

    public String getString(int r4) throws CLParsingException {
        CLElement r3 = get(r4);
        if ((r3 instanceof CLString) == false) goto L7;
        return r3.content();
    L7:
        throw new CLParsingException("no string at index " + r4, this);
    }
}
