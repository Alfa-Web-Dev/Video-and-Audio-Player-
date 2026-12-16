package androidx.datastore.preferences.protobuf;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface LazyStringList extends ProtocolStringList {
    void add(ByteString r3);

    void add(byte[] r3);

    boolean addAllByteArray(Collection<byte[]> r3);

    boolean addAllByteString(Collection<? extends ByteString> r3);

    List<byte[]> asByteArrayList();

    byte[] getByteArray(int r3);

    ByteString getByteString(int r3);

    Object getRaw(int r3);

    List<?> getUnderlyingElements();

    LazyStringList getUnmodifiableView();

    void mergeFrom(LazyStringList r3);

    void set(int r3, ByteString r4);

    void set(int r3, byte[] r4);
}
