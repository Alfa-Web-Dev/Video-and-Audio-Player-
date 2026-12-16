package com.mbridge.msdk.playercommon.exoplayer2.source.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class AdPlaybackState {
    public static final int AD_STATE_AVAILABLE = 1;
    public static final int AD_STATE_ERROR = 4;
    public static final int AD_STATE_PLAYED = 3;
    public static final int AD_STATE_SKIPPED = 2;
    public static final int AD_STATE_UNAVAILABLE = 0;
    public static final AdPlaybackState NONE = null;
    public final int adGroupCount;
    public final long[] adGroupTimesUs;
    public final AdGroup[] adGroups;
    public final long adResumePositionUs;
    public final long contentDurationUs;

    public static final class AdGroup {
        public final int count;
        public final long[] durationsUs;
        public final int[] states;
        public final Uri[] uris;

        public AdGroup() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        @CheckResult
        private static long[] copyDurationsUsWithSpaceForAdCount(long[] r3, int r4) {
            int r5 = r3.length;
            int r6 = Math.max(r4, r5);
            long[] r7 = Arrays.copyOf(r3, r6);
            Arrays.fill(r7, r5, r6, -9223372036854775807L);
            return r7;
        }

        @CheckResult
        private static int[] copyStatesWithSpaceForAdCount(int[] r3, int r4) {
            int r5 = r3.length;
            int r6 = Math.max(r4, r5);
            int[] r7 = Arrays.copyOf(r3, r6);
            Arrays.fill(r7, r5, r6, 0);
            return r7;
        }

        public int getFirstAdIndexToPlay() {
            return getNextAdIndexToPlay(-1);
        }

        public int getNextAdIndexToPlay(int r4) {
            int r5 = r4 + 1;
        L3:
            int[] r3 = this.states;
            if (r5 >= r3.length) goto L10;
            int r6 = r3[r5];
            if (r6 == 0) goto L10;
            if (r6 == 1) goto L10;
            r5 = r5 + 1;
        L10:
            return r5;
        }

        public boolean hasUnplayedAds() {
            if (this.count != (-1)) goto L5;
            return true;
        L5:
            if (getFirstAdIndexToPlay() < this.count) goto L11;
            return false;
        L11:
            return true;
        }

        @CheckResult
        public AdGroup withAdCount(int r5) {
            if (this.count == (-1)) goto L5;
        L7:
            boolean r3 = false;
        L8:
            Assertions.checkArgument(r3);
            int[] r4 = copyStatesWithSpaceForAdCount(this.states, r5);
            long[] r6 = copyDurationsUsWithSpaceForAdCount(this.durationsUs, r5);
            return new AdGroup(r5, r4, (Uri[]) Arrays.copyOf(this.uris, r5), r6);
        L5:
            if (this.states.length > r5) goto L7;
            r3 = true;
            goto L8
        }

        @CheckResult
        public AdGroup withAdDurationsUs(long[] r5) {
            if (this.count != (-1)) goto L5;
        L8:
            boolean r3 = true;
        L9:
            Assertions.checkArgument(r3);
            int r4 = r5.length;
            Uri[] r6 = this.uris;
            if (r4 >= r6.length) goto L13;
            r5 = copyDurationsUsWithSpaceForAdCount(r5, r6.length);
        L13:
            return new AdGroup(this.count, this.states, this.uris, r5);
        L5:
            if (r5.length <= this.uris.length) goto L8;
            r3 = false;
            goto L9
        }

        @CheckResult
        public AdGroup withAdState(int r6, int r7) {
            int r3 = this.count;
            boolean r4 = false;
            if (r3 == (-1)) goto L7;
            if (r7 < r3) goto L7;
            boolean r5 = false;
        L8:
            Assertions.checkArgument(r5);
            int[] r8 = copyStatesWithSpaceForAdCount(this.states, r7 + 1);
            int r9 = r8[r7];
            if (r9 == 0) goto L12;
            if (r9 == 1) goto L12;
            if (r9 == r6) goto L12;
        L13:
            Assertions.checkArgument(r4);
            long[] r10 = this.durationsUs;
            if (r10.length == r8.length) goto L17;
            r10 = copyDurationsUsWithSpaceForAdCount(r10, r8.length);
        L17:
            Uri[] r11 = this.uris;
            if (r11.length == r8.length) goto L21;
            r11 = (Uri[]) Arrays.copyOf(r11, r8.length);
        L21:
            r8[r7] = r6;
            return new AdGroup(this.count, r8, r11, r10);
        L12:
            r4 = true;
        L7:
            r5 = true;
            goto L8
        }

        @CheckResult
        public AdGroup withAdUri(Uri r6, int r7) {
            int r3 = this.count;
            boolean r4 = false;
            if (r3 == (-1)) goto L7;
            if (r7 < r3) goto L7;
            boolean r5 = false;
        L8:
            Assertions.checkArgument(r5);
            int[] r8 = copyStatesWithSpaceForAdCount(this.states, r7 + 1);
            if (r8[r7] != 0) goto L11;
            r4 = true;
        L11:
            Assertions.checkArgument(r4);
            long[] r9 = this.durationsUs;
            if (r9.length == r8.length) goto L15;
            r9 = copyDurationsUsWithSpaceForAdCount(r9, r8.length);
        L15:
            Uri[] r10 = (Uri[]) Arrays.copyOf(this.uris, r8.length);
            r10[r7] = r6;
            r8[r7] = 1;
            return new AdGroup(this.count, r8, r10, r9);
        L7:
            r5 = true;
            goto L8
        }

        @CheckResult
        public AdGroup withAllAdsSkipped() {
            int r3 = 0;
            if (this.count == (-1)) goto L5;
            int[] r4 = this.states;
            int r5 = r4.length;
            int[] r6 = Arrays.copyOf(r4, r5);
        L7:
            if (r3 >= r5) goto L14;
            int r7 = r6[r3];
            if (r7 == 1) goto L11;
            if (r7 == 0) goto L11;
        L12:
            r3 = r3 + 1;
        L11:
            r6[r3] = 2;
            goto L12
        L14:
            return new AdGroup(r5, r6, this.uris, this.durationsUs);
        L5:
            return new AdGroup(0, new int[0], new Uri[0], new long[0]);
        }

        private AdGroup(int r3, int[] r4, Uri[] r5, long[] r6) {
            if (r4.length != r5.length) goto L5;
            boolean r7 = true;
        L6:
            Assertions.checkArgument(r7);
            this.count = r3;
            this.states = r4;
            this.uris = r5;
            this.durationsUs = r6;
            return;
        L5:
            r7 = false;
            goto L6
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdState {
    }

    static {
        NONE = new AdPlaybackState(new long[0]);
    }

    public AdPlaybackState(long... r4) {
        int r3 = r4.length;
        this.adGroupCount = r3;
        this.adGroupTimesUs = Arrays.copyOf(r4, r3);
        this.adGroups = new AdGroup[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        this.adGroups[r5] = new AdGroup();
        r5 = r5 + 1;
        goto L3
    L5:
        this.adResumePositionUs = 0;
        this.contentDurationUs = -9223372036854775807L;
    }

    public int getAdGroupIndexAfterPositionUs(long r7) {
        int r3 = 0;
    L3:
        long[] r4 = this.adGroupTimesUs;
        if (r3 >= r4.length) goto L13;
        long r5 = r4[r3];
        if (r5 == Long.MIN_VALUE) goto L13;
        if (r7 >= r5) goto L11;
        if (this.adGroups[r3].hasUnplayedAds() == true) goto L13;
    L11:
        r3 = r3 + 1;
    L13:
        if (r3 >= this.adGroupTimesUs.length) goto L15;
        return r3;
    L15:
        return -1;
    }

    public int getAdGroupIndexForPositionUs(long r7) {
        int r3 = this.adGroupTimesUs.length - 1;
    L3:
        if (r3 < 0) goto L9;
        long r4 = this.adGroupTimesUs[r3];
        if (r4 == Long.MIN_VALUE) goto L8;
        if (r4 <= r7) goto L9;
    L8:
        r3 = r3 - 1;
    L9:
        if (r3 >= 0) goto L11;
        return -1;
    L11:
        if (this.adGroups[r3].hasUnplayedAds() == false) goto L19;
        return r3;
    L19:
        return -1;
    }

    @CheckResult
    public AdPlaybackState withAdCount(int r9, int r10) {
        if (r10 <= 0) goto L4;
        boolean r3 = true;
    L5:
        Assertions.checkArgument(r3);
        AdGroup[] r4 = this.adGroups;
        if (r4[r9].count != r10) goto L8;
        return this;
    L8:
        AdGroup[] r5 = (AdGroup[]) Arrays.copyOf(r4, r4.length);
        r5[r9] = this.adGroups[r9].withAdCount(r10);
        return new AdPlaybackState(this.adGroupTimesUs, r5, this.adResumePositionUs, this.contentDurationUs);
    L4:
        r3 = false;
        goto L5
    }

    @CheckResult
    public AdPlaybackState withAdDurationsUs(long[][] r9) {
        AdGroup[] r3 = this.adGroups;
        AdGroup[] r4 = (AdGroup[]) Arrays.copyOf(r3, r3.length);
        int r5 = 0;
    L4:
        if (r5 >= this.adGroupCount) goto L7;
        r4[r5] = r4[r5].withAdDurationsUs(r9[r5]);
        r5 = r5 + 1;
        goto L4
    L7:
        return new AdPlaybackState(this.adGroupTimesUs, r4, this.adResumePositionUs, this.contentDurationUs);
    }

    @CheckResult
    public AdPlaybackState withAdLoadError(int r9, int r10) {
        AdGroup[] r3 = this.adGroups;
        AdGroup[] r4 = (AdGroup[]) Arrays.copyOf(r3, r3.length);
        r4[r9] = r4[r9].withAdState(4, r10);
        return new AdPlaybackState(this.adGroupTimesUs, r4, this.adResumePositionUs, this.contentDurationUs);
    }

    @CheckResult
    public AdPlaybackState withAdResumePositionUs(long r9) {
        if (this.adResumePositionUs != r9) goto L6;
        return this;
    L6:
        return new AdPlaybackState(this.adGroupTimesUs, this.adGroups, r9, this.contentDurationUs);
    }

    @CheckResult
    public AdPlaybackState withAdUri(int r9, int r10, Uri r11) {
        AdGroup[] r3 = this.adGroups;
        AdGroup[] r4 = (AdGroup[]) Arrays.copyOf(r3, r3.length);
        r4[r9] = r4[r9].withAdUri(r11, r10);
        return new AdPlaybackState(this.adGroupTimesUs, r4, this.adResumePositionUs, this.contentDurationUs);
    }

    @CheckResult
    public AdPlaybackState withContentDurationUs(long r9) {
        if (this.contentDurationUs != r9) goto L6;
        return this;
    L6:
        return new AdPlaybackState(this.adGroupTimesUs, this.adGroups, this.adResumePositionUs, r9);
    }

    @CheckResult
    public AdPlaybackState withPlayedAd(int r9, int r10) {
        AdGroup[] r3 = this.adGroups;
        AdGroup[] r4 = (AdGroup[]) Arrays.copyOf(r3, r3.length);
        r4[r9] = r4[r9].withAdState(3, r10);
        return new AdPlaybackState(this.adGroupTimesUs, r4, this.adResumePositionUs, this.contentDurationUs);
    }

    @CheckResult
    public AdPlaybackState withSkippedAd(int r9, int r10) {
        AdGroup[] r3 = this.adGroups;
        AdGroup[] r4 = (AdGroup[]) Arrays.copyOf(r3, r3.length);
        r4[r9] = r4[r9].withAdState(2, r10);
        return new AdPlaybackState(this.adGroupTimesUs, r4, this.adResumePositionUs, this.contentDurationUs);
    }

    @CheckResult
    public AdPlaybackState withSkippedAdGroup(int r9) {
        AdGroup[] r3 = this.adGroups;
        AdGroup[] r4 = (AdGroup[]) Arrays.copyOf(r3, r3.length);
        r4[r9] = r4[r9].withAllAdsSkipped();
        return new AdPlaybackState(this.adGroupTimesUs, r4, this.adResumePositionUs, this.contentDurationUs);
    }

    private AdPlaybackState(long[] r3, AdGroup[] r4, long r5, long r6) {
        this.adGroupCount = r4.length;
        this.adGroupTimesUs = r3;
        this.adGroups = r4;
        this.adResumePositionUs = r5;
        this.contentDurationUs = r6;
    }
}
