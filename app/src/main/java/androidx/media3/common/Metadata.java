package androidx.media3.common;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Metadata {
    private final Entry[] entries;
    public final long presentationTimeUs;

    public interface Entry {
        @Nullable
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        @Nullable
        default Format getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(MediaMetadata.Builder r3) {
        }
    }

    public Metadata(Entry... r3) {
        this(-9223372036854775807L, r3);
    }

    @Nullable
    private <T extends Entry> T entryIfMatches(Entry r3, Class<T> r4, Predicate<T> r5) {
        if (r4.isAssignableFrom(r3.getClass()) == false) goto L7;
        T r6 = r4.cast(r3);
        if (r5.apply(r6) == false) goto L9;
        return r6;
    L9:
        return null;
    L7:
        return null;
    }

    public Metadata copyWithAppendedEntries(Entry... r5) {
        if (r5.length != 0) goto L6;
        return this;
    L6:
        return new Metadata(this.presentationTimeUs, (Entry[]) Util.nullSafeArrayConcatenation(this.entries, r5));
    }

    public Metadata copyWithAppendedEntriesFrom(@Nullable Metadata r3) {
        if (r3 != null) goto L5;
        return this;
    L5:
        return copyWithAppendedEntries(r3.entries);
    }

    public Metadata copyWithPresentationTimeUs(long r3) {
        if (this.presentationTimeUs != r3) goto L6;
        return this;
    L6:
        return new Metadata(r3, this.entries);
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L15:
        return false;
    L8:
        if (Metadata.class != r7.getClass()) goto L15;
        Metadata r8 = (Metadata) r7;
        if (Arrays.equals(this.entries, r8.entries) == false) goto L15;
        if (this.presentationTimeUs != r8.presentationTimeUs) goto L15;
        return true;
    }

    public Entry get(int r3) {
        return this.entries[r3];
    }

    public <T extends Entry> ImmutableList<T> getEntriesOfType(Class<T> r7) {
        ImmutableList.Builder r3 = ImmutableList.u();
        Entry[] r4 = this.entries;
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        Entry r8 = r4[r6];
        if (r7.isAssignableFrom(r8.getClass()) == false) goto L7;
        r3.i(r7.cast(r8));
    L7:
        r6 = r6 + 1;
        goto L3
    L9:
        return r3.m();
    }

    @Nullable
    public <T extends Entry> T getFirstEntryOfType(Class<T> r3) {
        return (T) getFirstMatchingEntry(r3, Predicates.b());
    }

    @Nullable
    public <T extends Entry> T getFirstMatchingEntry(Class<T> r5, Predicate<T> r6) {
        Entry[] r3 = this.entries;
        int r4 = r3.length;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L8;
        T r8 = (T) entryIfMatches(r3[r7], r5, r6);
        if (r8 != null) goto L6;
        r7 = r7 + 1;
        goto L3
    L6:
        return r8;
    L8:
        return null;
    }

    public <T extends Entry> ImmutableList<T> getMatchingEntries(Class<T> r6, Predicate<T> r7) {
        ImmutableList.Builder r3 = ImmutableList.u();
        Entry[] r4 = this.entries;
        int r5 = r4.length;
        int r8 = 0;
    L3:
        if (r8 >= r5) goto L9;
        Entry r9 = entryIfMatches(r4[r8], r6, r7);
        if (r9 == null) goto L7;
        r3.i(r9);
    L7:
        r8 = r8 + 1;
        goto L3
    L9:
        return r3.m();
    }

    public int hashCode() {
        return (Arrays.hashCode(this.entries) * 31) + Longs.g(this.presentationTimeUs);
    }

    public int length() {
        return this.entries.length;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("entries=");
        r3.append(Arrays.toString(this.entries));
        if (this.presentationTimeUs != (-9223372036854775807L)) goto L5;
        String r4 = "";
    L6:
        r3.append(r4);
        return r3.toString();
    L5:
        r4 = ", presentationTimeUs=" + this.presentationTimeUs;
        goto L6
    }

    public Metadata(long r3, Entry... r4) {
        this.presentationTimeUs = r3;
        this.entries = r4;
    }

    public Metadata(List<? extends Entry> r3) {
        this((Entry[]) r3.toArray(new Entry[0]));
    }

    public Metadata(long r3, List<? extends Entry> r4) {
        this(r3, (Entry[]) r4.toArray(new Entry[0]));
    }
}
