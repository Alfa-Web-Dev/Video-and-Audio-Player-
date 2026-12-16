package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public final class AudioCapabilities {
    public static final AudioCapabilities DEFAULT_AUDIO_CAPABILITIES = null;
    private final int maxChannelCount;
    private final int[] supportedEncodings;

    static {
        DEFAULT_AUDIO_CAPABILITIES = new AudioCapabilities(new int[]{2}, 2);
    }

    AudioCapabilities(int[] r3, int r4) {
        if (r3 == null) goto L5;
        int[] r5 = Arrays.copyOf(r3, r3.length);
        this.supportedEncodings = r5;
        Arrays.sort(r5);
    L6:
        this.maxChannelCount = r4;
        return;
    L5:
        this.supportedEncodings = new int[0];
        goto L6
    }

    public static AudioCapabilities getCapabilities(Context r3) {
        return getCapabilities(r3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AudioCapabilities) == true) goto L8;
        return false;
    L8:
        AudioCapabilities r6 = (AudioCapabilities) r5;
        if (Arrays.equals(this.supportedEncodings, r6.supportedEncodings) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.maxChannelCount != r6.maxChannelCount) goto L13;
        return true;
    }

    public int getMaxChannelCount() {
        return this.maxChannelCount;
    }

    public int hashCode() {
        return this.maxChannelCount + (Arrays.hashCode(this.supportedEncodings) * 31);
    }

    public boolean supportsEncoding(int r3) {
        if (Arrays.binarySearch(this.supportedEncodings, r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.maxChannelCount + ", supportedEncodings=" + Arrays.toString(this.supportedEncodings) + "]";
    }

    @SuppressLint({"InlinedApi"})
    static AudioCapabilities getCapabilities(Intent r4) {
        if (r4 == null) goto L9;
        if (r4.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) goto L9;
        return new AudioCapabilities(r4.getIntArrayExtra("android.media.extra.ENCODINGS"), r4.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
    L9:
        return DEFAULT_AUDIO_CAPABILITIES;
    }
}
