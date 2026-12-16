package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1467aq {
    public static String[] A00;

    static {
        A00 = new String[]{"ltmF64ZweBQJPeOdif9BPyh7xrdDqMGm", "1hD4GCEv16m9ULjLseNq8NpSJScOpV4z", "cjybuzvgbX7cmH3axbx3qBHLU46", "3xOl7CJaqVAPHP1avR87ELk8GAlY0bDn", "t7u0RHWzousfLG5LtFWytgwP1DKhggaB", "Lz4xSMhIvLrTjJnzClIMi9mdhGC", "f5Kl57kllqDhIhPF", "i0IJI0KG8A89caPvqz1zLZN3nnLrP5V4"};
    }

    public static C1466ap A00(int r18, long[] r19, int[] r20, long r21) {
        int chunkSamplesRemaining = 8192 / r18;
        int r3 = 0;
        int rechunkedSampleCount = r20.length;
        int maxSampleCount = 0;
    L3:
        if (maxSampleCount >= rechunkedSampleCount) goto L5;
        r3 = r3 + N1.A05(r20[maxSampleCount], chunkSamplesRemaining);
        maxSampleCount = maxSampleCount + 1;
        goto L3
    L5:
        long[] r11 = new long[r3];
        int[] r12 = new int[r3];
        int originalSampleIndex = 0;
        long[] timestamps = new long[r3];
        int[] flags = new int[r3];
        int r4 = 0;
        int bufferSampleCount = 0;
        int r5 = 0;
    L6:
        int newSampleIndex = r20.length;
        String[] r6 = A00;
        String r7 = r6[0];
        String r8 = r6[3];
        int r9 = r7.charAt(21);
        int maxSampleCount2 = r8.charAt(21);
        if (r9 == maxSampleCount2) goto L17;
        String[] r10 = A00;
        r10[5] = "wNkrlldVaUTeajb4lzLgF8WCWCG";
        r10[2] = "yVUP0nv1OIaEI6s3laAD0V5uevr";
        if (r5 >= newSampleIndex) goto L15;
        int rechunkedSampleCount2 = r20[r5];
        long r13 = r19[r5];
    L11:
        if (rechunkedSampleCount2 <= 0) goto L13;
        int r14 = Math.min(chunkSamplesRemaining, rechunkedSampleCount2);
        r11[bufferSampleCount] = r13;
        r12[bufferSampleCount] = r18 * r14;
        originalSampleIndex = Math.max(originalSampleIndex, r12[bufferSampleCount]);
        timestamps[bufferSampleCount] = ((long) r4) * r21;
        flags[bufferSampleCount] = 1;
        r13 = r13 + ((long) r12[bufferSampleCount]);
        r4 = r4 + r14;
        rechunkedSampleCount2 = rechunkedSampleCount2 - r14;
        bufferSampleCount = bufferSampleCount + 1;
        goto L11
    L13:
        r5 = r5 + 1;
        goto L6
    L15:
        return new C1466ap(r11, r12, originalSampleIndex, timestamps, flags, r21 * ((long) r4), null);
    L17:
        throw new RuntimeException();
    }
}
