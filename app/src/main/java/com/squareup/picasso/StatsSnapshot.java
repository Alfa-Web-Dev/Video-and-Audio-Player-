package com.squareup.picasso;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes6.dex */
public class StatsSnapshot {
    public final long averageDownloadSize;
    public final long averageOriginalBitmapSize;
    public final long averageTransformedBitmapSize;
    public final long cacheHits;
    public final long cacheMisses;
    public final int downloadCount;
    public final int maxSize;
    public final int originalBitmapCount;
    public final int size;
    public final long timeStamp;
    public final long totalDownloadSize;
    public final long totalOriginalBitmapSize;
    public final long totalTransformedBitmapSize;
    public final int transformedBitmapCount;

    public StatsSnapshot(int r3, int r4, long r5, long r6, long r7, long r9, long r11, long r13, long r15, long r17, int r19, int r20, int r21, long r22) {
        this.maxSize = r3;
        this.size = r4;
        this.cacheHits = r5;
        this.cacheMisses = r6;
        this.totalDownloadSize = r7;
        this.totalOriginalBitmapSize = r9;
        this.totalTransformedBitmapSize = r11;
        this.averageDownloadSize = r13;
        this.averageOriginalBitmapSize = r15;
        this.averageTransformedBitmapSize = r17;
        this.downloadCount = r19;
        this.originalBitmapCount = r20;
        this.transformedBitmapCount = r21;
        this.timeStamp = r22;
    }

    public void dump() {
        StringWriter r3 = new StringWriter();
        dump(new PrintWriter(r3));
        Log.i("Picasso", r3.toString());
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.maxSize + ", size=" + this.size + ", cacheHits=" + this.cacheHits + ", cacheMisses=" + this.cacheMisses + ", downloadCount=" + this.downloadCount + ", totalDownloadSize=" + this.totalDownloadSize + ", averageDownloadSize=" + this.averageDownloadSize + ", totalOriginalBitmapSize=" + this.totalOriginalBitmapSize + ", totalTransformedBitmapSize=" + this.totalTransformedBitmapSize + ", averageOriginalBitmapSize=" + this.averageOriginalBitmapSize + ", averageTransformedBitmapSize=" + this.averageTransformedBitmapSize + ", originalBitmapCount=" + this.originalBitmapCount + ", transformedBitmapCount=" + this.transformedBitmapCount + ", timeStamp=" + this.timeStamp + '}';
    }

    public void dump(PrintWriter r3) {
        r3.println("===============BEGIN PICASSO STATS ===============");
        r3.println("Memory Cache Stats");
        r3.print("  Max Cache Size: ");
        r3.println(this.maxSize);
        r3.print("  Cache Size: ");
        r3.println(this.size);
        r3.print("  Cache % Full: ");
        r3.println((int) Math.ceil((this.size / this.maxSize) * 100.0f));
        r3.print("  Cache Hits: ");
        r3.println(this.cacheHits);
        r3.print("  Cache Misses: ");
        r3.println(this.cacheMisses);
        r3.println("Network Stats");
        r3.print("  Download Count: ");
        r3.println(this.downloadCount);
        r3.print("  Total Download Size: ");
        r3.println(this.totalDownloadSize);
        r3.print("  Average Download Size: ");
        r3.println(this.averageDownloadSize);
        r3.println("Bitmap Stats");
        r3.print("  Total Bitmaps Decoded: ");
        r3.println(this.originalBitmapCount);
        r3.print("  Total Bitmap Size: ");
        r3.println(this.totalOriginalBitmapSize);
        r3.print("  Total Transformed Bitmaps: ");
        r3.println(this.transformedBitmapCount);
        r3.print("  Total Transformed Bitmap Size: ");
        r3.println(this.totalTransformedBitmapSize);
        r3.print("  Average Bitmap Size: ");
        r3.println(this.averageOriginalBitmapSize);
        r3.print("  Average Transformed Bitmap Size: ");
        r3.println(this.averageTransformedBitmapSize);
        r3.println("===============END PICASSO STATS ===============");
        r3.flush();
    }
}
