package androidx.preference;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PreferenceDataStore {
    public PreferenceDataStore() {
    }

    public boolean getBoolean(String r3, boolean r4) {
        return r4;
    }

    public float getFloat(String r3, float r4) {
        return r4;
    }

    public int getInt(String r3, int r4) {
        return r4;
    }

    public long getLong(String r3, long r4) {
        return r4;
    }

    @Nullable
    public String getString(String r3, @Nullable String r4) {
        return r4;
    }

    @Nullable
    public Set<String> getStringSet(String r3, @Nullable Set<String> r4) {
        return r4;
    }

    public void putBoolean(String r3, boolean r4) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putFloat(String r3, float r4) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putInt(String r3, int r4) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putLong(String r3, long r4) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putString(String r3, @Nullable String r4) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putStringSet(String r3, @Nullable Set<String> r4) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }
}
