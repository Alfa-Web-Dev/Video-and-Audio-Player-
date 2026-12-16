package io.ktor.http;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0003\b\u0093\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0018\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u001e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rR\u001a\u0010!\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010\rR\u001a\u0010$\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\rR\u001a\u0010&\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001a\u0010(\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u001a\u0010*\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\u000b\u001a\u0004\b\u0019\u0010\rR\u001a\u0010,\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\u000b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010/\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\u000b\u001a\u0004\b.\u0010\rR\u001a\u00102\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b0\u0010\u000b\u001a\u0004\b1\u0010\rR\u001a\u00104\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010\u000b\u001a\u0004\b\u001f\u0010\rR\u001a\u00107\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b5\u0010\u000b\u001a\u0004\b6\u0010\rR\u001a\u0010:\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b8\u0010\u000b\u001a\u0004\b9\u0010\rR\u001a\u0010<\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010\u000b\u001a\u0004\b\"\u0010\rR\u001a\u0010>\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b=\u0010\u000b\u001a\u0004\b%\u0010\rR\u001a\u0010A\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b?\u0010\u000b\u001a\u0004\b@\u0010\rR\u001a\u0010D\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bB\u0010\u000b\u001a\u0004\bC\u0010\rR\u001a\u0010G\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010\u000b\u001a\u0004\bF\u0010\rR\u001a\u0010J\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bH\u0010\u000b\u001a\u0004\bI\u0010\rR\u001a\u0010M\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bK\u0010\u000b\u001a\u0004\bL\u0010\rR\u001a\u0010O\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bN\u0010\u000b\u001a\u0004\b'\u0010\rR\u001a\u0010R\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bP\u0010\u000b\u001a\u0004\bQ\u0010\rR\u001a\u0010T\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bS\u0010\u000b\u001a\u0004\b)\u0010\rR\u001a\u0010W\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bU\u0010\u000b\u001a\u0004\bV\u0010\rR\u001a\u0010Z\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bX\u0010\u000b\u001a\u0004\bY\u0010\rR\u001a\u0010]\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b[\u0010\u000b\u001a\u0004\b\\\u0010\rR\u001a\u0010`\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b^\u0010\u000b\u001a\u0004\b_\u0010\rR\u001a\u0010c\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\ba\u0010\u000b\u001a\u0004\bb\u0010\rR\u001a\u0010f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bd\u0010\u000b\u001a\u0004\be\u0010\rR\u001a\u0010h\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bg\u0010\u000b\u001a\u0004\b+\u0010\rR\u001a\u0010j\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bi\u0010\u000b\u001a\u0004\b-\u0010\rR\u001a\u0010m\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bk\u0010\u000b\u001a\u0004\bl\u0010\rR\u001a\u0010p\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bn\u0010\u000b\u001a\u0004\bo\u0010\rR\u001a\u0010s\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bq\u0010\u000b\u001a\u0004\br\u0010\rR\u001a\u0010u\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bt\u0010\u000b\u001a\u0004\b0\u0010\rR\u001a\u0010w\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bv\u0010\u000b\u001a\u0004\b3\u0010\rR\u001a\u0010z\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bx\u0010\u000b\u001a\u0004\by\u0010\rR\u001a\u0010}\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b{\u0010\u000b\u001a\u0004\b|\u0010\rR\u001b\u0010\u0080\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b~\u0010\u000b\u001a\u0004\b\u007f\u0010\rR\u001d\u0010\u0083\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u000b\u001a\u0005\b\u0082\u0001\u0010\rR\u001d\u0010\u0086\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u000b\u001a\u0005\b\u0085\u0001\u0010\rR\u001d\u0010\u0089\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u000b\u001a\u0005\b\u0088\u0001\u0010\rR\u001d\u0010\u008c\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u000b\u001a\u0005\b\u008b\u0001\u0010\rR\u001d\u0010\u008f\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u000b\u001a\u0005\b\u008e\u0001\u0010\rR\u001d\u0010\u0092\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u000b\u001a\u0005\b\u0091\u0001\u0010\rR\u001d\u0010\u0095\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u000b\u001a\u0005\b\u0094\u0001\u0010\rR\u001d\u0010\u0098\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u000b\u001a\u0005\b\u0097\u0001\u0010\rR\u001d\u0010\u009b\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u000b\u001a\u0005\b\u009a\u0001\u0010\rR\u001d\u0010\u009e\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u000b\u001a\u0005\b\u009d\u0001\u0010\rR\u001d\u0010¡\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u000b\u001a\u0005\b \u0001\u0010\rR\u001d\u0010¤\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u000b\u001a\u0005\b£\u0001\u0010\rR\u001d\u0010§\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¥\u0001\u0010\u000b\u001a\u0005\b¦\u0001\u0010\rR\u001d\u0010ª\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¨\u0001\u0010\u000b\u001a\u0005\b©\u0001\u0010\rR\u001d\u0010\u00ad\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b«\u0001\u0010\u000b\u001a\u0005\b¬\u0001\u0010\rR\u001c\u0010¯\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b®\u0001\u0010\u000b\u001a\u0004\b5\u0010\rR\u001d\u0010²\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b°\u0001\u0010\u000b\u001a\u0005\b±\u0001\u0010\rR\u001d\u0010µ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b³\u0001\u0010\u000b\u001a\u0005\b´\u0001\u0010\rR\u001d\u0010¸\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¶\u0001\u0010\u000b\u001a\u0005\b·\u0001\u0010\rR\u001c\u0010º\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b¹\u0001\u0010\u000b\u001a\u0004\b8\u0010\rR\u001c\u0010¼\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b»\u0001\u0010\u000b\u001a\u0004\b;\u0010\rR\u001d\u0010¿\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b½\u0001\u0010\u000b\u001a\u0005\b¾\u0001\u0010\rR\u001c\u0010Á\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÀ\u0001\u0010\u000b\u001a\u0004\b=\u0010\rR\u001d\u0010Ä\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÂ\u0001\u0010\u000b\u001a\u0005\bÃ\u0001\u0010\rR\u001c\u0010Æ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÅ\u0001\u0010\u000b\u001a\u0004\b?\u0010\rR\u001d\u0010É\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÇ\u0001\u0010\u000b\u001a\u0005\bÈ\u0001\u0010\rR\u001d\u0010Ì\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÊ\u0001\u0010\u000b\u001a\u0005\bË\u0001\u0010\rR\u001d\u0010Ï\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÍ\u0001\u0010\u000b\u001a\u0005\bÎ\u0001\u0010\rR\u001d\u0010Ò\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÐ\u0001\u0010\u000b\u001a\u0005\bÑ\u0001\u0010\rR\u001d\u0010Õ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÓ\u0001\u0010\u000b\u001a\u0005\bÔ\u0001\u0010\rR\u001c\u0010×\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÖ\u0001\u0010\u000b\u001a\u0004\bB\u0010\rR\u001c\u0010Ù\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bØ\u0001\u0010\u000b\u001a\u0004\bH\u0010\rR\u001c\u0010Û\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÚ\u0001\u0010\u000b\u001a\u0004\bK\u0010\rR\u001c\u0010Ý\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÜ\u0001\u0010\u000b\u001a\u0004\bN\u0010\rR\u001d\u0010à\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÞ\u0001\u0010\u000b\u001a\u0005\bß\u0001\u0010\rR\u001d\u0010ã\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bá\u0001\u0010\u000b\u001a\u0005\bâ\u0001\u0010\rR\u001d\u0010æ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bä\u0001\u0010\u000b\u001a\u0005\bå\u0001\u0010\rR\u001d\u0010é\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bç\u0001\u0010\u000b\u001a\u0005\bè\u0001\u0010\rR\u001d\u0010ì\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bê\u0001\u0010\u000b\u001a\u0005\bë\u0001\u0010\rR\u001d\u0010ï\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bí\u0001\u0010\u000b\u001a\u0005\bî\u0001\u0010\rR\u001d\u0010ò\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bð\u0001\u0010\u000b\u001a\u0005\bñ\u0001\u0010\rR\u001d\u0010õ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bó\u0001\u0010\u000b\u001a\u0005\bô\u0001\u0010\rR\u001d\u0010ø\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bö\u0001\u0010\u000b\u001a\u0005\b÷\u0001\u0010\rR\u001d\u0010û\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bù\u0001\u0010\u000b\u001a\u0005\bú\u0001\u0010\rR\u001d\u0010þ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bü\u0001\u0010\u000b\u001a\u0005\bý\u0001\u0010\rR\u001d\u0010\u0081\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÿ\u0001\u0010\u000b\u001a\u0005\b\u0080\u0002\u0010\rR\u001d\u0010\u0084\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0082\u0002\u0010\u000b\u001a\u0005\b\u0083\u0002\u0010\rR\u001d\u0010\u0087\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0085\u0002\u0010\u000b\u001a\u0005\b\u0086\u0002\u0010\rR\u001d\u0010\u008a\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0088\u0002\u0010\u000b\u001a\u0005\b\u0089\u0002\u0010\rR\u001d\u0010\u008d\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008b\u0002\u0010\u000b\u001a\u0005\b\u008c\u0002\u0010\rR\u001d\u0010\u0090\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008e\u0002\u0010\u000b\u001a\u0005\b\u008f\u0002\u0010\rR\u001d\u0010\u0093\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0091\u0002\u0010\u000b\u001a\u0005\b\u0092\u0002\u0010\rR\u001d\u0010\u0096\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0094\u0002\u0010\u000b\u001a\u0005\b\u0095\u0002\u0010\rR\u001d\u0010\u0099\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0097\u0002\u0010\u000b\u001a\u0005\b\u0098\u0002\u0010\rR\u001e\u0010\u009d\u0002\u001a\t\u0012\u0004\u0012\u00020\u00040\u009a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R\"\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u00020\u00040\u009e\u00028\u0006¢\u0006\u000f\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0005\bE\u0010¡\u0002¨\u0006£\u0002"}, d2 = {"Lio/ktor/http/HttpHeaders;", "", "<init>", "()V", "", "name", "", "a", "(Ljava/lang/String;)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Accept", "d", "AcceptCharset", "getAcceptEncoding", "AcceptEncoding", "e", "getAcceptLanguage", "AcceptLanguage", "f", "getAcceptRanges", "AcceptRanges", "g", "getAge", "Age", CmcdData.STREAMING_FORMAT_HLS, "getAllow", "Allow", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getALPN", "ALPN", "j", "getAuthenticationInfo", "AuthenticationInfo", CampaignEx.JSON_KEY_AD_K, "Authorization", CmcdData.STREAM_TYPE_LIVE, "CacheControl", CmcdData.OBJECT_TYPE_MANIFEST, "Connection", "n", "ContentDisposition", "o", "getContentEncoding", "ContentEncoding", "p", "getContentLanguage", "ContentLanguage", CampaignEx.JSON_KEY_AD_Q, "ContentLength", "r", "getContentLocation", "ContentLocation", CmcdData.STREAMING_FORMAT_SS, "getContentRange", "ContentRange", "t", "ContentType", "u", "Cookie", "v", "getDASL", "DASL", "w", "getDate", "Date", "x", "getDAV", "DAV", "y", "getDepth", "Depth", "z", "getDestination", "Destination", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "ETag", "B", "getExpect", "Expect", "C", "Expires", "D", "getFrom", "From", ExifInterface.LONGITUDE_EAST, "getForwarded", "Forwarded", "F", "getHost", "Host", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getHTTP2Settings", "HTTP2Settings", "H", "getIf", "If", "I", "getIfMatch", "IfMatch", "J", "IfModifiedSince", "K", "IfNoneMatch", "L", "getIfRange", "IfRange", "M", "getIfScheduleTagMatch", "IfScheduleTagMatch", "N", "getIfUnmodifiedSince", "IfUnmodifiedSince", "O", "LastModified", "P", "Location", "Q", "getLockToken", "LockToken", "R", "getLink", "Link", ExifInterface.LATITUDE_SOUTH, "getMaxForwards", "MaxForwards", "T", "getMIMEVersion", "MIMEVersion", "U", "getOrderingType", "OrderingType", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "getOrigin", "Origin", ExifInterface.LONGITUDE_WEST, "getOverwrite", "Overwrite", "X", "getPosition", DataTypes.OBJ_POSITION, "Y", "getPragma", "Pragma", "Z", "getPrefer", "Prefer", "a0", "getPreferenceApplied", "PreferenceApplied", "b0", "getProxyAuthenticate", "ProxyAuthenticate", "c0", "getProxyAuthenticationInfo", "ProxyAuthenticationInfo", "d0", "getProxyAuthorization", "ProxyAuthorization", "e0", "getPublicKeyPins", "PublicKeyPins", "f0", "getPublicKeyPinsReportOnly", "PublicKeyPinsReportOnly", "g0", "getRange", "Range", "h0", "getReferrer", "Referrer", "i0", "RetryAfter", "j0", "getScheduleReply", "ScheduleReply", "k0", "getScheduleTag", "ScheduleTag", "l0", "getSecWebSocketAccept", "SecWebSocketAccept", "m0", "SecWebSocketExtensions", "n0", "SecWebSocketKey", "o0", "getSecWebSocketProtocol", "SecWebSocketProtocol", "p0", "SecWebSocketVersion", "q0", "getServer", "Server", "r0", "SetCookie", "s0", "getSLUG", "SLUG", "t0", "getStrictTransportSecurity", "StrictTransportSecurity", "u0", "getTE", "TE", "v0", "getTimeout", "Timeout", "w0", "getTrailer", "Trailer", "x0", "TransferEncoding", "y0", "Upgrade", "z0", "UserAgent", "A0", "Vary", "B0", "getVia", "Via", "C0", "getWarning", "Warning", "D0", "getWWWAuthenticate", "WWWAuthenticate", "E0", "getAccessControlAllowOrigin", "AccessControlAllowOrigin", "F0", "getAccessControlAllowMethods", "AccessControlAllowMethods", "G0", "getAccessControlAllowCredentials", "AccessControlAllowCredentials", "H0", "getAccessControlAllowHeaders", "AccessControlAllowHeaders", "I0", "getAccessControlRequestMethod", "AccessControlRequestMethod", "J0", "getAccessControlRequestHeaders", "AccessControlRequestHeaders", "K0", "getAccessControlExposeHeaders", "AccessControlExposeHeaders", "L0", "getAccessControlMaxAge", "AccessControlMaxAge", "M0", "getXHttpMethodOverride", "XHttpMethodOverride", "N0", "getXForwardedHost", "XForwardedHost", "O0", "getXForwardedServer", "XForwardedServer", "P0", "getXForwardedProto", "XForwardedProto", "Q0", "getXForwardedFor", "XForwardedFor", "R0", "getXForwardedPort", "XForwardedPort", "S0", "getXRequestId", "XRequestId", "T0", "getXCorrelationId", "XCorrelationId", "U0", "getXTotalCount", "XTotalCount", "", "V0", "[Ljava/lang/String;", "UnsafeHeadersArray", "", "W0", "Ljava/util/List;", "()Ljava/util/List;", "UnsafeHeadersList", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpHeaders {
    private static final String A = null;
    private static final String A0 = null;
    private static final String B = null;
    private static final String B0 = null;
    private static final String C = null;
    private static final String C0 = null;
    private static final String D = null;
    private static final String D0 = null;
    private static final String E = null;
    private static final String E0 = null;
    private static final String F = null;
    private static final String F0 = null;
    private static final String G = null;
    private static final String G0 = null;
    private static final String H = null;
    private static final String H0 = null;
    private static final String I = null;
    private static final String I0 = null;
    private static final String J = null;
    private static final String J0 = null;
    private static final String K = null;
    private static final String K0 = null;
    private static final String L = null;
    private static final String L0 = null;
    private static final String M = null;
    private static final String M0 = null;
    private static final String N = null;
    private static final String N0 = null;
    private static final String O = null;
    private static final String O0 = null;
    private static final String P = null;
    private static final String P0 = null;
    private static final String Q = null;
    private static final String Q0 = null;
    private static final String R = null;
    private static final String R0 = null;
    private static final String S = null;
    private static final String S0 = null;
    private static final String T = null;
    private static final String T0 = null;
    private static final String U = null;
    private static final String U0 = null;
    private static final String V = null;
    private static final String[] V0 = null;
    private static final String W = null;
    private static final List W0 = null;
    private static final String X = null;
    private static final String Y = null;
    private static final String Z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HttpHeaders f83520a = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f83521a0 = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f83522b = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f83523b0 = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f83524c = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f83525c0 = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f83526d = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f83527d0 = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f83528e = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f83529e0 = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f83530f = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f83531f0 = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f83532g = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f83533g0 = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f83534h = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f83535h0 = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f83536i = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f83537i0 = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f83538j = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f83539j0 = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f83540k = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f83541k0 = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f83542l = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f83543l0 = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f83544m = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f83545m0 = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f83546n = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final String f83547n0 = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f83548o = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final String f83549o0 = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f83550p = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f83551p0 = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f83552q = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final String f83553q0 = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f83554r = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final String f83555r0 = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f83556s = null;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f83557s0 = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f83558t = null;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final String f83559t0 = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f83560u = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final String f83561u0 = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f83562v = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final String f83563v0 = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f83564w = null;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final String f83565w0 = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f83566x = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f83567x0 = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f83568y = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String f83569y0 = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f83570z = null;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final String f83571z0 = null;

    static {
        f83520a = new HttpHeaders();
        f83522b = "Accept";
        f83524c = "Accept-Charset";
        f83526d = "Accept-Encoding";
        f83528e = "Accept-Language";
        f83530f = "Accept-Ranges";
        f83532g = "Age";
        f83534h = "Allow";
        f83536i = "ALPN";
        f83538j = "Authentication-Info";
        f83540k = "Authorization";
        f83542l = "Cache-Control";
        f83544m = "Connection";
        f83546n = "Content-Disposition";
        f83548o = "Content-Encoding";
        f83550p = "Content-Language";
        f83552q = "Content-Length";
        f83554r = "Content-Location";
        f83556s = "Content-Range";
        f83558t = "Content-Type";
        f83560u = "Cookie";
        f83562v = "DASL";
        f83564w = "Date";
        f83566x = "DAV";
        f83568y = "Depth";
        f83570z = "Destination";
        A = "ETag";
        B = "Expect";
        C = "Expires";
        D = "From";
        E = "Forwarded";
        F = "Host";
        G = "HTTP2-Settings";
        H = "If";
        I = "If-Match";
        J = "If-Modified-Since";
        K = "If-None-Match";
        L = "If-Range";
        M = "If-Schedule-Tag-Match";
        N = "If-Unmodified-Since";
        O = "Last-Modified";
        P = "Location";
        Q = "Lock-Token";
        R = "Link";
        S = "Max-Forwards";
        T = "MIME-Version";
        U = "Ordering-Type";
        V = "Origin";
        W = "Overwrite";
        X = DataTypes.OBJ_POSITION;
        Y = "Pragma";
        Z = "Prefer";
        f83521a0 = "Preference-Applied";
        f83523b0 = "Proxy-Authenticate";
        f83525c0 = "Proxy-Authentication-Info";
        f83527d0 = "Proxy-Authorization";
        f83529e0 = "Public-Key-Pins";
        f83531f0 = "Public-Key-Pins-Report-Only";
        f83533g0 = "Range";
        f83535h0 = "Referer";
        f83537i0 = "Retry-After";
        f83539j0 = "Schedule-Reply";
        f83541k0 = "Schedule-Tag";
        f83543l0 = "Sec-WebSocket-Accept";
        f83545m0 = "Sec-WebSocket-Extensions";
        f83547n0 = "Sec-WebSocket-Key";
        f83549o0 = "Sec-WebSocket-Protocol";
        f83551p0 = "Sec-WebSocket-Version";
        f83553q0 = "Server";
        f83555r0 = "Set-Cookie";
        f83557s0 = "SLUG";
        f83559t0 = "Strict-Transport-Security";
        f83561u0 = "TE";
        f83563v0 = "Timeout";
        f83565w0 = "Trailer";
        f83567x0 = "Transfer-Encoding";
        f83569y0 = "Upgrade";
        f83571z0 = "User-Agent";
        A0 = "Vary";
        B0 = "Via";
        C0 = "Warning";
        D0 = "WWW-Authenticate";
        E0 = "Access-Control-Allow-Origin";
        F0 = "Access-Control-Allow-Methods";
        G0 = "Access-Control-Allow-Credentials";
        H0 = "Access-Control-Allow-Headers";
        I0 = "Access-Control-Request-Method";
        J0 = "Access-Control-Request-Headers";
        K0 = "Access-Control-Expose-Headers";
        L0 = "Access-Control-Max-Age";
        M0 = "X-Http-Method-Override";
        N0 = "X-Forwarded-Host";
        O0 = "X-Forwarded-Server";
        P0 = "X-Forwarded-Proto";
        Q0 = "X-Forwarded-For";
        R0 = "X-Forwarded-Port";
        S0 = "X-Request-ID";
        T0 = "X-Correlation-ID";
        U0 = "X-Total-Count";
        String[] r3 = {"Content-Length", "Content-Type", "Transfer-Encoding", "Upgrade"};
        V0 = r3;
        W0 = ArraysKt.h(r3);
    }

    private HttpHeaders() {
    }

    public final String A() {
        return A0;
    }

    public final void a(String r6) {
        Intrinsics.h(r6, "name");
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= r6.length()) goto L12;
        char r5 = r6.charAt(r3);
        int r7 = r4 + 1;
        if (Intrinsics.j(r5, 32) <= 0) goto L11;
        if (HttpHeadersKt.a(r5) == true) goto L11;
        r3 = r3 + 1;
        r4 = r7;
    L11:
        throw new IllegalHeaderNameException(r6, r4);
    }

    public final void b(String r7) {
        Intrinsics.h(r7, "value");
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= r7.length()) goto L16;
        char r5 = r7.charAt(r3);
        int r6 = r4 + 1;
        if (r5 == ' ') goto L15;
        if (r5 == '\t') goto L15;
        if (Intrinsics.j(r5, 32) >= 0) goto L15;
        throw new IllegalHeaderValueException(r7, r4);
    L15:
        r3 = r3 + 1;
        r4 = r6;
        goto L4
    }

    public final String c() {
        return f83522b;
    }

    public final String d() {
        return f83524c;
    }

    public final String e() {
        return f83540k;
    }

    public final String f() {
        return f83542l;
    }

    public final String g() {
        return f83544m;
    }

    public final String h() {
        return f83546n;
    }

    public final String i() {
        return f83552q;
    }

    public final String j() {
        return f83558t;
    }

    public final String k() {
        return f83560u;
    }

    public final String l() {
        return A;
    }

    public final String m() {
        return C;
    }

    public final String n() {
        return J;
    }

    public final String o() {
        return K;
    }

    public final String p() {
        return O;
    }

    public final String q() {
        return P;
    }

    public final String r() {
        return f83537i0;
    }

    public final String s() {
        return f83545m0;
    }

    public final String t() {
        return f83547n0;
    }

    public final String u() {
        return f83551p0;
    }

    public final String v() {
        return f83555r0;
    }

    public final String w() {
        return f83567x0;
    }

    public final List x() {
        return W0;
    }

    public final String y() {
        return f83569y0;
    }

    public final String z() {
        return f83571z0;
    }
}
