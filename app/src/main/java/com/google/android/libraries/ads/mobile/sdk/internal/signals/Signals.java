package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import ads_mobile_sdk.wr3;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentAdConfig;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentCommonConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.b;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 Ý\u00012\u00020\u0001:\u0002î\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u000fR\u0016\u0010!\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010\tR\u0018\u0010$\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b)\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b*\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0016\u0010-\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0018\u0010.\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010%R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b2\u0010\fR\u0016\u00103\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b3\u0010\fR\u0018\u00104\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b4\u0010\u0004R\u0018\u00105\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b5\u0010\u0004R\u001e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b<\u0010\u0004R\u0016\u0010=\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b=\u0010\u0018R\u0018\u0010>\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b>\u0010\u0004R\u0018\u0010?\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b?\u0010\u0004R\u0016\u0010@\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b@\u0010\u0004R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\tR \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020C0B8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010;R\u0018\u0010E\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bE\u0010\u000fR$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010\tR\u0014\u0010H\u001a\u00020G8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bM\u0010\u0018R\u0016\u0010N\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bN\u0010\fR\u0016\u0010O\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bO\u0010\fR\u0016\u0010P\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bP\u0010\u0018R\u0018\u0010Q\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bQ\u0010%R\u0018\u0010R\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bR\u0010%R\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bV\u0010\u0018R\u0016\u0010W\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bW\u0010\u0018R\u0016\u0010X\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bX\u0010\u0015R\u0016\u0010Y\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bY\u0010\fR\u0014\u0010[\u001a\u00020Z8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b]\u0010\"R\u0018\u0010^\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b^\u0010\u0004R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bb\u0010\u0004R\u0018\u0010c\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bc\u00101R\u0016\u0010e\u001a\u00020d8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bg\u0010\u0004R\u0018\u0010h\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bh\u0010\u0004R\u0018\u0010i\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bi\u0010\u000fR\u0016\u0010j\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bj\u0010\u0018R\u0016\u0010k\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bk\u0010\u0018R\u0018\u0010l\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bl\u0010\u0004R\u0018\u0010m\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bm\u0010%R\u0018\u0010n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bn\u0010\u0004R\u0018\u0010o\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bo\u0010\u0004R\u0018\u0010p\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bp\u0010\u0004R\u0016\u0010q\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bq\u0010\u0004R\u0018\u0010r\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\br\u0010%R\u0018\u0010s\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bs\u0010\u0004R\u0018\u0010t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bt\u0010\u0004R\u0018\u0010u\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bu\u0010\u0004R\u0018\u0010v\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bv\u0010\u0004R\u0018\u0010w\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bw\u0010\u0004R*\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010x8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\bz\u0010|\"\u0004\b}\u0010~R\u001a\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0004R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0004R\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0004R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0004R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u0004R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0004R\u0018\u0010\u0086\u0001\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0004R\u0016\u0010\u0087\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\fR\u0018\u0010\u0088\u0001\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\fR\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0004R\u001a\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010%R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0004R\u0018\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u008f\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u000fR\u001a\u0010\u0090\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\u000fR\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\u0004R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\u0004R\u001a\u0010\u0093\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\u000fR\u0018\u0010\u0094\u0001\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\fR\u0018\u0010\u0095\u0001\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\fR\u001a\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\u0004R\u001a\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010\u0004R&\u0010\u0098\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u00078\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\tR\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\u0004R\u001a\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\u0004R\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\u0004R\u001a\u0010\u009c\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010\u000fR\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010%R\u001a\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\u0004R\u001a\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010\u0004R\u001a\u0010 \u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010%R\u001a\u0010¡\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010%R\u001a\u0010¢\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010%R\u001a\u0010£\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b£\u0001\u0010\u0004R\u001a\u0010¤\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010\u000fR\u001a\u0010¥\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¥\u0001\u0010\u0004R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010©\u0001\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010fR\u001a\u0010ª\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010%R \u0010«\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010x8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010{R \u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010x8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u0010{R\u001a\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010\u000fR\u001a\u0010®\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b®\u0001\u0010\u0004R\u001a\u0010¯\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010\u000fR\u001a\u0010°\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b°\u0001\u0010\u000fR\u001a\u0010±\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010%R\u001a\u0010²\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010\u000fR\u001c\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010¶\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¶\u0001\u0010\u000fR\u001a\u0010·\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010%R\u001a\u0010¸\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u0010%R\u001a\u0010¹\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010\u000fR\u001a\u0010º\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010\u000fR\u001a\u0010»\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b»\u0001\u0010\u000fR\u001a\u0010¼\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¼\u0001\u0010\u000fR\u001a\u0010½\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b½\u0001\u0010%R\u001a\u0010¾\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u0010\u0004R\u001a\u0010¿\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b¿\u0001\u0010\u0004R\u001a\u0010À\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÀ\u0001\u0010\u000fR\u001a\u0010Á\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÁ\u0001\u0010\u0004R\u001a\u0010Â\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÂ\u0001\u0010\u0004R\u001a\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÃ\u0001\u0010\u0004R\u001a\u0010Ä\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÄ\u0001\u0010\u000fR\u001a\u0010Å\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÅ\u0001\u0010%R\u001a\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÆ\u0001\u0010%R&\u0010Ç\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÇ\u0001\u0010;R\u001a\u0010È\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÈ\u0001\u0010\u000fR\u001a\u0010É\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÉ\u0001\u0010%R\u001a\u0010Ê\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÊ\u0001\u00101R\u001a\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bË\u0001\u0010\u0004R\u001a\u0010Ì\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÌ\u0001\u0010\u000fR\u001a\u0010Í\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÍ\u0001\u0010%R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R&\u0010Ñ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÑ\u0001\u0010;R\u001a\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bÒ\u0001\u0010%R\u001c\u0010Ô\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R+\u0010Ù\u0001\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R)\u0010ß\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bß\u0001\u0010%\u001a\u0006\bß\u0001\u0010à\u0001\"\u0005\b}\u0010á\u0001R*\u0010â\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\bâ\u0001\u0010\u000f\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bÝ\u0001\u0010ä\u0001R\u001a\u0010å\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bå\u0001\u0010\u000fR\u001a\u0010æ\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bæ\u0001\u0010%R\u001a\u0010ç\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bç\u0001\u0010%R\u001a\u0010è\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bè\u0001\u0010%R\u001a\u0010é\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bé\u0001\u0010\u000fR\u001a\u0010ê\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bê\u0001\u0010\u000fR\u001a\u0010ë\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bë\u0001\u0010\u0004R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ú\u0001R\u001a\u0010í\u0001\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bí\u0001\u0010%¨\u0006ï\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/Signals;", "", "", "adIdPermission", "Ljava/lang/String;", "Ljava/util/ArrayList;", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AdSizeBundle;", "Lkotlin/collections/ArrayList;", "adSizeArray", "Ljava/util/ArrayList;", "", "isGreaterThanMaxAllowedBannerSize", "Z", "responsiveAutoFormat", "adaptiveSlot", "Ljava/lang/Boolean;", IjkMediaMeta.IJKM_KEY_FORMAT, "fluidType", "multipleAdSizeString", "", "screenDensity", "F", "", "screenWidth", "I", "screenHeight", "screenWidthDip", "screenHeightDip", "orientation", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "isRewarded", "isRewardedInterstitial", "", "requestTimeMilliseconds", "J", "keywords", "safeAreaMarginLeftDip", "Ljava/lang/Integer;", "safeAreaMarginTopDip", "safeAreaMarginRightDip", "safeAreaMarginBottomDip", "roundedCornerTopLeftDip", "roundedCornerTopRightDip", "roundedCornerBottomLeftDip", "roundedCornerBottomRightDip", "tagForChildDirectedTreatment", "tagForAgeTreatment", "Lcom/google/gson/JsonObject;", "csrbEcoData", "Lcom/google/gson/JsonObject;", "isTestRequest", "manualImpressionsEnabled", "publisherProvidedId", "contentUrl", "", "neighboringContentUrls", "Ljava/util/Set;", "", "customTargeting", "Ljava/util/Map;", "requestAgent", "tagForUnderAgeOfConsent", "maxAdContentRating", "adResponseEncryptionKey", "adShieldSignal", "adTypes", "", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AdapterVersionData;", "adapterVersionData", "appSwitched", "grantedPermissions", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/PersonallyIdentifiableInformation;", "personallyIdentifiableInformation", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/PersonallyIdentifiableInformation;", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/QualitySignals;", "qualitySignals", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/QualitySignals;", "audioMode", "isMusicActive", "isSpeakerPhoneOn", "musicVolume", "minMusicVolume", "maxMusicVolume", "", "musicVolumePercent", "Ljava/lang/Double;", "ringerMode", "ringerVolume", "appVolume", "isAppMuted", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/DeviceSignals;", "deviceSignals", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/DeviceSignals;", "timeSinceCldUpdate", "adUnitRequestSignals", "Lcom/google/gson/JsonArray;", "adUnitRequestSignalsObject", "Lcom/google/gson/JsonArray;", "commonCldSignals", "commonCldSignalsObject", "Landroid/os/Bundle;", "sharedPreferenceSignals", "Landroid/os/Bundle;", "creativeToken", "debugSignalsEnabled", "shouldCollectAdResponseLogs", "testMode", "linkedDevice", "inspectorExtras", "requestServerData", "omidVersion", "clientOmidVersion", "omidPartnerName", "packageName", "versionCode", "appName", "versionName", "displayLabel", "requestId", "realTimeBiddingSignals", "", "Lads_mobile_sdk/pd3;", "a", "Ljava/util/List;", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "realTimeBiddingSignalsObject", "gmpAppId", "appInstanceId", "adEventId", "appIdOrigin", "appWebPropertyCode", "applicationCode", "afmaVersion", "isNonagon", "isDecagon", "additionalCapabilities", "targetApi", "granularVersion", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/SdkEnvironment;", "sdkEnvironment", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/SdkEnvironment;", "canOpenGeo", "canOpenHttp", "countryCode", "deviceCountryCode", "isEmulator", "isLatchskyDevice", "areVideoCapsSupported", "languageCode", "clientLanguageCode", "languageCodeList", "deviceLanguageCode", "marketVersion", "submodel", "isBattlestarDevice", "buildApiLevel", "osVersion", "carrierCode", "networkTypeCoarse", "networkTypeFine", "phoneType", "experimentIds", "transparentBackgroundSupported", "sessionId", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AdUnitQualitySignals;", "adUnitQualitySignals", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AdUnitQualitySignals;", "googleExtrasBundle", "nativeVersion", "nativeTemplates", "nativeCustomTemplates", "enableNativeMediaOrientation", "nativeMediaOrientation", "customMuteThisAdRequested", "customClickGestureEnabled", "customClickGestureDirection", "customClickGestureAllowTaps", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/VideoOptionsSignal;", "videoOptionsSignal", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/VideoOptionsSignal;", "isImageLoadingDisabled", "adChoicesPlacement", "numberOfRegisteredWebViews", "isBannerRefreshRequest", "isIconAdRequest", "isPictureInPictureAdRequest", "isSqueezebackAdRequest", "iconAdPlacement", "excludedAppIds", "correlator", "usesMediaView", "installerPackage", "initiatorPackage", "signalType", "isScarRequest", "publisherPrivacyPersonalizationState", "isHsdpSupported", "preProcessedSignals", "isPrefetchRequest", "displayCount", "localSignals", "holdingHand", "isDeviceHeld", "phoneOrientation", "Lcom/google/android/libraries/ads/mobile/sdk/internal/common/ParentAdConfig;", "parentAdConfig", "Lcom/google/android/libraries/ads/mobile/sdk/internal/common/ParentAdConfig;", "inMemorySdkCoreData", "numberOfAdsRequested", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/ClientRequestBuildingData;", "clientRequestBuildingData", "Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/ClientRequestBuildingData;", "Lcom/google/android/libraries/ads/mobile/sdk/internal/common/ParentCommonConfig;", "parentCommonConfig", "Lcom/google/android/libraries/ads/mobile/sdk/internal/common/ParentCommonConfig;", "timeSinceSdkInitMs", "Ljava/lang/Long;", "getTimeSinceSdkInitMs", "()Ljava/lang/Long;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Long;)V", "isS2SRecursiveRequest", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "isAdapterInitConfigSet", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "isSwipeableInterstitial", "maxScreenHoldDurationSeconds", "maxSlotWidth", "maxSlotHeight", "persistentCacheRequest", "crossProcessRequest", "clientEoid", "clientEoidTimestampInMs", "jsRuntime", "ads_mobile_sdk/wr3", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class Signals {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wr3 f33866b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f33867a;

    @SerializedName("preferred_ad_choices_position")
    @JvmField
    @Nullable
    public Integer adChoicesPlacement;

    @SerializedName("fbs_aeid")
    @JvmField
    @Nullable
    public String adEventId;

    @SerializedName("adid_p")
    @JvmField
    @NotNull
    public String adIdPermission;

    @SerializedName("arek")
    @JvmField
    @Nullable
    public String adResponseEncryptionKey;

    @SerializedName("ms")
    @JvmField
    @NotNull
    public String adShieldSignal;

    @SerializedName("valid_ad_sizes")
    @JvmField
    @NotNull
    public final ArrayList<AdSizeBundle> adSizeArray;

    @SerializedName("ad_types")
    @JvmField
    @NotNull
    public final ArrayList<String> adTypes;

    @SerializedName("slotname")
    @JvmField
    @Nullable
    public String adUnitId;

    @SerializedName("ad_unit_quality_signals")
    @JvmField
    @Nullable
    public AdUnitQualitySignals adUnitQualitySignals;

    @SerializedName("fwd_cld")
    @JvmField
    @Nullable
    public String adUnitRequestSignals;

    @SerializedName("fwd_cld_obj")
    @JvmField
    @Nullable
    public JsonArray adUnitRequestSignalsObject;

    @SerializedName("installed_adapter_data")
    @JvmField
    @NotNull
    public final Map<String, AdapterVersionData> adapterVersionData;

    @SerializedName("inline_adaptive_slot")
    @JvmField
    @Nullable
    public Boolean adaptiveSlot;

    @SerializedName("extra_caps")
    @JvmField
    @Nullable
    public String additionalCapabilities;

    @SerializedName("js")
    @JvmField
    @NotNull
    public String afmaVersion;

    @SerializedName("apm_id_origin")
    @JvmField
    @Nullable
    public String appIdOrigin;

    @SerializedName("fbs_aiid")
    @JvmField
    @Nullable
    public String appInstanceId;

    @SerializedName("an")
    @JvmField
    @Nullable
    public String appName;

    @SerializedName("app_switched")
    @JvmField
    @Nullable
    public Boolean appSwitched;

    @SerializedName("android_app_volume")
    @JvmField
    public float appVolume;

    @SerializedName("app_wp_code")
    @JvmField
    @Nullable
    public String appWebPropertyCode;

    @SerializedName("app_code")
    @JvmField
    @Nullable
    public String applicationCode;

    @SerializedName("are_video_caps_supported")
    @JvmField
    public boolean areVideoCapsSupported;

    @SerializedName("am")
    @JvmField
    public int audioMode;

    @SerializedName("build_api_level")
    @JvmField
    @Nullable
    public Integer buildApiLevel;

    @SerializedName("cog")
    @JvmField
    @Nullable
    public Boolean canOpenGeo;

    @SerializedName("coh")
    @JvmField
    @Nullable
    public Boolean canOpenHttp;

    @SerializedName("carrier")
    @JvmField
    @Nullable
    public String carrierCode;

    @SerializedName("client_eoid")
    @JvmField
    @Nullable
    public String clientEoid;

    @SerializedName("client_eoid_timestamp")
    @JvmField
    @Nullable
    public Long clientEoidTimestampInMs;

    @SerializedName("client_hl")
    @JvmField
    @Nullable
    public String clientLanguageCode;

    @SerializedName("client_omid_v")
    @JvmField
    @Nullable
    public String clientOmidVersion;

    @SerializedName("csrb_output")
    @JvmField
    @Nullable
    public ClientRequestBuildingData clientRequestBuildingData;

    @SerializedName("fwd_common_cld")
    @JvmField
    @Nullable
    public String commonCldSignals;

    @SerializedName("fwd_common_cld_obj")
    @JvmField
    @Nullable
    public JsonObject commonCldSignalsObject;

    @SerializedName("url")
    @JvmField
    @Nullable
    public String contentUrl;

    @SerializedName("correlation_id")
    @JvmField
    @Nullable
    public String correlator;

    @SerializedName("gl")
    @JvmField
    @Nullable
    public String countryCode;

    @SerializedName("gct")
    @JvmField
    @Nullable
    public String creativeToken;

    @SerializedName("cpr")
    @JvmField
    @Nullable
    public Boolean crossProcessRequest;

    @SerializedName("eco")
    @JvmField
    @Nullable
    public JsonObject csrbEcoData;

    @SerializedName("sccg_tap")
    @JvmField
    @Nullable
    public Boolean customClickGestureAllowTaps;

    @SerializedName("sccg_dir")
    @JvmField
    @Nullable
    public Integer customClickGestureDirection;

    @SerializedName("ccg_on")
    @JvmField
    @Nullable
    public Boolean customClickGestureEnabled;

    @SerializedName("use_custom_mute")
    @JvmField
    @Nullable
    public Boolean customMuteThisAdRequested;

    @SerializedName("custom_targeting")
    @JvmField
    @Nullable
    public Map<String, String> customTargeting;

    @SerializedName(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)
    @JvmField
    @Nullable
    public String debugSignalsEnabled;

    @SerializedName("dgl")
    @JvmField
    @Nullable
    public String deviceCountryCode;

    @SerializedName("dlc")
    @JvmField
    @Nullable
    public String deviceLanguageCode;

    @SerializedName("device")
    @JvmField
    @NotNull
    public final DeviceSignals deviceSignals;

    @SerializedName("dspct")
    @JvmField
    @Nullable
    public Integer displayCount;

    @SerializedName(CmcdConfiguration.KEY_DEADLINE)
    @JvmField
    @Nullable
    public String displayLabel;

    @SerializedName("enable_native_media_orientation")
    @JvmField
    @Nullable
    public Boolean enableNativeMediaOrientation;

    @SerializedName("iconad_faids")
    @JvmField
    @Nullable
    public String excludedAppIds;

    @SerializedName("eid")
    @JvmField
    @Nullable
    public String experimentIds;

    @SerializedName("fluid")
    @JvmField
    @Nullable
    public String fluidType;

    @SerializedName(IjkMediaMeta.IJKM_KEY_FORMAT)
    @JvmField
    @Nullable
    public String format;

    @SerializedName("gmp_app_id")
    @JvmField
    @Nullable
    public String gmpAppId;

    @SerializedName("extras")
    @JvmField
    @Nullable
    public Bundle googleExtrasBundle;

    @SerializedName("android_permissions")
    @JvmField
    @NotNull
    public final ArrayList<String> grantedPermissions;

    @SerializedName("ev")
    @JvmField
    @Nullable
    public String granularVersion;

    @SerializedName("holding_hand")
    @JvmField
    @Nullable
    public String holdingHand;

    @SerializedName("iconad_placement")
    @JvmField
    @Nullable
    public Integer iconAdPlacement;

    @SerializedName("m_state")
    @JvmField
    @Nullable
    public Map<String, String> inMemorySdkCoreData;

    @SerializedName("ini_pn")
    @JvmField
    @Nullable
    public String initiatorPackage;

    @SerializedName("inspector_extras")
    @JvmField
    @Nullable
    public String inspectorExtras;

    @SerializedName("ins_pn")
    @JvmField
    @Nullable
    public String installerPackage;

    @SerializedName("ic")
    @Nullable
    private Boolean isAdapterInitConfigSet;

    @SerializedName("android_app_muted")
    @JvmField
    public boolean isAppMuted;

    @SerializedName("ibrr")
    @JvmField
    @Nullable
    public Boolean isBannerRefreshRequest;

    @SerializedName("is_bstar")
    @JvmField
    @Nullable
    public Boolean isBattlestarDevice;

    @SerializedName("is_decagon")
    @JvmField
    public boolean isDecagon;

    @SerializedName("idh")
    @JvmField
    @Nullable
    public Boolean isDeviceHeld;

    @SerializedName("simulator")
    @JvmField
    @Nullable
    public Boolean isEmulator;

    @SerializedName("is_greater_than_max_allowed_banner_size")
    @JvmField
    public boolean isGreaterThanMaxAllowedBannerSize;

    @SerializedName("lft")
    @JvmField
    @Nullable
    public Integer isHsdpSupported;

    @SerializedName("iconad")
    @JvmField
    @Nullable
    public Boolean isIconAdRequest;

    @SerializedName("disable_image_loading")
    @JvmField
    @Nullable
    public Boolean isImageLoadingDisabled;

    @SerializedName("is_latchsky")
    @JvmField
    public boolean isLatchskyDevice;

    @SerializedName("ma")
    @JvmField
    public boolean isMusicActive;

    @SerializedName("is_nonagon")
    @JvmField
    public final boolean isNonagon;

    @SerializedName("picture_in_picture")
    @JvmField
    @Nullable
    public Boolean isPictureInPictureAdRequest;

    @SerializedName("is_sdk_preload")
    @JvmField
    @Nullable
    public Boolean isPrefetchRequest;

    @SerializedName("rbv")
    @JvmField
    @Nullable
    public Boolean isRewarded;

    @SerializedName("rbi")
    @JvmField
    @Nullable
    public Boolean isRewardedInterstitial;

    @SerializedName("s2s_rr")
    @Nullable
    private Integer isS2SRecursiveRequest;

    @SerializedName("scar")
    @JvmField
    @Nullable
    public Boolean isScarRequest;

    @SerializedName("sp")
    @JvmField
    public boolean isSpeakerPhoneOn;

    @SerializedName("squeezeback")
    @JvmField
    @Nullable
    public Boolean isSqueezebackAdRequest;

    @SerializedName("isi")
    @JvmField
    @Nullable
    public Boolean isSwipeableInterstitial;

    @SerializedName("test_request")
    @JvmField
    public boolean isTestRequest;

    @SerializedName("jsrt")
    @JvmField
    @Nullable
    public Integer jsRuntime;

    @SerializedName("kw")
    @JvmField
    @Nullable
    public ArrayList<String> keywords;

    @SerializedName("hl")
    @JvmField
    @Nullable
    public String languageCode;

    @SerializedName("hl_list")
    @JvmField
    @NotNull
    public final ArrayList<String> languageCodeList;

    @SerializedName("linked_device")
    @JvmField
    public int linkedDevice;

    @SerializedName("l_signals")
    @JvmField
    @Nullable
    public JsonObject localSignals;

    @SerializedName("d_imp_hdr")
    @JvmField
    public boolean manualImpressionsEnabled;

    @SerializedName("mv")
    @JvmField
    @Nullable
    public String marketVersion;

    @SerializedName("max_ad_content_rating")
    @JvmField
    @Nullable
    public String maxAdContentRating;

    @SerializedName("muv_max")
    @JvmField
    @Nullable
    public Integer maxMusicVolume;

    @SerializedName("max_shd_s")
    @JvmField
    @Nullable
    public Integer maxScreenHoldDurationSeconds;

    @SerializedName("max_h")
    @JvmField
    @Nullable
    public Integer maxSlotHeight;

    @SerializedName("max_w")
    @JvmField
    @Nullable
    public Integer maxSlotWidth;

    @SerializedName("muv_min")
    @JvmField
    @Nullable
    public Integer minMusicVolume;

    @SerializedName("sz")
    @JvmField
    @Nullable
    public String multipleAdSizeString;

    @SerializedName("muv")
    @JvmField
    public int musicVolume;

    @SerializedName("muv_percent")
    @JvmField
    @Nullable
    public Double musicVolumePercent;

    @SerializedName("native_custom_templates")
    @JvmField
    @Nullable
    public List<String> nativeCustomTemplates;

    @SerializedName("native_media_orientation")
    @JvmField
    @Nullable
    public String nativeMediaOrientation;

    @SerializedName("native_templates")
    @JvmField
    @Nullable
    public List<String> nativeTemplates;

    @SerializedName("native_version")
    @JvmField
    @Nullable
    public Integer nativeVersion;

    @SerializedName("neighboring_content_urls")
    @JvmField
    @Nullable
    public Set<String> neighboringContentUrls;

    @SerializedName("cnt")
    @JvmField
    @Nullable
    public Integer networkTypeCoarse;

    @SerializedName("gnt")
    @JvmField
    @Nullable
    public Integer networkTypeFine;

    @SerializedName("max_num_ads")
    @JvmField
    @Nullable
    public Integer numberOfAdsRequested;

    @SerializedName("nrwv")
    @JvmField
    @Nullable
    public Integer numberOfRegisteredWebViews;

    @SerializedName("client_omid_p")
    @JvmField
    @Nullable
    public String omidPartnerName;

    @SerializedName("omid_v")
    @JvmField
    @Nullable
    public String omidVersion;

    @SerializedName("u_so")
    @JvmField
    @Nullable
    public String orientation;

    @SerializedName("osver")
    @JvmField
    @Nullable
    public String osVersion;

    @SerializedName("pn")
    @JvmField
    @NotNull
    public String packageName;

    @SerializedName("parent_ad_config")
    @JvmField
    @Nullable
    public ParentAdConfig parentAdConfig;

    @SerializedName("parent_common_config")
    @JvmField
    @Nullable
    public ParentCommonConfig parentCommonConfig;

    @SerializedName("pcr")
    @JvmField
    @Nullable
    public Boolean persistentCacheRequest;

    @SerializedName("pii")
    @JvmField
    @NotNull
    public final PersonallyIdentifiableInformation personallyIdentifiableInformation;

    @SerializedName("phone_orientation")
    @JvmField
    @Nullable
    public Integer phoneOrientation;

    @SerializedName("pt")
    @JvmField
    @Nullable
    public Integer phoneType;

    @SerializedName("p_signals")
    @JvmField
    @Nullable
    public Map<String, String> preProcessedSignals;

    @SerializedName("ppt_p13n")
    @JvmField
    @Nullable
    public Integer publisherPrivacyPersonalizationState;

    @SerializedName("ppid")
    @JvmField
    @Nullable
    public String publisherProvidedId;

    @SerializedName("quality_signals")
    @JvmField
    @Nullable
    public QualitySignals qualitySignals;

    @SerializedName("rtb")
    @JvmField
    @Nullable
    public String realTimeBiddingSignals;

    @SerializedName("request_agent")
    @JvmField
    @Nullable
    public String requestAgent;

    @SerializedName("request_id")
    @JvmField
    @Nullable
    public String requestId;

    @SerializedName("risd")
    @JvmField
    @Nullable
    public Integer requestServerData;

    @SerializedName("start_signals_timestamp")
    @JvmField
    public long requestTimeMilliseconds;

    @SerializedName("rafmt")
    @JvmField
    @Nullable
    public String responsiveAutoFormat;

    @SerializedName("rm")
    @JvmField
    public int ringerMode;

    @SerializedName("riv")
    @JvmField
    public int ringerVolume;

    @SerializedName("rc_bl")
    @JvmField
    @Nullable
    public Integer roundedCornerBottomLeftDip;

    @SerializedName("rc_br")
    @JvmField
    @Nullable
    public Integer roundedCornerBottomRightDip;

    @SerializedName("rc_tl")
    @JvmField
    @Nullable
    public Integer roundedCornerTopLeftDip;

    @SerializedName("rc_tr")
    @JvmField
    @Nullable
    public Integer roundedCornerTopRightDip;

    @SerializedName("sam_b")
    @JvmField
    @Nullable
    public Integer safeAreaMarginBottomDip;

    @SerializedName("sam_l")
    @JvmField
    @Nullable
    public Integer safeAreaMarginLeftDip;

    @SerializedName("sam_r")
    @JvmField
    @Nullable
    public Integer safeAreaMarginRightDip;

    @SerializedName("sam_t")
    @JvmField
    @Nullable
    public Integer safeAreaMarginTopDip;

    @SerializedName("u_sd")
    @JvmField
    public float screenDensity;

    @SerializedName(b.JSON_KEY_SH)
    @JvmField
    public int screenHeight;

    @SerializedName("u_h")
    @JvmField
    public int screenHeightDip;

    @SerializedName("sw")
    @JvmField
    public int screenWidth;

    @SerializedName("u_w")
    @JvmField
    public int screenWidthDip;

    @SerializedName("sdk_env")
    @JvmField
    @NotNull
    public final SdkEnvironment sdkEnvironment;

    @SerializedName("session_id")
    @JvmField
    @Nullable
    public String sessionId;

    @SerializedName("shared_pref")
    @JvmField
    @NotNull
    public Bundle sharedPreferenceSignals;

    @SerializedName("collect_response_logs")
    @JvmField
    @Nullable
    public Boolean shouldCollectAdResponseLogs;

    @SerializedName("signal_type")
    @JvmField
    @Nullable
    public String signalType;

    @SerializedName("submodel")
    @JvmField
    @Nullable
    public String submodel;

    @SerializedName("tfat")
    @JvmField
    @Nullable
    public Integer tagForAgeTreatment;

    @SerializedName("tag_for_child_directed_treatment")
    @JvmField
    public int tagForChildDirectedTreatment;

    @SerializedName("tag_for_under_age_of_consent")
    @JvmField
    public int tagForUnderAgeOfConsent;

    @SerializedName("target_api")
    @JvmField
    @Nullable
    public Integer targetApi;

    @SerializedName("test_mode")
    @JvmField
    public int testMode;

    @SerializedName("cldut")
    @JvmField
    public long timeSinceCldUpdate;

    @SerializedName("tsi")
    @Nullable
    private Long timeSinceSdkInitMs;

    @SerializedName("support_transparent_background")
    @JvmField
    @Nullable
    public Boolean transparentBackgroundSupported;

    @SerializedName("uses_media_view")
    @JvmField
    @Nullable
    public Boolean usesMediaView;

    @SerializedName("vc")
    @JvmField
    @Nullable
    public Integer versionCode;

    @SerializedName("vnm")
    @JvmField
    @Nullable
    public String versionName;

    @SerializedName("video")
    @JvmField
    @Nullable
    public VideoOptionsSignal videoOptionsSignal;

    static {
        f33866b = new wr3();
    }

    private Signals(String r3, ArrayList r4, boolean r5, String r6, Boolean r7, String r8, String r9, String r10, float r11, int r12, int r13, int r14, int r15, String r16, String r17, Boolean r18, Boolean r19, long r110, ArrayList r20, Integer r21, Integer r22, Integer r23, Integer r24, Integer r25, Integer r26, Integer r27, Integer r28, int r29, Integer r30, JsonObject r31, boolean r32, boolean r33, String r34, String r35, Set r36, Map r37, String r38, int r39, String r40, String r41, String r42, ArrayList r43, Map r44, Boolean r45, ArrayList r46, PersonallyIdentifiableInformation r47, QualitySignals r48, int r49, boolean r50, boolean r51, int r52, Integer r53, Integer r54, Double r55, int r56, int r57, float r58, boolean r59, DeviceSignals r60, long r61, String r63, JsonArray r64, String r65, JsonObject r66, Bundle r67, String r68, String r69, Boolean r70, int r71, int r72, String r73, Integer r74, String r75, String r76, String r77, String r78, Integer r79, String r80, String r81, String r82, String r83, String r84, List r85, String r86, String r87, String r88, String r89, String r90, String r91, String r92, boolean r93, boolean r94, String r95, Integer r96, String r97, SdkEnvironment r98, Boolean r99, Boolean r100, String r101, String r102, Boolean r103, boolean r104, boolean r105, String r106, String r107, ArrayList r108, String r109, String r111, String r112, Boolean r113, Integer r114, String r115, String r116, Integer r117, Integer r118, Integer r119, String r1110, Boolean r120, String r121, AdUnitQualitySignals r122, Bundle r123, Integer r124, List r125, List r126, Boolean r127, String r128, Boolean r129, Boolean r130, Integer r131, Boolean r132, VideoOptionsSignal r133, Boolean r134, Integer r135, Integer r136, Boolean r137, Boolean r138, Boolean r139, Boolean r140, Integer r141, String r142, String r143, Boolean r144, String r145, String r146, String r147, Boolean r148, Integer r149, Integer r150, Map r151, Boolean r152, Integer r153, JsonObject r154, String r155, Boolean r156, Integer r157, ParentAdConfig r158, Map r159, Integer r160, ClientRequestBuildingData r161, ParentCommonConfig r162, Long r163, Integer r164, Boolean r165, Boolean r166, Integer r167, Integer r168, Integer r169, Boolean r170, Boolean r171, String r172, Long r173, Integer r174) {
        this.adIdPermission = r3;
        this.adSizeArray = r4;
        this.isGreaterThanMaxAllowedBannerSize = r5;
        this.responsiveAutoFormat = r6;
        this.adaptiveSlot = r7;
        this.format = r8;
        this.fluidType = r9;
        this.multipleAdSizeString = r10;
        this.screenDensity = r11;
        this.screenWidth = r12;
        this.screenHeight = r13;
        this.screenWidthDip = r14;
        this.screenHeightDip = r15;
        this.orientation = r16;
        this.adUnitId = r17;
        this.isRewarded = r18;
        this.isRewardedInterstitial = r19;
        this.requestTimeMilliseconds = r110;
        this.keywords = r20;
        this.safeAreaMarginLeftDip = r21;
        this.safeAreaMarginTopDip = r22;
        this.safeAreaMarginRightDip = r23;
        this.safeAreaMarginBottomDip = r24;
        this.roundedCornerTopLeftDip = r25;
        this.roundedCornerTopRightDip = r26;
        this.roundedCornerBottomLeftDip = r27;
        this.roundedCornerBottomRightDip = r28;
        this.tagForChildDirectedTreatment = r29;
        this.tagForAgeTreatment = r30;
        this.csrbEcoData = r31;
        this.isTestRequest = r32;
        this.manualImpressionsEnabled = r33;
        this.publisherProvidedId = r34;
        this.contentUrl = r35;
        this.neighboringContentUrls = r36;
        this.customTargeting = r37;
        this.requestAgent = r38;
        this.tagForUnderAgeOfConsent = r39;
        this.maxAdContentRating = r40;
        this.adResponseEncryptionKey = r41;
        this.adShieldSignal = r42;
        this.adTypes = r43;
        this.adapterVersionData = r44;
        this.appSwitched = r45;
        this.grantedPermissions = r46;
        this.personallyIdentifiableInformation = r47;
        this.qualitySignals = r48;
        this.audioMode = r49;
        this.isMusicActive = r50;
        this.isSpeakerPhoneOn = r51;
        this.musicVolume = r52;
        this.minMusicVolume = r53;
        this.maxMusicVolume = r54;
        this.musicVolumePercent = r55;
        this.ringerMode = r56;
        this.ringerVolume = r57;
        this.appVolume = r58;
        this.isAppMuted = r59;
        this.deviceSignals = r60;
        this.timeSinceCldUpdate = r61;
        this.adUnitRequestSignals = r63;
        this.adUnitRequestSignalsObject = r64;
        this.commonCldSignals = r65;
        this.commonCldSignalsObject = r66;
        this.sharedPreferenceSignals = r67;
        this.creativeToken = r68;
        this.debugSignalsEnabled = r69;
        this.shouldCollectAdResponseLogs = r70;
        this.testMode = r71;
        this.linkedDevice = r72;
        this.inspectorExtras = r73;
        this.requestServerData = r74;
        this.omidVersion = r75;
        this.clientOmidVersion = r76;
        this.omidPartnerName = r77;
        this.packageName = r78;
        this.versionCode = r79;
        this.appName = r80;
        this.versionName = r81;
        this.displayLabel = r82;
        this.requestId = r83;
        this.realTimeBiddingSignals = r84;
        this.f33867a = r85;
        this.gmpAppId = r86;
        this.appInstanceId = r87;
        this.adEventId = r88;
        this.appIdOrigin = r89;
        this.appWebPropertyCode = r90;
        this.applicationCode = r91;
        this.afmaVersion = r92;
        this.isNonagon = r93;
        this.isDecagon = r94;
        this.additionalCapabilities = r95;
        this.targetApi = r96;
        this.granularVersion = r97;
        this.sdkEnvironment = r98;
        this.canOpenGeo = r99;
        this.canOpenHttp = r100;
        this.countryCode = r101;
        this.deviceCountryCode = r102;
        this.isEmulator = r103;
        this.isLatchskyDevice = r104;
        this.areVideoCapsSupported = r105;
        this.languageCode = r106;
        this.clientLanguageCode = r107;
        this.languageCodeList = r108;
        this.deviceLanguageCode = r109;
        this.marketVersion = r111;
        this.submodel = r112;
        this.isBattlestarDevice = r113;
        this.buildApiLevel = r114;
        this.osVersion = r115;
        this.carrierCode = r116;
        this.networkTypeCoarse = r117;
        this.networkTypeFine = r118;
        this.phoneType = r119;
        this.experimentIds = r1110;
        this.transparentBackgroundSupported = r120;
        this.sessionId = r121;
        this.adUnitQualitySignals = r122;
        this.googleExtrasBundle = r123;
        this.nativeVersion = r124;
        this.nativeTemplates = r125;
        this.nativeCustomTemplates = r126;
        this.enableNativeMediaOrientation = r127;
        this.nativeMediaOrientation = r128;
        this.customMuteThisAdRequested = r129;
        this.customClickGestureEnabled = r130;
        this.customClickGestureDirection = r131;
        this.customClickGestureAllowTaps = r132;
        this.videoOptionsSignal = r133;
        this.isImageLoadingDisabled = r134;
        this.adChoicesPlacement = r135;
        this.numberOfRegisteredWebViews = r136;
        this.isBannerRefreshRequest = r137;
        this.isIconAdRequest = r138;
        this.isPictureInPictureAdRequest = r139;
        this.isSqueezebackAdRequest = r140;
        this.iconAdPlacement = r141;
        this.excludedAppIds = r142;
        this.correlator = r143;
        this.usesMediaView = r144;
        this.installerPackage = r145;
        this.initiatorPackage = r146;
        this.signalType = r147;
        this.isScarRequest = r148;
        this.publisherPrivacyPersonalizationState = r149;
        this.isHsdpSupported = r150;
        this.preProcessedSignals = r151;
        this.isPrefetchRequest = r152;
        this.displayCount = r153;
        this.localSignals = r154;
        this.holdingHand = r155;
        this.isDeviceHeld = r156;
        this.phoneOrientation = r157;
        this.parentAdConfig = r158;
        this.inMemorySdkCoreData = r159;
        this.numberOfAdsRequested = r160;
        this.clientRequestBuildingData = r161;
        this.parentCommonConfig = r162;
        this.timeSinceSdkInitMs = r163;
        this.isS2SRecursiveRequest = r164;
        this.isAdapterInitConfigSet = r165;
        this.isSwipeableInterstitial = r166;
        this.maxScreenHoldDurationSeconds = r167;
        this.maxSlotWidth = r168;
        this.maxSlotHeight = r169;
        this.persistentCacheRequest = r170;
        this.crossProcessRequest = r171;
        this.clientEoid = r172;
        this.clientEoidTimestampInMs = r173;
        this.jsRuntime = r174;
    }

    public final List a() {
        return this.f33867a;
    }

    public final void b(Long r3) {
        this.timeSinceSdkInitMs = r3;
    }

    public final void c(List r3) {
        this.f33867a = r3;
    }

    public final void d() {
        this.isAdapterInitConfigSet = Boolean.TRUE;
    }

    public final void e() {
        this.isS2SRecursiveRequest = 1;
    }

    /* synthetic */ Signals() {
        int r3 = 0;
        this("0", new ArrayList(), false, null, null, null, null, null, 0.0f, 0, 0, 0, 0, null, "", null, null, 0, null, null, null, null, null, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, 0, null, null, "", new ArrayList(), new LinkedHashMap(), null, new ArrayList(), new PersonallyIdentifiableInformation(r3), null, 0, false, false, 0, null, null, null, 0, 0, 0.0f, false, new DeviceSignals(r3), 0, null, null, null, null, new Bundle(), null, null, null, 0, 0, null, null, null, null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, "", false, true, null, null, null, new SdkEnvironment(r3), null, null, null, null, null, false, false, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
