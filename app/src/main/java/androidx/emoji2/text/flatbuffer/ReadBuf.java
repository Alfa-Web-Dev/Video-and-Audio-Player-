package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
interface ReadBuf {
    byte[] data();

    byte get(int r3);

    boolean getBoolean(int r3);

    double getDouble(int r3);

    float getFloat(int r3);

    int getInt(int r3);

    long getLong(int r3);

    short getShort(int r3);

    String getString(int r3, int r4);

    int limit();
}
