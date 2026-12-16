package org.jaudiotagger.audio.asf.data;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jaudiotagger.audio.asf.io.WriteableChunk;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataContainer extends Chunk implements WriteableChunk {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ContainerType containerType;
    private final Map<DescriptorPointer, List<MetadataDescriptor>> descriptors;
    private final DescriptorPointer perfPoint;

    private static final class DescriptorPointer {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private MetadataDescriptor desc;

        static {
        }

        public DescriptorPointer(MetadataDescriptor r3) {
            setDescriptor(r3);
        }

        public boolean equals(Object r6) {
            boolean r3 = false;
            if (r6 != this) goto L5;
            boolean r4 = true;
        L7:
            if ((r6 instanceof DescriptorPointer) == false) goto L18;
            if (r4 == true) goto L18;
            MetadataDescriptor r7 = ((DescriptorPointer) r6).desc;
            boolean r5 = this.desc.getName().equals(r7.getName());
            if (this.desc.getLanguageIndex() != r7.getLanguageIndex()) goto L12;
            boolean r8 = true;
        L13:
            boolean r9 = r5 & r8;
            if (this.desc.getStreamNumber() != r7.getStreamNumber()) goto L17;
            r3 = true;
        L17:
            return r9 & r3;
        L12:
            r8 = false;
        L18:
            return r4;
        L5:
            r4 = false;
            goto L7
        }

        public int hashCode() {
            return (((this.desc.getName().hashCode() * 31) + this.desc.getLanguageIndex()) * 31) + this.desc.getStreamNumber();
        }

        protected DescriptorPointer setDescriptor(MetadataDescriptor r3) {
            this.desc = r3;
            return this;
        }
    }

    static {
    }

    public MetadataContainer(ContainerType r4) {
        this(r4, 0, BigInteger.ZERO);
    }

    private static ContainerType determineType(GUID r5) throws IllegalArgumentException {
        ContainerType[] r3 = ContainerType.values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L8;
        ContainerType r7 = r3[r6];
        if (r7.getContainerGUID().equals(r5) == true) goto L9;
        r6 = r6 + 1;
    L9:
        if (r7 == null) goto L12;
        return r7;
    L12:
        throw new IllegalArgumentException("Unknown metadata container specified by GUID (" + r5.toString() + ")");
    L8:
        r7 = null;
        goto L9
    }

    public final void addDescriptor(MetadataDescriptor r7) throws IllegalArgumentException {
        this.containerType.assertConstraints(r7.getName(), r7.getRawData(), r7.getType(), r7.getStreamNumber(), r7.getLanguageIndex());
        if (isAddSupported(r7) == false) goto L24;
        DescriptorPointer r3 = this.perfPoint;
        monitor-enter(r3);
        List<MetadataDescriptor> r4 = this.descriptors.get(this.perfPoint.setDescriptor(r7));     // Catch: Throwable -> L19
        monitor-exit(r3);     // Catch: Throwable -> L19
        if (r4 != null) goto L11;
        r4 = new ArrayList();
        this.descriptors.put(new DescriptorPointer(r7), r4);
    L17:
        r4.add(r7);
        return;
    L11:
        if (r4.isEmpty() == true) goto L17;
        if (this.containerType.isMultiValued() == true) goto L17;
        throw new IllegalArgumentException("Container does not allow multiple values of descriptors with same name, language index and stream number");
    L19:
        th = move-exception;
        throw th;
    L24:
        throw new IllegalArgumentException("Descriptor cannot be added, see isAddSupported(...)");
    }

    protected final MetadataDescriptor assertDescriptor(String r3) {
        return assertDescriptor(r3, 0);
    }

    public final boolean containsDescriptor(MetadataDescriptor r3) {
        return this.descriptors.containsKey(this.perfPoint.setDescriptor(r3));
    }

    public final ContainerType getContainerType() {
        return this.containerType;
    }

    public long getCurrentAsfChunkSize() {
        Iterator<MetadataDescriptor> r3 = getDescriptors().iterator();
        long r4 = 26;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + ((long) r3.next().getCurrentAsfSize(this.containerType));
        goto L4
    L6:
        return r4;
    }

    public final int getDescriptorCount() {
        return getDescriptors().size();
    }

    public final List<MetadataDescriptor> getDescriptors() {
        ArrayList r3 = new ArrayList();
        Iterator<List<MetadataDescriptor>> r4 = this.descriptors.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.addAll(r4.next());
        goto L4
    L6:
        return r3;
    }

    public final List<MetadataDescriptor> getDescriptorsByName(String r5) {
        ArrayList r3 = new ArrayList();
        Iterator<List<MetadataDescriptor>> r4 = this.descriptors.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        List<MetadataDescriptor> r6 = r4.next();
        if (r6.isEmpty() == true) goto L4;
        if (r6.get(0).getName().equals(r5) == false) goto L4;
        r3.addAll(r6);
        goto L4
    L10:
        return r3;
    }

    protected final String getValueFor(String r3) {
        List<MetadataDescriptor> r4 = getDescriptorsByName(r3);
        if (r4 != null) goto L5;
        return "";
    L5:
        if (r4.isEmpty() == false) goto L7;
        return "";
    L7:
        return r4.get(0).getString();
    }

    public final boolean hasDescriptor(String r3) {
        return !getDescriptorsByName(r3).isEmpty();
    }

    public boolean isAddSupported(MetadataDescriptor r7) {
        if (getContainerType().checkConstraints(r7.getName(), r7.getRawData(), r7.getType(), r7.getStreamNumber(), r7.getLanguageIndex()) != null) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L8;
    L20:
        return r3;
    L8:
        if (getContainerType().isMultiValued() == true) goto L20;
        DescriptorPointer r4 = this.perfPoint;
        monitor-enter(r4);
        List<MetadataDescriptor> r8 = this.descriptors.get(this.perfPoint.setDescriptor(r7));     // Catch: Throwable -> L14
        if (r8 == null) goto L16;
        r3 = r8.isEmpty();     // Catch: Throwable -> L14
    L16:
        monitor-exit(r4);     // Catch: Throwable -> L14
        return r3;
    L14:
        th = move-exception;
        throw th;
    L5:
        r3 = false;
        goto L6
    }

    @Override // org.jaudiotagger.audio.asf.io.WriteableChunk
    public final boolean isEmpty() {
        boolean r3 = true;
        if (getDescriptorCount() == 0) goto L9;
        Iterator<MetadataDescriptor> r4 = getDescriptors().iterator();
    L5:
        if (r3 == false) goto L9;
        if (r4.hasNext() == false) goto L9;
        r3 = r3 & r4.next().isEmpty();
    L9:
        return r3;
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r5) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r5));
        Iterator<MetadataDescriptor> r4 = getDescriptors().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        MetadataDescriptor r6 = r4.next();
        r3.append(r5);
        r3.append("  |-> ");
        r3.append(r6);
        r3.append(Utils.LINE_SEPARATOR);
        goto L4
    L7:
        return r3.toString();
    }

    public final void removeDescriptorsByName(String r4) {
        Iterator<List<MetadataDescriptor>> r3 = this.descriptors.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        List<MetadataDescriptor> r5 = r3.next();
        if (r5.isEmpty() == true) goto L4;
        if (r5.get(0).getName().equals(r4) == false) goto L4;
        r3.remove();
        goto L4
    }

    protected final void setStringValue(String r3, String r4) {
        assertDescriptor(r3).setStringValue(r4);
    }

    public long writeInto(OutputStream r6) throws IOException {
        long r3 = getCurrentAsfChunkSize();
        List<MetadataDescriptor> r4 = getDescriptors();
        r6.write(getGuid().getBytes());
        Utils.writeUINT64(r3, r6);
        Utils.writeUINT16(r4.size(), r6);
        Iterator<MetadataDescriptor> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().writeInto(r6, this.containerType);
        goto L4
    L6:
        return r3;
    }

    public MetadataContainer(ContainerType r3, long r4, BigInteger r5) {
        super(r3.getContainerGUID(), r4, r5);
        this.descriptors = new Hashtable();
        this.perfPoint = new DescriptorPointer(new MetadataDescriptor(""));
        this.containerType = r3;
    }

    protected final MetadataDescriptor assertDescriptor(String r3, int r4) {
        List<MetadataDescriptor> r5 = getDescriptorsByName(r3);
        if (r5 != null) goto L5;
    L9:
        MetadataDescriptor r6 = new MetadataDescriptor(getContainerType(), r3, r4);
        addDescriptor(r6);
        return r6;
    L5:
        if (r5.isEmpty() == true) goto L9;
        return r5.get(0);
    }

    public MetadataContainer(GUID r3, long r4, BigInteger r5) {
        this(determineType(r3), r4, r5);
    }
}
