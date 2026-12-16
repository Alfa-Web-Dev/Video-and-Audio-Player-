package org.jsoup.parser;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
final class Tokeniser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f99158a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f99159b = null;

    static {
        char[] r3 = {'\t', '\n', TokenParser.CR, '\f', TokenParser.SP, '<', '&'};
        f99158a = r3;
        f99159b = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(r3);
    }
}
