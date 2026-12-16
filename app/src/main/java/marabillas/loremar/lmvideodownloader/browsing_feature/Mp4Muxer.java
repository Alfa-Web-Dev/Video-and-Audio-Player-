package marabillas.loremar.lmvideodownloader.browsing_feature;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import java.io.File;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4Muxer {
    public static boolean a(File r18, File r19, File r20) {
        boolean r3 = false;
        MediaExtractor r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        Log.d("DM_DEBUG", "Mp4Muxer (MediaMuxer): video=" + r18.length() + " audio=" + r19.length());     // Catch: Throwable -> L6 Exception -> L8
        if (r20.exists() == false) goto L10;
        r20.delete();     // Catch: Throwable -> L6 Exception -> L8
    L10:
        MediaMuxer r5 = new MediaMuxer(r20.getAbsolutePath(), 0);     // Catch: Throwable -> L6 Exception -> L8
    L149:
        MediaExtractor r6 = new MediaExtractor();     // Catch: Throwable -> L76 Exception -> L78
    L151:
        r6.setDataSource(r18.getAbsolutePath());     // Catch: Throwable -> L21 Exception -> L24
        int r7 = 0;
    L15:
        if (r7 >= r6.getTrackCount()) goto L28;
        MediaFormat r8 = r6.getTrackFormat(r7);     // Catch: Throwable -> L21 Exception -> L24
        String r10 = r8.getString(IMediaFormat.KEY_MIME);     // Catch: Throwable -> L21 Exception -> L24
        if (r10 == null) goto L27;
        if (r10.startsWith("video/") == false) goto L27;
        int r9 = r5.addTrack(r8);     // Catch: Throwable -> L21 Exception -> L24
        Log.d("DM_DEBUG", "Video track: " + r10 + " → muxer track " + r9);     // Catch: Throwable -> L21 Exception -> L24
    L29:
        if (r7 != (-1)) goto L34;
        Log.e("DM_DEBUG", "No video track found in video file");     // Catch: Throwable -> L21 Exception -> L24
        r6.release();     // Catch: Exception -> L100
    L118:
        r5.release();     // Catch: Exception -> L101
    L33:
        return false;
    L34:
        MediaExtractor r11 = new MediaExtractor();     // Catch: Throwable -> L21 Exception -> L24
        r11.setDataSource(r19.getAbsolutePath());     // Catch: Throwable -> L43 Exception -> L45
        int r12 = 0;
    L37:
        if (r12 >= r11.getTrackCount()) goto L48;
        MediaFormat r13 = r11.getTrackFormat(r12);     // Catch: Throwable -> L43 Exception -> L45
        String r14 = r13.getString(IMediaFormat.KEY_MIME);     // Catch: Throwable -> L43 Exception -> L45
        if (r14 == null) goto L47;
        if (r14.startsWith("audio/") == false) goto L47;
        int r15 = r5.addTrack(r13);     // Catch: Throwable -> L43 Exception -> L45
        Log.d("DM_DEBUG", "Audio track: " + r14 + " → muxer track " + r15);     // Catch: Throwable -> L43 Exception -> L45
    L49:
        if (r12 != (-1)) goto L55;
        Log.e("DM_DEBUG", "No audio track found in audio file");     // Catch: Throwable -> L43 Exception -> L45
        r6.release();     // Catch: Exception -> L102
    L137:
        r11.release();     // Catch: Exception -> L103
    L122:
        r5.release();     // Catch: Exception -> L104
    L54:
        return false;
    L55:
        r5.start();     // Catch: Throwable -> L43 Exception -> L45
        ByteBuffer r16 = ByteBuffer.allocateDirect(1048576);     // Catch: Throwable -> L43 Exception -> L45
        MediaCodec.BufferInfo r17 = new MediaCodec.BufferInfo();     // Catch: Throwable -> L43 Exception -> L45
        r6.selectTrack(r7);     // Catch: Throwable -> L43 Exception -> L45
        long r110 = 0;
        r6.seekTo(0, 2);     // Catch: Throwable -> L43 Exception -> L45
        long r111 = 0;
    L56:
        r16.clear();     // Catch: Throwable -> L43 Exception -> L45
        int r112 = r6.readSampleData(r16, r3 ? 1 : 0);     // Catch: Throwable -> L43 Exception -> L45
        if (r112 < 0) goto L58;
        r17.offset = r3 ? 1 : 0;     // Catch: Throwable -> L43 Exception -> L45
        r17.size = r112;     // Catch: Throwable -> L43 Exception -> L45
        boolean r113 = r3 ? 1 : 0;
        int r114 = r12;
        r17.presentationTimeUs = r6.getSampleTime();     // Catch: Throwable -> L43 Exception -> L74
        r17.flags = r6.getSampleFlags();     // Catch: Throwable -> L43 Exception -> L74
        r5.writeSampleData(r9, r16, r17);     // Catch: Throwable -> L43 Exception -> L74
        r6.advance();     // Catch: Throwable -> L43 Exception -> L74
        r111 = r111 + 1;
        r12 = r114;
        r3 = r113 ? 1 : 0;
    L74:
        e = e;
    L26:
        r4 = r6;
    L141:
        Log.e("DM_DEBUG", "Mp4Muxer error: " + e.getMessage(), e);     // Catch: Throwable -> L84
        if (r20.exists() == false) goto L86;
        r20.delete();     // Catch: Throwable -> L84
    L86:
        if (r4 != null) goto L145;
    L88:
        if (r11 != null) goto L139;
    L90:
        if (r5 != null) goto L120;
    L92:
        return r113;
    L120:
        r5.release();     // Catch: Exception -> L110
        goto L92
    L139:
        r11.release();     // Catch: Exception -> L109
        goto L90
    L145:
        r4.release();     // Catch: Exception -> L108
    L84:
        th = th;
    L93:
        if (r4 != null) goto L133;
    L95:
        if (r11 != null) goto L126;
    L97:
        if (r5 == null) goto L162;
        r5.release();     // Catch: Exception -> L113
        throw th;
    L163:
        throw th;
    L162:
        throw th;
    L126:
        r11.release();     // Catch: Exception -> L112
        goto L97
    L133:
        r4.release();     // Catch: Exception -> L111
        goto L95
    L58:
        Log.d("DM_DEBUG", "Video samples written: " + r111);     // Catch: Throwable -> L43 Exception -> L45
        r11.selectTrack(r12);     // Catch: Throwable -> L43 Exception -> L45
        r11.seekTo(0, 2);     // Catch: Throwable -> L43 Exception -> L45
    L59:
        r16.clear();     // Catch: Throwable -> L43 Exception -> L45
        int r21 = r11.readSampleData(r16, r3 ? 1 : 0);     // Catch: Throwable -> L43 Exception -> L45
        if (r21 < 0) goto L61;
        r17.offset = r3 ? 1 : 0;     // Catch: Throwable -> L43 Exception -> L45
        r17.size = r21;     // Catch: Throwable -> L43 Exception -> L45
        r17.presentationTimeUs = r11.getSampleTime();     // Catch: Throwable -> L43 Exception -> L45
        r17.flags = r11.getSampleFlags();     // Catch: Throwable -> L43 Exception -> L45
        r5.writeSampleData(r15, r16, r17);     // Catch: Throwable -> L43 Exception -> L45
        r11.advance();     // Catch: Throwable -> L43 Exception -> L45
        r110 = r110 + 1;     // Catch: Throwable -> L43 Exception -> L45
        goto L59
    L61:
        Log.d("DM_DEBUG", "Audio samples written: " + r110);     // Catch: Throwable -> L43 Exception -> L45
        r5.stop();     // Catch: Throwable -> L43 Exception -> L45
        Log.d("DM_DEBUG", "Mux complete. Output size: " + r20.length());     // Catch: Throwable -> L43 Exception -> L45
        if (r20.length() <= 1000) goto L116;
        r3 = true;
    L116:
        r6.release();     // Catch: Exception -> L105
    L131:
        r11.release();     // Catch: Exception -> L106
    L128:
        r5.release();     // Catch: Exception -> L107
    L68:
        return r3;
    L47:
        r12 = r12 + 1;     // Catch: Throwable -> L43 Exception -> L45
        goto L37
    L48:
        r12 = -1;
        r15 = -1;
    L45:
        e = e;
        r113 = false;
    L43:
        th = th;
    L23:
        r4 = r6;
    L27:
        r7 = r7 + 1;     // Catch: Throwable -> L21 Exception -> L24
        goto L15
    L28:
        r7 = -1;
        r9 = -1;
    L24:
        e = e;
        r113 = false;
        r11 = null;
    L21:
        th = th;
        r11 = null;
    L78:
        e = e;
        r113 = false;
        r11 = null;
    L76:
        th = th;
        r11 = null;
    L8:
        e = e;
        r113 = false;
        r5 = null;
        r11 = null;
    L6:
        th = th;
        r5 = null;
        r11 = null;
        goto L93
    }
}
