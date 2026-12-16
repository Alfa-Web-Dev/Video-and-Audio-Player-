package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class SlidingPercentile {
    private static final Comparator<Sample> INDEX_COMPARATOR = null;
    private static final int MAX_RECYCLED_SAMPLES = 5;
    private static final int SORT_ORDER_BY_INDEX = 1;
    private static final int SORT_ORDER_BY_VALUE = 0;
    private static final int SORT_ORDER_NONE = -1;
    private static final Comparator<Sample> VALUE_COMPARATOR = null;
    private int currentSortOrder;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private final Sample[] recycledSamples;
    private final ArrayList<Sample> samples;
    private int totalWeight;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.SlidingPercentile$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class Sample {
        public int index;
        public float value;
        public int weight;

        private Sample() {
        }

        /* synthetic */ Sample(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        INDEX_COMPARATOR = new e();
        VALUE_COMPARATOR = new f();
    }

    public SlidingPercentile(int r3) {
        this.maxWeight = r3;
        this.recycledSamples = new Sample[5];
        this.samples = new ArrayList();
        this.currentSortOrder = -1;
    }

    public static /* synthetic */ int a(Sample r3, Sample r4) {
        return Float.compare(r3.value, r4.value);
    }

    public static /* synthetic */ int b(Sample r3, Sample r4) {
        return r3.index - r4.index;
    }

    private void ensureSortedByIndex() {
        if (this.currentSortOrder == 1) goto L6;
        Collections.sort(this.samples, INDEX_COMPARATOR);
        this.currentSortOrder = 1;
        return;
    }

    private void ensureSortedByValue() {
        if (this.currentSortOrder == 0) goto L6;
        Collections.sort(this.samples, VALUE_COMPARATOR);
        this.currentSortOrder = 0;
        return;
    }

    public void addSample(int r4, float r5) {
        ensureSortedByIndex();
        int r3 = this.recycledSampleCount;
        if (r3 <= 0) goto L5;
        Sample[] r6 = this.recycledSamples;
        int r7 = r3 - 1;
        this.recycledSampleCount = r7;
        Sample r8 = r6[r7];
    L6:
        int r9 = this.nextSampleIndex;
        this.nextSampleIndex = r9 + 1;
        r8.index = r9;
        r8.weight = r4;
        r8.value = r5;
        this.samples.add(r8);
        this.totalWeight += r4;
    L7:
        int r10 = this.totalWeight;
        int r11 = this.maxWeight;
        if (r10 <= r11) goto L15;
        int r12 = r10 - r11;
        Sample r13 = this.samples.get(0);
        int r14 = r13.weight;
        if (r14 <= r12) goto L11;
        r13.weight = r14 - r12;
        this.totalWeight -= r12;
        goto L7
    L11:
        this.totalWeight -= r14;
        this.samples.remove(0);
        int r15 = this.recycledSampleCount;
        if (r15 >= 5) goto L7;
        Sample[] r16 = this.recycledSamples;
        this.recycledSampleCount = r15 + 1;
        r16[r15] = r13;
        goto L7
    L15:
        return;
    L5:
        r8 = new Sample(null);
        goto L6
    }

    public float getPercentile(float r5) {
        ensureSortedByValue();
        float r6 = r5 * this.totalWeight;
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.samples.size()) goto L11;
        Sample r7 = this.samples.get(r3);
        r4 = r4 + r7.weight;
        if (r4 >= r6) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r7.value;
    L11:
        if (this.samples.isEmpty() == false) goto L14;
        return Float.NaN;
    L14:
        ArrayList<Sample> r8 = this.samples;
        return r8.get(r8.size() - 1).value;
    }

    public void reset() {
        this.samples.clear();
        this.currentSortOrder = -1;
        this.nextSampleIndex = 0;
        this.totalWeight = 0;
    }
}
