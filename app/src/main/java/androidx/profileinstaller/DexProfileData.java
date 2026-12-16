package androidx.profileinstaller;

import androidx.annotation.NonNull;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class DexProfileData {

    @NonNull
    final String apkName;
    int classSetSize;

    @NonNull
    int[] classes;
    final long dexChecksum;

    @NonNull
    final String dexName;
    final int hotMethodRegionSize;
    long mTypeIdCount;

    @NonNull
    final TreeMap<Integer, Integer> methods;
    final int numMethodIds;

    DexProfileData(@NonNull String r3, @NonNull String r4, long r5, long r6, int r7, int r8, int r9, @NonNull int[] r10, @NonNull TreeMap<Integer, Integer> r11) {
        this.apkName = r3;
        this.dexName = r4;
        this.dexChecksum = r5;
        this.mTypeIdCount = r6;
        this.classSetSize = r7;
        this.hotMethodRegionSize = r8;
        this.numMethodIds = r9;
        this.classes = r10;
        this.methods = r11;
    }
}
