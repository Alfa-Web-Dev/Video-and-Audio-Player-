package androidx.webkit.internal;

import androidx.media3.common.MimeTypes;
import com.google.android.gms.cast.HlsSegmentFormat;
import com.loopj.android.http.RequestParams;
import java.net.URLConnection;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes2.dex */
class MimeUtil {
    private MimeUtil() {
    }

    public static String getMimeFromFileName(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = URLConnection.guessContentTypeFromName(r3);
        if (r4 == null) goto L9;
        return r4;
    L9:
        return guessHardcodedMime(r3);
    }

    private static String guessHardcodedMime(String r5) {
        byte r3 = 46;
        int r4 = r5.lastIndexOf(46);
        if (r4 != (-1)) goto L5;
        return null;
    L5:
        String r6 = r5.substring(r4 + 1).toLowerCase();
        r6.getClass();
        switch(r6.hashCode()) {
            case 3315: goto L204;
            case 3401: goto L200;
            case 97669: goto L196;
            case 98819: goto L192;
            case 102340: goto L188;
            case 103649: goto L184;
            case 104085: goto L180;
            case 105441: goto L176;
            case 106458: goto L172;
            case 106479: goto L168;
            case 108089: goto L164;
            case 108150: goto L160;
            case 108272: goto L156;
            case 108273: goto L152;
            case 108324: goto L148;
            case 109961: goto L144;
            case 109967: goto L140;
            case 109973: goto L136;
            case 109982: goto L132;
            case 110834: goto L128;
            case 111030: goto L124;
            case 111145: goto L120;
            case 114276: goto L116;
            case 114791: goto L112;
            case 114833: goto L108;
            case 117484: goto L104;
            case 118660: goto L100;
            case 118807: goto L96;
            case 120609: goto L92;
            case 3000872: goto L88;
            case 3145576: goto L84;
            case 3213227: goto L80;
            case 3259225: goto L76;
            case 3268712: goto L72;
            case 3271912: goto L68;
            case 3358085: goto L64;
            case 3418175: goto L60;
            case 3529614: goto L56;
            case 3542678: goto L52;
            case 3559925: goto L48;
            case 3642020: goto L44;
            case 3645337: goto L40;
            case 3645340: goto L36;
            case 3655064: goto L32;
            case 3678569: goto L28;
            case 96488848: goto L24;
            case 103877016: goto L21;
            case 106703064: goto L17;
            case 109418142: goto L13;
            case 114035747: goto L9;
            default: goto L7;
        };
    L7:
        r3 = -1;
    L207:
        switch(r3) {
            case 0: goto L267;
            case 1: goto L265;
            case 2: goto L263;
            case 3: goto L261;
            case 4: goto L259;
            case 5: goto L257;
            case 6: goto L255;
            case 7: goto L253;
            case 8: goto L251;
            case 9: goto L249;
            case 10: goto L247;
            case 11: goto L265;
            case 12: goto L245;
            case 13: goto L249;
            case 14: goto L243;
            case 15: goto L241;
            case 16: goto L241;
            case 17: goto L239;
            case 18: goto L239;
            case 19: goto L237;
            case 20: goto L253;
            case 21: goto L235;
            case 22: goto L233;
            case 23: goto L267;
            case 24: goto L231;
            case 25: goto L229;
            case 26: goto L227;
            case 27: goto L225;
            case 28: goto L223;
            case 29: goto L221;
            case 30: goto L219;
            case 31: goto L257;
            case 32: goto L253;
            case 33: goto L253;
            case 34: goto L217;
            case 35: goto L243;
            case 36: goto L241;
            case 37: goto L257;
            case 38: goto L233;
            case 39: goto L231;
            case 40: goto L215;
            case 41: goto L213;
            case 42: goto L211;
            case 43: goto L209;
            case 44: goto L227;
            case 45: goto L257;
            case 46: goto L247;
            case 47: goto L253;
            case 48: goto L257;
            case 49: goto L227;
            default: goto L208;
        };
    L208:
        return null;
    L209:
        return "application/font-woff";
    L211:
        return MimeTypes.IMAGE_WEBP;
    L213:
        return "video/webm";
    L215:
        return "application/wasm";
    L217:
        return RequestParams.APPLICATION_JSON;
    L219:
        return "audio/flac";
    L221:
        return "image/apng";
    L223:
        return "application/zip";
    L225:
        return "text/xml";
    L227:
        return "application/xhtml+xml";
    L229:
        return MimeTypes.AUDIO_WAV;
    L231:
        return ImageFormats.MIME_TYPE_TIFF;
    L233:
        return "image/svg+xml";
    L235:
        return "image/png";
    L237:
        return "application/pdf";
    L239:
        return MimeTypes.VIDEO_OGG;
    L241:
        return MimeTypes.AUDIO_OGG;
    L243:
        return "video/mpeg";
    L245:
        return "audio/mpeg";
    L247:
        return "multipart/related";
    L249:
        return "video/mp4";
    L251:
        return "audio/x-m4a";
    L253:
        return "image/jpeg";
    L255:
        return "image/x-icon";
    L257:
        return "text/html";
    L259:
        return ImageFormats.MIME_TYPE_GIF;
    L261:
        return "text/css";
    L263:
        return "image/bmp";
    L265:
        return "text/javascript";
    L267:
        return "application/gzip";
    L9:
        if (r6.equals("xhtml") == false) goto L269;
        r3 = 49;
        goto L207
    L269:
        r3 = -1;
        goto L207
    L13:
        if (r6.equals("shtml") == false) goto L270;
        r3 = 48;
        goto L207
    L270:
        r3 = -1;
        goto L207
    L17:
        if (r6.equals("pjpeg") == false) goto L271;
        r3 = 47;
        goto L207
    L271:
        r3 = -1;
        goto L207
    L21:
        if (r6.equals("mhtml") == true) goto L207;
        r3 = -1;
        goto L207
    L24:
        if (r6.equals("ehtml") == false) goto L273;
        r3 = 45;
        goto L207
    L273:
        r3 = -1;
        goto L207
    L28:
        if (r6.equals("xhtm") == false) goto L274;
        r3 = 44;
        goto L207
    L274:
        r3 = -1;
        goto L207
    L32:
        if (r6.equals("woff") == false) goto L275;
        r3 = 43;
        goto L207
    L275:
        r3 = -1;
        goto L207
    L36:
        if (r6.equals("webp") == false) goto L276;
        r3 = 42;
        goto L207
    L276:
        r3 = -1;
        goto L207
    L40:
        if (r6.equals("webm") == false) goto L277;
        r3 = 41;
        goto L207
    L277:
        r3 = -1;
        goto L207
    L44:
        if (r6.equals("wasm") == false) goto L278;
        r3 = 40;
        goto L207
    L278:
        r3 = -1;
        goto L207
    L48:
        if (r6.equals("tiff") == false) goto L279;
        r3 = 39;
        goto L207
    L279:
        r3 = -1;
        goto L207
    L52:
        if (r6.equals("svgz") == false) goto L280;
        r3 = 38;
        goto L207
    L280:
        r3 = -1;
        goto L207
    L56:
        if (r6.equals("shtm") == false) goto L281;
        r3 = 37;
        goto L207
    L281:
        r3 = -1;
        goto L207
    L60:
        if (r6.equals("opus") == false) goto L282;
        r3 = 36;
        goto L207
    L282:
        r3 = -1;
        goto L207
    L64:
        if (r6.equals("mpeg") == false) goto L283;
        r3 = 35;
        goto L207
    L283:
        r3 = -1;
        goto L207
    L68:
        if (r6.equals("json") == false) goto L284;
        r3 = 34;
        goto L207
    L284:
        r3 = -1;
        goto L207
    L72:
        if (r6.equals("jpeg") == false) goto L285;
        r3 = 33;
        goto L207
    L285:
        r3 = -1;
        goto L207
    L76:
        if (r6.equals("jfif") == false) goto L286;
        r3 = 32;
        goto L207
    L286:
        r3 = -1;
        goto L207
    L80:
        if (r6.equals("html") == false) goto L287;
        r3 = 31;
        goto L207
    L287:
        r3 = -1;
        goto L207
    L84:
        if (r6.equals("flac") == false) goto L288;
        r3 = 30;
        goto L207
    L288:
        r3 = -1;
        goto L207
    L88:
        if (r6.equals("apng") == false) goto L289;
        r3 = 29;
        goto L207
    L289:
        r3 = -1;
        goto L207
    L92:
        if (r6.equals("zip") == false) goto L290;
        r3 = 28;
        goto L207
    L290:
        r3 = -1;
        goto L207
    L96:
        if (r6.equals("xml") == false) goto L291;
        r3 = 27;
        goto L207
    L291:
        r3 = -1;
        goto L207
    L100:
        if (r6.equals("xht") == false) goto L292;
        r3 = 26;
        goto L207
    L292:
        r3 = -1;
        goto L207
    L104:
        if (r6.equals("wav") == false) goto L293;
        r3 = 25;
        goto L207
    L293:
        r3 = -1;
        goto L207
    L108:
        if (r6.equals("tif") == false) goto L294;
        r3 = 24;
        goto L207
    L294:
        r3 = -1;
        goto L207
    L112:
        if (r6.equals("tgz") == false) goto L295;
        r3 = 23;
        goto L207
    L295:
        r3 = -1;
        goto L207
    L116:
        if (r6.equals("svg") == false) goto L296;
        r3 = 22;
        goto L207
    L296:
        r3 = -1;
        goto L207
    L120:
        if (r6.equals("png") == false) goto L297;
        r3 = 21;
        goto L207
    L297:
        r3 = -1;
        goto L207
    L124:
        if (r6.equals("pjp") == false) goto L298;
        r3 = 20;
        goto L207
    L298:
        r3 = -1;
        goto L207
    L128:
        if (r6.equals("pdf") == false) goto L299;
        r3 = 19;
        goto L207
    L299:
        r3 = -1;
        goto L207
    L132:
        if (r6.equals("ogv") == false) goto L300;
        r3 = 18;
        goto L207
    L300:
        r3 = -1;
        goto L207
    L136:
        if (r6.equals("ogm") == false) goto L301;
        r3 = 17;
        goto L207
    L301:
        r3 = -1;
        goto L207
    L140:
        if (r6.equals("ogg") == false) goto L302;
        r3 = 16;
        goto L207
    L302:
        r3 = -1;
        goto L207
    L144:
        if (r6.equals("oga") == false) goto L303;
        r3 = 15;
        goto L207
    L303:
        r3 = -1;
        goto L207
    L148:
        if (r6.equals("mpg") == false) goto L304;
        r3 = 14;
        goto L207
    L304:
        r3 = -1;
        goto L207
    L152:
        if (r6.equals("mp4") == false) goto L305;
        r3 = 13;
        goto L207
    L305:
        r3 = -1;
        goto L207
    L156:
        if (r6.equals(HlsSegmentFormat.MP3) == false) goto L306;
        r3 = 12;
        goto L207
    L306:
        r3 = -1;
        goto L207
    L160:
        if (r6.equals("mjs") == false) goto L307;
        r3 = 11;
        goto L207
    L307:
        r3 = -1;
        goto L207
    L164:
        if (r6.equals("mht") == false) goto L308;
        r3 = 10;
        goto L207
    L308:
        r3 = -1;
        goto L207
    L168:
        if (r6.equals("m4v") == false) goto L309;
        r3 = 9;
        goto L207
    L309:
        r3 = -1;
        goto L207
    L172:
        if (r6.equals("m4a") == false) goto L310;
        r3 = 8;
        goto L207
    L310:
        r3 = -1;
        goto L207
    L176:
        if (r6.equals("jpg") == false) goto L311;
        r3 = 7;
        goto L207
    L311:
        r3 = -1;
        goto L207
    L180:
        if (r6.equals("ico") == false) goto L312;
        r3 = 6;
        goto L207
    L312:
        r3 = -1;
        goto L207
    L184:
        if (r6.equals("htm") == false) goto L313;
        r3 = 5;
        goto L207
    L313:
        r3 = -1;
        goto L207
    L188:
        if (r6.equals("gif") == false) goto L314;
        r3 = 4;
        goto L207
    L314:
        r3 = -1;
        goto L207
    L192:
        if (r6.equals("css") == false) goto L315;
        r3 = 3;
        goto L207
    L315:
        r3 = -1;
        goto L207
    L196:
        if (r6.equals("bmp") == false) goto L316;
        r3 = 2;
        goto L207
    L316:
        r3 = -1;
        goto L207
    L200:
        if (r6.equals("js") == false) goto L317;
        r3 = 1;
        goto L207
    L317:
        r3 = -1;
        goto L207
    L204:
        if (r6.equals("gz") == false) goto L318;
        r3 = 0;
        goto L207
    L318:
        r3 = -1;
        goto L207
    }
}
