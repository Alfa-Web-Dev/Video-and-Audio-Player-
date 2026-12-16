package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
interface ReadWriteBuf extends ReadBuf {
    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    int limit();

    void put(byte r3);

    void put(byte[] r3, int r4, int r5);

    void putBoolean(boolean r3);

    void putDouble(double r3);

    void putFloat(float r3);

    void putInt(int r3);

    void putLong(long r3);

    void putShort(short r3);

    boolean requestCapacity(int r3);

    void set(int r3, byte r4);

    void set(int r3, byte[] r4, int r5, int r6);

    void setBoolean(int r3, boolean r4);

    void setDouble(int r3, double r4);

    void setFloat(int r3, float r4);

    void setInt(int r3, int r4);

    void setLong(int r3, long r4);

    void setShort(int r3, short r4);

    int writePosition();
}
