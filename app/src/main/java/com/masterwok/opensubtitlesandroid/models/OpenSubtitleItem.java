package com.masterwok.opensubtitlesandroid.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.github.kittinunf.fuel.core.Response;
import com.github.kittinunf.fuel.core.ResponseDeserializable;
import com.google.gson.Gson;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.InputStream;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b<\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 Â\u00012\u00020\u0001:\u0002Â\u0001B¿\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\b\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010\u0003\u0012\b\u00102\u001a\u0004\u0018\u00010\u0003\u0012\b\u00103\u001a\u0004\u0018\u00010\u0003\u0012\b\u00104\u001a\u0004\u0018\u00010\u0003\u0012\b\u00105\u001a\u0004\u0018\u00010\u0003\u0012\b\u00106\u001a\u0004\u0018\u00010\u0003\u0012\b\u00107\u001a\u0004\u0018\u00010\u0003\u0012\b\u00108\u001a\u0004\u0018\u00010\u0003\u0012\b\u00109\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010;\u001a\u00020<¢\u0006\u0004\b=\u0010>B\u0011\b\u0016\u0012\u0006\u0010?\u001a\u00020@¢\u0006\u0004\b=\u0010AJ\u0019\u0010}\u001a\u00020~2\u0006\u0010?\u001a\u00020@2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\n\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0016J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010º\u0001\u001a\u00020<HÆ\u0003J´\u0005\u0010»\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010;\u001a\u00020<HÆ\u0001J\u0017\u0010¼\u0001\u001a\u00030½\u00012\n\u0010¾\u0001\u001a\u0005\u0018\u00010¿\u0001HÖ\u0003J\u000b\u0010À\u0001\u001a\u00030\u0080\u0001HÖ\u0001J\n\u0010Á\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010CR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010CR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010CR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010CR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010CR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010CR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010CR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010CR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010CR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010CR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010CR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010CR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010CR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010CR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010CR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010CR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010CR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010CR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010CR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010CR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010CR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010CR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010CR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010CR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010CR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010CR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010CR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010CR\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010CR\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010CR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010CR\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010CR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010CR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010CR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010CR\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010CR\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010CR\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010CR\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010CR\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010CR\u0013\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010CR\u0013\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010CR\u0013\u0010.\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010CR\u0013\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010CR\u0013\u00100\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010CR\u0013\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010CR\u0013\u00102\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010CR\u0013\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010CR\u0013\u00104\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010CR\u0013\u00105\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010CR\u0013\u00106\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010CR\u0013\u00107\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010CR\u0013\u00108\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010CR\u0013\u00109\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010CR\u0013\u0010:\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010CR\u0011\u0010;\u001a\u00020<¢\u0006\b\n\u0000\u001a\u0004\b{\u0010|¨\u0006Ã\u0001"}, d2 = {"Lcom/masterwok/opensubtitlesandroid/models/OpenSubtitleItem;", "Landroid/os/Parcelable;", "MatchedBy", "", "IDSubMovieFile", "MovieHash", "MovieByteSize", "MovieTimeMS", "IDSubtitleFile", "SubFileName", "SubActualCD", "SubSize", "SubHash", "SubLastTS", "SubTSGroup", "InfoReleaseGroup", "InfoFormat", "InfoOther", "IDSubtitle", "UserID", "SubLanguageID", "SubFormat", "SubSumCD", "SubAuthorComment", "SubAddDate", "SubBad", "SubRating", "SubSumVotes", "SubDownloadsCnt", "MovieReleaseName", "MovieFPS", "IDMovie", "IDMovieImdb", "MovieName", "MovieNameEng", "MovieYear", "MovieImdbRating", "SubFeatured", "UserNickName", "SubTranslator", "ISO639", "LanguageName", "SubComments", "SubHearingImpaired", "UserRank", "SeriesSeason", "SeriesEpisode", "MovieKind", "SubHD", "SeriesIMDBParent", "SubEncoding", "SubAutoTranslation", "SubForeignPartsOnly", "SubFromTrusted", "SubTSGroupHash", "SubDownloadLink", "ZipDownloadLink", "SubtitlesLink", "QueryNumber", "Score", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getMatchedBy", "()Ljava/lang/String;", "getIDSubMovieFile", "getMovieHash", "getMovieByteSize", "getMovieTimeMS", "getIDSubtitleFile", "getSubFileName", "getSubActualCD", "getSubSize", "getSubHash", "getSubLastTS", "getSubTSGroup", "getInfoReleaseGroup", "getInfoFormat", "getInfoOther", "getIDSubtitle", "getUserID", "getSubLanguageID", "getSubFormat", "getSubSumCD", "getSubAuthorComment", "getSubAddDate", "getSubBad", "getSubRating", "getSubSumVotes", "getSubDownloadsCnt", "getMovieReleaseName", "getMovieFPS", "getIDMovie", "getIDMovieImdb", "getMovieName", "getMovieNameEng", "getMovieYear", "getMovieImdbRating", "getSubFeatured", "getUserNickName", "getSubTranslator", "getISO639", "getLanguageName", "getSubComments", "getSubHearingImpaired", "getUserRank", "getSeriesSeason", "getSeriesEpisode", "getMovieKind", "getSubHD", "getSeriesIMDBParent", "getSubEncoding", "getSubAutoTranslation", "getSubForeignPartsOnly", "getSubFromTrusted", "getSubTSGroupHash", "getSubDownloadLink", "getZipDownloadLink", "getSubtitlesLink", "getQueryNumber", "getScore", "()D", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "CREATOR", "opensubtitlesandroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenSubtitleItem implements Parcelable {

    @NotNull
    public static final CREATOR CREATOR = null;

    @Nullable
    private final String IDMovie;

    @Nullable
    private final String IDMovieImdb;

    @Nullable
    private final String IDSubMovieFile;

    @Nullable
    private final String IDSubtitle;

    @Nullable
    private final String IDSubtitleFile;

    @Nullable
    private final String ISO639;

    @Nullable
    private final String InfoFormat;

    @Nullable
    private final String InfoOther;

    @Nullable
    private final String InfoReleaseGroup;

    @Nullable
    private final String LanguageName;

    @Nullable
    private final String MatchedBy;

    @Nullable
    private final String MovieByteSize;

    @Nullable
    private final String MovieFPS;

    @Nullable
    private final String MovieHash;

    @Nullable
    private final String MovieImdbRating;

    @Nullable
    private final String MovieKind;

    @Nullable
    private final String MovieName;

    @Nullable
    private final String MovieNameEng;

    @Nullable
    private final String MovieReleaseName;

    @Nullable
    private final String MovieTimeMS;

    @Nullable
    private final String MovieYear;

    @Nullable
    private final String QueryNumber;
    private final double Score;

    @Nullable
    private final String SeriesEpisode;

    @Nullable
    private final String SeriesIMDBParent;

    @Nullable
    private final String SeriesSeason;

    @Nullable
    private final String SubActualCD;

    @Nullable
    private final String SubAddDate;

    @Nullable
    private final String SubAuthorComment;

    @Nullable
    private final String SubAutoTranslation;

    @Nullable
    private final String SubBad;

    @Nullable
    private final String SubComments;

    @Nullable
    private final String SubDownloadLink;

    @Nullable
    private final String SubDownloadsCnt;

    @Nullable
    private final String SubEncoding;

    @Nullable
    private final String SubFeatured;

    @Nullable
    private final String SubFileName;

    @Nullable
    private final String SubForeignPartsOnly;

    @Nullable
    private final String SubFormat;

    @Nullable
    private final String SubFromTrusted;

    @Nullable
    private final String SubHD;

    @Nullable
    private final String SubHash;

    @Nullable
    private final String SubHearingImpaired;

    @Nullable
    private final String SubLanguageID;

    @Nullable
    private final String SubLastTS;

    @Nullable
    private final String SubRating;

    @Nullable
    private final String SubSize;

    @Nullable
    private final String SubSumCD;

    @Nullable
    private final String SubSumVotes;

    @Nullable
    private final String SubTSGroup;

    @Nullable
    private final String SubTSGroupHash;

    @Nullable
    private final String SubTranslator;

    @Nullable
    private final String SubtitlesLink;

    @Nullable
    private final String UserID;

    @Nullable
    private final String UserNickName;

    @Nullable
    private final String UserRank;

    @Nullable
    private final String ZipDownloadLink;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0003B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u001d\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/masterwok/opensubtitlesandroid/models/OpenSubtitleItem$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/masterwok/opensubtitlesandroid/models/OpenSubtitleItem;", "Lcom/github/kittinunf/fuel/core/ResponseDeserializable;", "", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "size", "", "(I)[Lcom/masterwok/opensubtitlesandroid/models/OpenSubtitleItem;", "deserialize", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "", "(Ljava/lang/String;)[Lcom/masterwok/opensubtitlesandroid/models/OpenSubtitleItem;", "opensubtitlesandroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CREATOR implements Parcelable.Creator<OpenSubtitleItem>, ResponseDeserializable<OpenSubtitleItem[]> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker r3) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ OpenSubtitleItem createFromParcel(Parcel r3) {
            return createFromParcel(r3);
        }

        @Override // com.github.kittinunf.fuel.core.Deserializable
        public /* bridge */ /* synthetic */ Object deserialize(Response r3) {
            return deserialize(r3);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ OpenSubtitleItem[] newArray(int r3) {
            return newArray(r3);
        }

        private CREATOR() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public OpenSubtitleItem createFromParcel(@NotNull Parcel r3) {
            Intrinsics.h(r3, "parcel");
            return new OpenSubtitleItem(r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        public /* bridge */ /* synthetic */ Object deserialize(InputStream r3) {
            return deserialize(r3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public OpenSubtitleItem[] newArray(int r3) {
            return new OpenSubtitleItem[r3];
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        public /* bridge */ /* synthetic */ Object deserialize(Reader r3) {
            return deserialize(r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        public /* bridge */ /* synthetic */ Object deserialize(String r3) {
            return deserialize(r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        public /* bridge */ /* synthetic */ Object deserialize(byte[] r3) {
            return deserialize(r3);
        }

        @Override // com.github.kittinunf.fuel.core.Deserializable
        @NotNull
        public OpenSubtitleItem[] deserialize(@NotNull Response r3) {
            return (OpenSubtitleItem[]) ResponseDeserializable.DefaultImpls.a(this, r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        @Nullable
        public OpenSubtitleItem[] deserialize(@NotNull InputStream r3) {
            return (OpenSubtitleItem[]) ResponseDeserializable.DefaultImpls.b(this, r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        @Nullable
        public OpenSubtitleItem[] deserialize(@NotNull Reader r3) {
            return (OpenSubtitleItem[]) ResponseDeserializable.DefaultImpls.c(this, r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        @Nullable
        public OpenSubtitleItem[] deserialize(@NotNull byte[] r3) {
            return (OpenSubtitleItem[]) ResponseDeserializable.DefaultImpls.d(this, r3);
        }

        @Override // com.github.kittinunf.fuel.core.ResponseDeserializable
        @Nullable
        public OpenSubtitleItem[] deserialize(@NotNull String r3) {
            Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return (OpenSubtitleItem[]) new Gson().fromJson(r3, OpenSubtitleItem[].class);
        }
    }

    static {
        CREATOR = new CREATOR(null);
    }

    public OpenSubtitleItem(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable String r19, @Nullable String r110, @Nullable String r111, @Nullable String r20, @Nullable String r21, @Nullable String r22, @Nullable String r23, @Nullable String r24, @Nullable String r25, @Nullable String r26, @Nullable String r27, @Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable String r31, @Nullable String r32, @Nullable String r33, @Nullable String r34, @Nullable String r35, @Nullable String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable String r43, @Nullable String r44, @Nullable String r45, @Nullable String r46, @Nullable String r47, @Nullable String r48, @Nullable String r49, @Nullable String r50, @Nullable String r51, @Nullable String r52, @Nullable String r53, @Nullable String r54, @Nullable String r55, @Nullable String r56, double r57) {
        this.MatchedBy = r3;
        this.IDSubMovieFile = r4;
        this.MovieHash = r5;
        this.MovieByteSize = r6;
        this.MovieTimeMS = r7;
        this.IDSubtitleFile = r8;
        this.SubFileName = r9;
        this.SubActualCD = r10;
        this.SubSize = r11;
        this.SubHash = r12;
        this.SubLastTS = r13;
        this.SubTSGroup = r14;
        this.InfoReleaseGroup = r15;
        this.InfoFormat = r16;
        this.InfoOther = r17;
        this.IDSubtitle = r18;
        this.UserID = r19;
        this.SubLanguageID = r110;
        this.SubFormat = r111;
        this.SubSumCD = r20;
        this.SubAuthorComment = r21;
        this.SubAddDate = r22;
        this.SubBad = r23;
        this.SubRating = r24;
        this.SubSumVotes = r25;
        this.SubDownloadsCnt = r26;
        this.MovieReleaseName = r27;
        this.MovieFPS = r28;
        this.IDMovie = r29;
        this.IDMovieImdb = r30;
        this.MovieName = r31;
        this.MovieNameEng = r32;
        this.MovieYear = r33;
        this.MovieImdbRating = r34;
        this.SubFeatured = r35;
        this.UserNickName = r36;
        this.SubTranslator = r37;
        this.ISO639 = r38;
        this.LanguageName = r39;
        this.SubComments = r40;
        this.SubHearingImpaired = r41;
        this.UserRank = r42;
        this.SeriesSeason = r43;
        this.SeriesEpisode = r44;
        this.MovieKind = r45;
        this.SubHD = r46;
        this.SeriesIMDBParent = r47;
        this.SubEncoding = r48;
        this.SubAutoTranslation = r49;
        this.SubForeignPartsOnly = r50;
        this.SubFromTrusted = r51;
        this.SubTSGroupHash = r52;
        this.SubDownloadLink = r53;
        this.ZipDownloadLink = r54;
        this.SubtitlesLink = r55;
        this.QueryNumber = r56;
        this.Score = r57;
    }

    public static /* synthetic */ OpenSubtitleItem copy$default(OpenSubtitleItem r24, String r25, String r26, String r27, String r28, String r29, String r30, String r31, String r32, String r33, String r34, String r35, String r36, String r37, String r38, String r39, String r40, String r41, String r42, String r43, String r44, String r45, String r46, String r47, String r48, String r49, String r50, String r51, String r52, String r53, String r54, String r55, String r56, String r57, String r58, String r59, String r60, String r61, String r62, String r63, String r64, String r65, String r66, String r67, String r68, String r69, String r70, String r71, String r72, String r73, String r74, String r75, String r76, String r77, String r78, String r79, String r80, double r81, int r83, int r84, Object r85) {
        if ((r83 & 1) == 0) goto L5;
        String r3 = r24.MatchedBy;
    L7:
        if ((r83 & 2) == 0) goto L9;
        String r4 = r24.IDSubMovieFile;
    L11:
        if ((r83 & 4) == 0) goto L13;
        String r5 = r24.MovieHash;
    L15:
        if ((r83 & 8) == 0) goto L17;
        String r6 = r24.MovieByteSize;
    L19:
        if ((r83 & 16) == 0) goto L21;
        String r7 = r24.MovieTimeMS;
    L23:
        if ((r83 & 32) == 0) goto L25;
        String r8 = r24.IDSubtitleFile;
    L27:
        if ((r83 & 64) == 0) goto L29;
        String r9 = r24.SubFileName;
    L31:
        if ((r83 & 128) == 0) goto L33;
        String r10 = r24.SubActualCD;
    L35:
        if ((r83 & 256) == 0) goto L37;
        String r11 = r24.SubSize;
    L39:
        if ((r83 & 512) == 0) goto L41;
        String r12 = r24.SubHash;
    L43:
        if ((r83 & 1024) == 0) goto L45;
        String r13 = r24.SubLastTS;
    L47:
        if ((r83 & 2048) == 0) goto L49;
        String r14 = r24.SubTSGroup;
    L51:
        if ((r83 & 4096) == 0) goto L53;
        String r15 = r24.InfoReleaseGroup;
    L54:
        String r210 = r3;
        if ((r83 & 8192) == 0) goto L57;
        String r16 = r24.InfoFormat;
    L58:
        String r211 = r16;
        if ((r83 & 16384) == 0) goto L61;
        String r17 = r24.InfoOther;
    L63:
        if ((r83 & 32768) == 0) goto L65;
        String r18 = r24.IDSubtitle;
    L66:
        String r212 = r18;
        if ((r83 & 65536) == 0) goto L69;
        String r19 = r24.UserID;
    L70:
        String r213 = r19;
        if ((r83 & 131072) == 0) goto L73;
        String r20 = r24.SubLanguageID;
    L74:
        String r214 = r20;
        if ((r83 & 262144) == 0) goto L77;
        String r21 = r24.SubFormat;
    L78:
        String r310 = r21;
        if ((r83 & 524288) == 0) goto L81;
        String r22 = r24.SubSumCD;
    L82:
        String r311 = r22;
        if ((r83 & 1048576) == 0) goto L85;
        String r23 = r24.SubAuthorComment;
    L86:
        String r312 = r23;
        if ((r83 & 2097152) == 0) goto L89;
        String r82 = r24.SubAddDate;
    L90:
        String r313 = r82;
        if ((r83 & 4194304) == 0) goto L93;
        String r86 = r24.SubBad;
    L94:
        String r314 = r86;
        if ((r83 & 8388608) == 0) goto L97;
        String r87 = r24.SubRating;
    L98:
        String r315 = r87;
        if ((r83 & 16777216) == 0) goto L101;
        String r88 = r24.SubSumVotes;
    L102:
        String r316 = r88;
        if ((r83 & 33554432) == 0) goto L105;
        String r89 = r24.SubDownloadsCnt;
    L106:
        String r317 = r89;
        if ((r83 & 67108864) == 0) goto L109;
        String r90 = r24.MovieReleaseName;
    L110:
        String r318 = r90;
        if ((r83 & C.BUFFER_FLAG_FIRST_SAMPLE) == 0) goto L113;
        String r91 = r24.MovieFPS;
    L114:
        String r319 = r91;
        if ((r83 & 268435456) == 0) goto L117;
        String r92 = r24.IDMovie;
    L118:
        String r410 = r92;
        if ((r83 & C.BUFFER_FLAG_LAST_SAMPLE) == 0) goto L121;
        String r93 = r24.IDMovieImdb;
    L122:
        String r411 = r93;
        if ((r83 & 1073741824) == 0) goto L125;
        String r94 = r24.MovieName;
    L126:
        String r412 = r94;
        if ((r83 & Integer.MIN_VALUE) == 0) goto L129;
        String r95 = r24.MovieNameEng;
    L130:
        String r413 = r95;
        if ((r84 & 1) == 0) goto L133;
        String r96 = r24.MovieYear;
    L134:
        String r414 = r96;
        if ((r84 & 2) == 0) goto L137;
        String r97 = r24.MovieImdbRating;
    L138:
        String r415 = r97;
        if ((r84 & 4) == 0) goto L141;
        String r98 = r24.SubFeatured;
    L142:
        String r416 = r98;
        if ((r84 & 8) == 0) goto L145;
        String r99 = r24.UserNickName;
    L146:
        String r417 = r99;
        if ((r84 & 16) == 0) goto L149;
        String r100 = r24.SubTranslator;
    L150:
        String r418 = r100;
        if ((r84 & 32) == 0) goto L153;
        String r101 = r24.ISO639;
    L154:
        String r419 = r101;
        if ((r84 & 64) == 0) goto L157;
        String r102 = r24.LanguageName;
    L158:
        String r510 = r102;
        if ((r84 & 128) == 0) goto L161;
        String r103 = r24.SubComments;
    L162:
        String r511 = r103;
        if ((r84 & 256) == 0) goto L165;
        String r104 = r24.SubHearingImpaired;
    L166:
        String r512 = r104;
        if ((r84 & 512) == 0) goto L169;
        String r105 = r24.UserRank;
    L170:
        String r513 = r105;
        if ((r84 & 1024) == 0) goto L173;
        String r106 = r24.SeriesSeason;
    L174:
        String r514 = r106;
        if ((r84 & 2048) == 0) goto L177;
        String r107 = r24.SeriesEpisode;
    L178:
        String r515 = r107;
        if ((r84 & 4096) == 0) goto L181;
        String r108 = r24.MovieKind;
    L182:
        String r516 = r108;
        if ((r84 & 8192) == 0) goto L185;
        String r109 = r24.SubHD;
    L186:
        String r517 = r109;
        if ((r84 & 16384) == 0) goto L189;
        String r110 = r24.SeriesIMDBParent;
    L190:
        String r518 = r110;
        if ((r84 & 32768) == 0) goto L193;
        String r111 = r24.SubEncoding;
    L194:
        String r519 = r111;
        if ((r84 & 65536) == 0) goto L197;
        String r112 = r24.SubAutoTranslation;
    L198:
        String r610 = r112;
        if ((r84 & 131072) == 0) goto L201;
        String r113 = r24.SubForeignPartsOnly;
    L202:
        String r611 = r113;
        if ((r84 & 262144) == 0) goto L205;
        String r114 = r24.SubFromTrusted;
    L206:
        String r612 = r114;
        if ((r84 & 524288) == 0) goto L209;
        String r115 = r24.SubTSGroupHash;
    L210:
        String r613 = r115;
        if ((r84 & 1048576) == 0) goto L213;
        String r116 = r24.SubDownloadLink;
    L214:
        String r614 = r116;
        if ((r84 & 2097152) == 0) goto L217;
        String r117 = r24.ZipDownloadLink;
    L218:
        String r615 = r117;
        if ((r84 & 4194304) == 0) goto L221;
        String r118 = r24.SubtitlesLink;
    L222:
        String r616 = r118;
        if ((r84 & 8388608) == 0) goto L225;
        String r119 = r24.QueryNumber;
    L227:
        if ((r84 & 16777216) == 0) goto L230;
        String r617 = r119;
        String r810 = r617;
        double r811 = r24.Score;
    L232:
        return r24.copy(r210, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r211, r17, r212, r213, r214, r310, r311, r312, r313, r314, r315, r316, r317, r318, r319, r410, r411, r412, r413, r414, r415, r416, r417, r418, r419, r510, r511, r512, r513, r514, r515, r516, r517, r518, r519, r610, r611, r612, r613, r614, r615, r616, r810, r811);
    L230:
        r811 = r81;
        r810 = r119;
        goto L232
    L225:
        r119 = r80;
        goto L227
    L221:
        r118 = r79;
        goto L222
    L217:
        r117 = r78;
        goto L218
    L213:
        r116 = r77;
        goto L214
    L209:
        r115 = r76;
        goto L210
    L205:
        r114 = r75;
        goto L206
    L201:
        r113 = r74;
        goto L202
    L197:
        r112 = r73;
        goto L198
    L193:
        r111 = r72;
        goto L194
    L189:
        r110 = r71;
        goto L190
    L185:
        r109 = r70;
        goto L186
    L181:
        r108 = r69;
        goto L182
    L177:
        r107 = r68;
        goto L178
    L173:
        r106 = r67;
        goto L174
    L169:
        r105 = r66;
        goto L170
    L165:
        r104 = r65;
        goto L166
    L161:
        r103 = r64;
        goto L162
    L157:
        r102 = r63;
        goto L158
    L153:
        r101 = r62;
        goto L154
    L149:
        r100 = r61;
        goto L150
    L145:
        r99 = r60;
        goto L146
    L141:
        r98 = r59;
        goto L142
    L137:
        r97 = r58;
        goto L138
    L133:
        r96 = r57;
        goto L134
    L129:
        r95 = r56;
        goto L130
    L125:
        r94 = r55;
        goto L126
    L121:
        r93 = r54;
        goto L122
    L117:
        r92 = r53;
        goto L118
    L113:
        r91 = r52;
        goto L114
    L109:
        r90 = r51;
        goto L110
    L105:
        r89 = r50;
        goto L106
    L101:
        r88 = r49;
        goto L102
    L97:
        r87 = r48;
        goto L98
    L93:
        r86 = r47;
        goto L94
    L89:
        r82 = r46;
        goto L90
    L85:
        r23 = r45;
        goto L86
    L81:
        r22 = r44;
        goto L82
    L77:
        r21 = r43;
        goto L78
    L73:
        r20 = r42;
        goto L74
    L69:
        r19 = r41;
        goto L70
    L65:
        r18 = r40;
        goto L66
    L61:
        r17 = r39;
        goto L63
    L57:
        r16 = r38;
        goto L58
    L53:
        r15 = r37;
        goto L54
    L49:
        r14 = r36;
        goto L51
    L45:
        r13 = r35;
        goto L47
    L41:
        r12 = r34;
        goto L43
    L37:
        r11 = r33;
        goto L39
    L33:
        r10 = r32;
        goto L35
    L29:
        r9 = r31;
        goto L31
    L25:
        r8 = r30;
        goto L27
    L21:
        r7 = r29;
        goto L23
    L17:
        r6 = r28;
        goto L19
    L13:
        r5 = r27;
        goto L15
    L9:
        r4 = r26;
        goto L11
    L5:
        r3 = r25;
        goto L7
    }

    @Nullable
    public final String component1() {
        return this.MatchedBy;
    }

    @Nullable
    public final String component10() {
        return this.SubHash;
    }

    @Nullable
    public final String component11() {
        return this.SubLastTS;
    }

    @Nullable
    public final String component12() {
        return this.SubTSGroup;
    }

    @Nullable
    public final String component13() {
        return this.InfoReleaseGroup;
    }

    @Nullable
    public final String component14() {
        return this.InfoFormat;
    }

    @Nullable
    public final String component15() {
        return this.InfoOther;
    }

    @Nullable
    public final String component16() {
        return this.IDSubtitle;
    }

    @Nullable
    public final String component17() {
        return this.UserID;
    }

    @Nullable
    public final String component18() {
        return this.SubLanguageID;
    }

    @Nullable
    public final String component19() {
        return this.SubFormat;
    }

    @Nullable
    public final String component2() {
        return this.IDSubMovieFile;
    }

    @Nullable
    public final String component20() {
        return this.SubSumCD;
    }

    @Nullable
    public final String component21() {
        return this.SubAuthorComment;
    }

    @Nullable
    public final String component22() {
        return this.SubAddDate;
    }

    @Nullable
    public final String component23() {
        return this.SubBad;
    }

    @Nullable
    public final String component24() {
        return this.SubRating;
    }

    @Nullable
    public final String component25() {
        return this.SubSumVotes;
    }

    @Nullable
    public final String component26() {
        return this.SubDownloadsCnt;
    }

    @Nullable
    public final String component27() {
        return this.MovieReleaseName;
    }

    @Nullable
    public final String component28() {
        return this.MovieFPS;
    }

    @Nullable
    public final String component29() {
        return this.IDMovie;
    }

    @Nullable
    public final String component3() {
        return this.MovieHash;
    }

    @Nullable
    public final String component30() {
        return this.IDMovieImdb;
    }

    @Nullable
    public final String component31() {
        return this.MovieName;
    }

    @Nullable
    public final String component32() {
        return this.MovieNameEng;
    }

    @Nullable
    public final String component33() {
        return this.MovieYear;
    }

    @Nullable
    public final String component34() {
        return this.MovieImdbRating;
    }

    @Nullable
    public final String component35() {
        return this.SubFeatured;
    }

    @Nullable
    public final String component36() {
        return this.UserNickName;
    }

    @Nullable
    public final String component37() {
        return this.SubTranslator;
    }

    @Nullable
    public final String component38() {
        return this.ISO639;
    }

    @Nullable
    public final String component39() {
        return this.LanguageName;
    }

    @Nullable
    public final String component4() {
        return this.MovieByteSize;
    }

    @Nullable
    public final String component40() {
        return this.SubComments;
    }

    @Nullable
    public final String component41() {
        return this.SubHearingImpaired;
    }

    @Nullable
    public final String component42() {
        return this.UserRank;
    }

    @Nullable
    public final String component43() {
        return this.SeriesSeason;
    }

    @Nullable
    public final String component44() {
        return this.SeriesEpisode;
    }

    @Nullable
    public final String component45() {
        return this.MovieKind;
    }

    @Nullable
    public final String component46() {
        return this.SubHD;
    }

    @Nullable
    public final String component47() {
        return this.SeriesIMDBParent;
    }

    @Nullable
    public final String component48() {
        return this.SubEncoding;
    }

    @Nullable
    public final String component49() {
        return this.SubAutoTranslation;
    }

    @Nullable
    public final String component5() {
        return this.MovieTimeMS;
    }

    @Nullable
    public final String component50() {
        return this.SubForeignPartsOnly;
    }

    @Nullable
    public final String component51() {
        return this.SubFromTrusted;
    }

    @Nullable
    public final String component52() {
        return this.SubTSGroupHash;
    }

    @Nullable
    public final String component53() {
        return this.SubDownloadLink;
    }

    @Nullable
    public final String component54() {
        return this.ZipDownloadLink;
    }

    @Nullable
    public final String component55() {
        return this.SubtitlesLink;
    }

    @Nullable
    public final String component56() {
        return this.QueryNumber;
    }

    public final double component57() {
        return this.Score;
    }

    @Nullable
    public final String component6() {
        return this.IDSubtitleFile;
    }

    @Nullable
    public final String component7() {
        return this.SubFileName;
    }

    @Nullable
    public final String component8() {
        return this.SubActualCD;
    }

    @Nullable
    public final String component9() {
        return this.SubSize;
    }

    @NotNull
    public final OpenSubtitleItem copy(@Nullable String r60, @Nullable String r61, @Nullable String r62, @Nullable String r63, @Nullable String r64, @Nullable String r65, @Nullable String r66, @Nullable String r67, @Nullable String r68, @Nullable String r69, @Nullable String r70, @Nullable String r71, @Nullable String r72, @Nullable String r73, @Nullable String r74, @Nullable String r75, @Nullable String r76, @Nullable String r77, @Nullable String r78, @Nullable String r79, @Nullable String r80, @Nullable String r81, @Nullable String r82, @Nullable String r83, @Nullable String r84, @Nullable String r85, @Nullable String r86, @Nullable String r87, @Nullable String r88, @Nullable String r89, @Nullable String r90, @Nullable String r91, @Nullable String r92, @Nullable String r93, @Nullable String r94, @Nullable String r95, @Nullable String r96, @Nullable String r97, @Nullable String r98, @Nullable String r99, @Nullable String r100, @Nullable String r101, @Nullable String r102, @Nullable String r103, @Nullable String r104, @Nullable String r105, @Nullable String r106, @Nullable String r107, @Nullable String r108, @Nullable String r109, @Nullable String r110, @Nullable String r111, @Nullable String r112, @Nullable String r113, @Nullable String r114, @Nullable String r115, double r116) {
        return new OpenSubtitleItem(r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof OpenSubtitleItem) == true) goto L8;
        return false;
    L8:
        OpenSubtitleItem r9 = (OpenSubtitleItem) r8;
        if (Intrinsics.c(this.MatchedBy, r9.MatchedBy) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.IDSubMovieFile, r9.IDSubMovieFile) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.MovieHash, r9.MovieHash) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.MovieByteSize, r9.MovieByteSize) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.MovieTimeMS, r9.MovieTimeMS) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.IDSubtitleFile, r9.IDSubtitleFile) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.SubFileName, r9.SubFileName) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.SubActualCD, r9.SubActualCD) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.SubSize, r9.SubSize) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.SubHash, r9.SubHash) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.SubLastTS, r9.SubLastTS) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.SubTSGroup, r9.SubTSGroup) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.InfoReleaseGroup, r9.InfoReleaseGroup) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.InfoFormat, r9.InfoFormat) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.InfoOther, r9.InfoOther) == true) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.IDSubtitle, r9.IDSubtitle) == true) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.UserID, r9.UserID) == true) goto L60;
        return false;
    L60:
        if (Intrinsics.c(this.SubLanguageID, r9.SubLanguageID) == true) goto L63;
        return false;
    L63:
        if (Intrinsics.c(this.SubFormat, r9.SubFormat) == true) goto L66;
        return false;
    L66:
        if (Intrinsics.c(this.SubSumCD, r9.SubSumCD) == true) goto L69;
        return false;
    L69:
        if (Intrinsics.c(this.SubAuthorComment, r9.SubAuthorComment) == true) goto L72;
        return false;
    L72:
        if (Intrinsics.c(this.SubAddDate, r9.SubAddDate) == true) goto L75;
        return false;
    L75:
        if (Intrinsics.c(this.SubBad, r9.SubBad) == true) goto L78;
        return false;
    L78:
        if (Intrinsics.c(this.SubRating, r9.SubRating) == true) goto L81;
        return false;
    L81:
        if (Intrinsics.c(this.SubSumVotes, r9.SubSumVotes) == true) goto L84;
        return false;
    L84:
        if (Intrinsics.c(this.SubDownloadsCnt, r9.SubDownloadsCnt) == true) goto L87;
        return false;
    L87:
        if (Intrinsics.c(this.MovieReleaseName, r9.MovieReleaseName) == true) goto L90;
        return false;
    L90:
        if (Intrinsics.c(this.MovieFPS, r9.MovieFPS) == true) goto L93;
        return false;
    L93:
        if (Intrinsics.c(this.IDMovie, r9.IDMovie) == true) goto L96;
        return false;
    L96:
        if (Intrinsics.c(this.IDMovieImdb, r9.IDMovieImdb) == true) goto L99;
        return false;
    L99:
        if (Intrinsics.c(this.MovieName, r9.MovieName) == true) goto L102;
        return false;
    L102:
        if (Intrinsics.c(this.MovieNameEng, r9.MovieNameEng) == true) goto L105;
        return false;
    L105:
        if (Intrinsics.c(this.MovieYear, r9.MovieYear) == true) goto L108;
        return false;
    L108:
        if (Intrinsics.c(this.MovieImdbRating, r9.MovieImdbRating) == true) goto L111;
        return false;
    L111:
        if (Intrinsics.c(this.SubFeatured, r9.SubFeatured) == true) goto L114;
        return false;
    L114:
        if (Intrinsics.c(this.UserNickName, r9.UserNickName) == true) goto L117;
        return false;
    L117:
        if (Intrinsics.c(this.SubTranslator, r9.SubTranslator) == true) goto L120;
        return false;
    L120:
        if (Intrinsics.c(this.ISO639, r9.ISO639) == true) goto L123;
        return false;
    L123:
        if (Intrinsics.c(this.LanguageName, r9.LanguageName) == true) goto L126;
        return false;
    L126:
        if (Intrinsics.c(this.SubComments, r9.SubComments) == true) goto L129;
        return false;
    L129:
        if (Intrinsics.c(this.SubHearingImpaired, r9.SubHearingImpaired) == true) goto L132;
        return false;
    L132:
        if (Intrinsics.c(this.UserRank, r9.UserRank) == true) goto L135;
        return false;
    L135:
        if (Intrinsics.c(this.SeriesSeason, r9.SeriesSeason) == true) goto L138;
        return false;
    L138:
        if (Intrinsics.c(this.SeriesEpisode, r9.SeriesEpisode) == true) goto L141;
        return false;
    L141:
        if (Intrinsics.c(this.MovieKind, r9.MovieKind) == true) goto L144;
        return false;
    L144:
        if (Intrinsics.c(this.SubHD, r9.SubHD) == true) goto L147;
        return false;
    L147:
        if (Intrinsics.c(this.SeriesIMDBParent, r9.SeriesIMDBParent) == true) goto L150;
        return false;
    L150:
        if (Intrinsics.c(this.SubEncoding, r9.SubEncoding) == true) goto L153;
        return false;
    L153:
        if (Intrinsics.c(this.SubAutoTranslation, r9.SubAutoTranslation) == true) goto L156;
        return false;
    L156:
        if (Intrinsics.c(this.SubForeignPartsOnly, r9.SubForeignPartsOnly) == true) goto L159;
        return false;
    L159:
        if (Intrinsics.c(this.SubFromTrusted, r9.SubFromTrusted) == true) goto L162;
        return false;
    L162:
        if (Intrinsics.c(this.SubTSGroupHash, r9.SubTSGroupHash) == true) goto L165;
        return false;
    L165:
        if (Intrinsics.c(this.SubDownloadLink, r9.SubDownloadLink) == true) goto L168;
        return false;
    L168:
        if (Intrinsics.c(this.ZipDownloadLink, r9.ZipDownloadLink) == true) goto L171;
        return false;
    L171:
        if (Intrinsics.c(this.SubtitlesLink, r9.SubtitlesLink) == true) goto L174;
        return false;
    L174:
        if (Intrinsics.c(this.QueryNumber, r9.QueryNumber) == true) goto L177;
        return false;
    L177:
        if (Double.compare(this.Score, r9.Score) == 0) goto L179;
        return false;
    L179:
        return true;
    }

    @Nullable
    public final String getIDMovie() {
        return this.IDMovie;
    }

    @Nullable
    public final String getIDMovieImdb() {
        return this.IDMovieImdb;
    }

    @Nullable
    public final String getIDSubMovieFile() {
        return this.IDSubMovieFile;
    }

    @Nullable
    public final String getIDSubtitle() {
        return this.IDSubtitle;
    }

    @Nullable
    public final String getIDSubtitleFile() {
        return this.IDSubtitleFile;
    }

    @Nullable
    public final String getISO639() {
        return this.ISO639;
    }

    @Nullable
    public final String getInfoFormat() {
        return this.InfoFormat;
    }

    @Nullable
    public final String getInfoOther() {
        return this.InfoOther;
    }

    @Nullable
    public final String getInfoReleaseGroup() {
        return this.InfoReleaseGroup;
    }

    @Nullable
    public final String getLanguageName() {
        return this.LanguageName;
    }

    @Nullable
    public final String getMatchedBy() {
        return this.MatchedBy;
    }

    @Nullable
    public final String getMovieByteSize() {
        return this.MovieByteSize;
    }

    @Nullable
    public final String getMovieFPS() {
        return this.MovieFPS;
    }

    @Nullable
    public final String getMovieHash() {
        return this.MovieHash;
    }

    @Nullable
    public final String getMovieImdbRating() {
        return this.MovieImdbRating;
    }

    @Nullable
    public final String getMovieKind() {
        return this.MovieKind;
    }

    @Nullable
    public final String getMovieName() {
        return this.MovieName;
    }

    @Nullable
    public final String getMovieNameEng() {
        return this.MovieNameEng;
    }

    @Nullable
    public final String getMovieReleaseName() {
        return this.MovieReleaseName;
    }

    @Nullable
    public final String getMovieTimeMS() {
        return this.MovieTimeMS;
    }

    @Nullable
    public final String getMovieYear() {
        return this.MovieYear;
    }

    @Nullable
    public final String getQueryNumber() {
        return this.QueryNumber;
    }

    public final double getScore() {
        return this.Score;
    }

    @Nullable
    public final String getSeriesEpisode() {
        return this.SeriesEpisode;
    }

    @Nullable
    public final String getSeriesIMDBParent() {
        return this.SeriesIMDBParent;
    }

    @Nullable
    public final String getSeriesSeason() {
        return this.SeriesSeason;
    }

    @Nullable
    public final String getSubActualCD() {
        return this.SubActualCD;
    }

    @Nullable
    public final String getSubAddDate() {
        return this.SubAddDate;
    }

    @Nullable
    public final String getSubAuthorComment() {
        return this.SubAuthorComment;
    }

    @Nullable
    public final String getSubAutoTranslation() {
        return this.SubAutoTranslation;
    }

    @Nullable
    public final String getSubBad() {
        return this.SubBad;
    }

    @Nullable
    public final String getSubComments() {
        return this.SubComments;
    }

    @Nullable
    public final String getSubDownloadLink() {
        return this.SubDownloadLink;
    }

    @Nullable
    public final String getSubDownloadsCnt() {
        return this.SubDownloadsCnt;
    }

    @Nullable
    public final String getSubEncoding() {
        return this.SubEncoding;
    }

    @Nullable
    public final String getSubFeatured() {
        return this.SubFeatured;
    }

    @Nullable
    public final String getSubFileName() {
        return this.SubFileName;
    }

    @Nullable
    public final String getSubForeignPartsOnly() {
        return this.SubForeignPartsOnly;
    }

    @Nullable
    public final String getSubFormat() {
        return this.SubFormat;
    }

    @Nullable
    public final String getSubFromTrusted() {
        return this.SubFromTrusted;
    }

    @Nullable
    public final String getSubHD() {
        return this.SubHD;
    }

    @Nullable
    public final String getSubHash() {
        return this.SubHash;
    }

    @Nullable
    public final String getSubHearingImpaired() {
        return this.SubHearingImpaired;
    }

    @Nullable
    public final String getSubLanguageID() {
        return this.SubLanguageID;
    }

    @Nullable
    public final String getSubLastTS() {
        return this.SubLastTS;
    }

    @Nullable
    public final String getSubRating() {
        return this.SubRating;
    }

    @Nullable
    public final String getSubSize() {
        return this.SubSize;
    }

    @Nullable
    public final String getSubSumCD() {
        return this.SubSumCD;
    }

    @Nullable
    public final String getSubSumVotes() {
        return this.SubSumVotes;
    }

    @Nullable
    public final String getSubTSGroup() {
        return this.SubTSGroup;
    }

    @Nullable
    public final String getSubTSGroupHash() {
        return this.SubTSGroupHash;
    }

    @Nullable
    public final String getSubTranslator() {
        return this.SubTranslator;
    }

    @Nullable
    public final String getSubtitlesLink() {
        return this.SubtitlesLink;
    }

    @Nullable
    public final String getUserID() {
        return this.UserID;
    }

    @Nullable
    public final String getUserNickName() {
        return this.UserNickName;
    }

    @Nullable
    public final String getUserRank() {
        return this.UserRank;
    }

    @Nullable
    public final String getZipDownloadLink() {
        return this.ZipDownloadLink;
    }

    public int hashCode() {
        String r3 = this.MatchedBy;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.IDSubMovieFile;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.MovieHash;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.MovieByteSize;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.MovieTimeMS;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.IDSubtitleFile;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        String r22 = this.SubFileName;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.SubActualCD;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 + r26) * 31;
        String r28 = this.SubSize;
        if (r28 != null) goto L37;
        int r29 = 0;
    L38:
        int r30 = (r27 + r29) * 31;
        String r31 = this.SubHash;
        if (r31 != null) goto L41;
        int r32 = 0;
    L42:
        int r33 = (r30 + r32) * 31;
        String r34 = this.SubLastTS;
        if (r34 != null) goto L45;
        int r35 = 0;
    L46:
        int r36 = (r33 + r35) * 31;
        String r37 = this.SubTSGroup;
        if (r37 != null) goto L49;
        int r38 = 0;
    L50:
        int r39 = (r36 + r38) * 31;
        String r40 = this.InfoReleaseGroup;
        if (r40 != null) goto L53;
        int r41 = 0;
    L54:
        int r42 = (r39 + r41) * 31;
        String r43 = this.InfoFormat;
        if (r43 != null) goto L57;
        int r44 = 0;
    L58:
        int r45 = (r42 + r44) * 31;
        String r46 = this.InfoOther;
        if (r46 != null) goto L61;
        int r47 = 0;
    L62:
        int r48 = (r45 + r47) * 31;
        String r49 = this.IDSubtitle;
        if (r49 != null) goto L65;
        int r50 = 0;
    L66:
        int r51 = (r48 + r50) * 31;
        String r52 = this.UserID;
        if (r52 != null) goto L69;
        int r53 = 0;
    L70:
        int r54 = (r51 + r53) * 31;
        String r55 = this.SubLanguageID;
        if (r55 != null) goto L73;
        int r56 = 0;
    L74:
        int r57 = (r54 + r56) * 31;
        String r58 = this.SubFormat;
        if (r58 != null) goto L77;
        int r59 = 0;
    L78:
        int r60 = (r57 + r59) * 31;
        String r61 = this.SubSumCD;
        if (r61 != null) goto L81;
        int r62 = 0;
    L82:
        int r63 = (r60 + r62) * 31;
        String r64 = this.SubAuthorComment;
        if (r64 != null) goto L85;
        int r65 = 0;
    L86:
        int r66 = (r63 + r65) * 31;
        String r67 = this.SubAddDate;
        if (r67 != null) goto L89;
        int r68 = 0;
    L90:
        int r69 = (r66 + r68) * 31;
        String r70 = this.SubBad;
        if (r70 != null) goto L93;
        int r71 = 0;
    L94:
        int r72 = (r69 + r71) * 31;
        String r73 = this.SubRating;
        if (r73 != null) goto L97;
        int r74 = 0;
    L98:
        int r75 = (r72 + r74) * 31;
        String r76 = this.SubSumVotes;
        if (r76 != null) goto L101;
        int r77 = 0;
    L102:
        int r78 = (r75 + r77) * 31;
        String r79 = this.SubDownloadsCnt;
        if (r79 != null) goto L105;
        int r80 = 0;
    L106:
        int r81 = (r78 + r80) * 31;
        String r82 = this.MovieReleaseName;
        if (r82 != null) goto L109;
        int r83 = 0;
    L110:
        int r84 = (r81 + r83) * 31;
        String r85 = this.MovieFPS;
        if (r85 != null) goto L113;
        int r86 = 0;
    L114:
        int r87 = (r84 + r86) * 31;
        String r88 = this.IDMovie;
        if (r88 != null) goto L117;
        int r89 = 0;
    L118:
        int r90 = (r87 + r89) * 31;
        String r91 = this.IDMovieImdb;
        if (r91 != null) goto L121;
        int r92 = 0;
    L122:
        int r93 = (r90 + r92) * 31;
        String r94 = this.MovieName;
        if (r94 != null) goto L125;
        int r95 = 0;
    L126:
        int r96 = (r93 + r95) * 31;
        String r97 = this.MovieNameEng;
        if (r97 != null) goto L129;
        int r98 = 0;
    L130:
        int r99 = (r96 + r98) * 31;
        String r100 = this.MovieYear;
        if (r100 != null) goto L133;
        int r101 = 0;
    L134:
        int r102 = (r99 + r101) * 31;
        String r103 = this.MovieImdbRating;
        if (r103 != null) goto L137;
        int r104 = 0;
    L138:
        int r105 = (r102 + r104) * 31;
        String r106 = this.SubFeatured;
        if (r106 != null) goto L141;
        int r107 = 0;
    L142:
        int r108 = (r105 + r107) * 31;
        String r109 = this.UserNickName;
        if (r109 != null) goto L145;
        int r110 = 0;
    L146:
        int r111 = (r108 + r110) * 31;
        String r112 = this.SubTranslator;
        if (r112 != null) goto L149;
        int r113 = 0;
    L150:
        int r114 = (r111 + r113) * 31;
        String r115 = this.ISO639;
        if (r115 != null) goto L153;
        int r116 = 0;
    L154:
        int r117 = (r114 + r116) * 31;
        String r118 = this.LanguageName;
        if (r118 != null) goto L157;
        int r119 = 0;
    L158:
        int r120 = (r117 + r119) * 31;
        String r121 = this.SubComments;
        if (r121 != null) goto L161;
        int r122 = 0;
    L162:
        int r123 = (r120 + r122) * 31;
        String r124 = this.SubHearingImpaired;
        if (r124 != null) goto L165;
        int r125 = 0;
    L166:
        int r126 = (r123 + r125) * 31;
        String r127 = this.UserRank;
        if (r127 != null) goto L169;
        int r128 = 0;
    L170:
        int r129 = (r126 + r128) * 31;
        String r130 = this.SeriesSeason;
        if (r130 != null) goto L173;
        int r131 = 0;
    L174:
        int r132 = (r129 + r131) * 31;
        String r133 = this.SeriesEpisode;
        if (r133 != null) goto L177;
        int r134 = 0;
    L178:
        int r135 = (r132 + r134) * 31;
        String r136 = this.MovieKind;
        if (r136 != null) goto L181;
        int r137 = 0;
    L182:
        int r138 = (r135 + r137) * 31;
        String r139 = this.SubHD;
        if (r139 != null) goto L185;
        int r140 = 0;
    L186:
        int r141 = (r138 + r140) * 31;
        String r142 = this.SeriesIMDBParent;
        if (r142 != null) goto L189;
        int r143 = 0;
    L190:
        int r144 = (r141 + r143) * 31;
        String r145 = this.SubEncoding;
        if (r145 != null) goto L193;
        int r146 = 0;
    L194:
        int r147 = (r144 + r146) * 31;
        String r148 = this.SubAutoTranslation;
        if (r148 != null) goto L197;
        int r149 = 0;
    L198:
        int r150 = (r147 + r149) * 31;
        String r151 = this.SubForeignPartsOnly;
        if (r151 != null) goto L201;
        int r152 = 0;
    L202:
        int r153 = (r150 + r152) * 31;
        String r154 = this.SubFromTrusted;
        if (r154 != null) goto L205;
        int r155 = 0;
    L206:
        int r156 = (r153 + r155) * 31;
        String r157 = this.SubTSGroupHash;
        if (r157 != null) goto L209;
        int r158 = 0;
    L210:
        int r159 = (r156 + r158) * 31;
        String r160 = this.SubDownloadLink;
        if (r160 != null) goto L213;
        int r161 = 0;
    L214:
        int r162 = (r159 + r161) * 31;
        String r163 = this.ZipDownloadLink;
        if (r163 != null) goto L217;
        int r164 = 0;
    L218:
        int r165 = (r162 + r164) * 31;
        String r166 = this.SubtitlesLink;
        if (r166 != null) goto L221;
        int r167 = 0;
    L222:
        int r168 = (r165 + r167) * 31;
        String r169 = this.QueryNumber;
        if (r169 == null) goto L227;
        r4 = r169.hashCode();
    L227:
        return ((r168 + r4) * 31) + Double.hashCode(this.Score);
    L221:
        r167 = r166.hashCode();
        goto L222
    L217:
        r164 = r163.hashCode();
        goto L218
    L213:
        r161 = r160.hashCode();
        goto L214
    L209:
        r158 = r157.hashCode();
        goto L210
    L205:
        r155 = r154.hashCode();
        goto L206
    L201:
        r152 = r151.hashCode();
        goto L202
    L197:
        r149 = r148.hashCode();
        goto L198
    L193:
        r146 = r145.hashCode();
        goto L194
    L189:
        r143 = r142.hashCode();
        goto L190
    L185:
        r140 = r139.hashCode();
        goto L186
    L181:
        r137 = r136.hashCode();
        goto L182
    L177:
        r134 = r133.hashCode();
        goto L178
    L173:
        r131 = r130.hashCode();
        goto L174
    L169:
        r128 = r127.hashCode();
        goto L170
    L165:
        r125 = r124.hashCode();
        goto L166
    L161:
        r122 = r121.hashCode();
        goto L162
    L157:
        r119 = r118.hashCode();
        goto L158
    L153:
        r116 = r115.hashCode();
        goto L154
    L149:
        r113 = r112.hashCode();
        goto L150
    L145:
        r110 = r109.hashCode();
        goto L146
    L141:
        r107 = r106.hashCode();
        goto L142
    L137:
        r104 = r103.hashCode();
        goto L138
    L133:
        r101 = r100.hashCode();
        goto L134
    L129:
        r98 = r97.hashCode();
        goto L130
    L125:
        r95 = r94.hashCode();
        goto L126
    L121:
        r92 = r91.hashCode();
        goto L122
    L117:
        r89 = r88.hashCode();
        goto L118
    L113:
        r86 = r85.hashCode();
        goto L114
    L109:
        r83 = r82.hashCode();
        goto L110
    L105:
        r80 = r79.hashCode();
        goto L106
    L101:
        r77 = r76.hashCode();
        goto L102
    L97:
        r74 = r73.hashCode();
        goto L98
    L93:
        r71 = r70.hashCode();
        goto L94
    L89:
        r68 = r67.hashCode();
        goto L90
    L85:
        r65 = r64.hashCode();
        goto L86
    L81:
        r62 = r61.hashCode();
        goto L82
    L77:
        r59 = r58.hashCode();
        goto L78
    L73:
        r56 = r55.hashCode();
        goto L74
    L69:
        r53 = r52.hashCode();
        goto L70
    L65:
        r50 = r49.hashCode();
        goto L66
    L61:
        r47 = r46.hashCode();
        goto L62
    L57:
        r44 = r43.hashCode();
        goto L58
    L53:
        r41 = r40.hashCode();
        goto L54
    L49:
        r38 = r37.hashCode();
        goto L50
    L45:
        r35 = r34.hashCode();
        goto L46
    L41:
        r32 = r31.hashCode();
        goto L42
    L37:
        r29 = r28.hashCode();
        goto L38
    L33:
        r26 = r25.hashCode();
        goto L34
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "OpenSubtitleItem(MatchedBy=" + this.MatchedBy + ", IDSubMovieFile=" + this.IDSubMovieFile + ", MovieHash=" + this.MovieHash + ", MovieByteSize=" + this.MovieByteSize + ", MovieTimeMS=" + this.MovieTimeMS + ", IDSubtitleFile=" + this.IDSubtitleFile + ", SubFileName=" + this.SubFileName + ", SubActualCD=" + this.SubActualCD + ", SubSize=" + this.SubSize + ", SubHash=" + this.SubHash + ", SubLastTS=" + this.SubLastTS + ", SubTSGroup=" + this.SubTSGroup + ", InfoReleaseGroup=" + this.InfoReleaseGroup + ", InfoFormat=" + this.InfoFormat + ", InfoOther=" + this.InfoOther + ", IDSubtitle=" + this.IDSubtitle + ", UserID=" + this.UserID + ", SubLanguageID=" + this.SubLanguageID + ", SubFormat=" + this.SubFormat + ", SubSumCD=" + this.SubSumCD + ", SubAuthorComment=" + this.SubAuthorComment + ", SubAddDate=" + this.SubAddDate + ", SubBad=" + this.SubBad + ", SubRating=" + this.SubRating + ", SubSumVotes=" + this.SubSumVotes + ", SubDownloadsCnt=" + this.SubDownloadsCnt + ", MovieReleaseName=" + this.MovieReleaseName + ", MovieFPS=" + this.MovieFPS + ", IDMovie=" + this.IDMovie + ", IDMovieImdb=" + this.IDMovieImdb + ", MovieName=" + this.MovieName + ", MovieNameEng=" + this.MovieNameEng + ", MovieYear=" + this.MovieYear + ", MovieImdbRating=" + this.MovieImdbRating + ", SubFeatured=" + this.SubFeatured + ", UserNickName=" + this.UserNickName + ", SubTranslator=" + this.SubTranslator + ", ISO639=" + this.ISO639 + ", LanguageName=" + this.LanguageName + ", SubComments=" + this.SubComments + ", SubHearingImpaired=" + this.SubHearingImpaired + ", UserRank=" + this.UserRank + ", SeriesSeason=" + this.SeriesSeason + ", SeriesEpisode=" + this.SeriesEpisode + ", MovieKind=" + this.MovieKind + ", SubHD=" + this.SubHD + ", SeriesIMDBParent=" + this.SeriesIMDBParent + ", SubEncoding=" + this.SubEncoding + ", SubAutoTranslation=" + this.SubAutoTranslation + ", SubForeignPartsOnly=" + this.SubForeignPartsOnly + ", SubFromTrusted=" + this.SubFromTrusted + ", SubTSGroupHash=" + this.SubTSGroupHash + ", SubDownloadLink=" + this.SubDownloadLink + ", ZipDownloadLink=" + this.ZipDownloadLink + ", SubtitlesLink=" + this.SubtitlesLink + ", QueryNumber=" + this.QueryNumber + ", Score=" + this.Score + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.h(r3, "parcel");
        r3.writeString(this.MatchedBy);
        r3.writeString(this.IDSubMovieFile);
        r3.writeString(this.MovieHash);
        r3.writeString(this.MovieByteSize);
        r3.writeString(this.MovieTimeMS);
        r3.writeString(this.IDSubtitleFile);
        r3.writeString(this.SubFileName);
        r3.writeString(this.SubActualCD);
        r3.writeString(this.SubSize);
        r3.writeString(this.SubHash);
        r3.writeString(this.SubLastTS);
        r3.writeString(this.SubTSGroup);
        r3.writeString(this.InfoReleaseGroup);
        r3.writeString(this.InfoFormat);
        r3.writeString(this.InfoOther);
        r3.writeString(this.IDSubtitle);
        r3.writeString(this.UserID);
        r3.writeString(this.SubLanguageID);
        r3.writeString(this.SubFormat);
        r3.writeString(this.SubSumCD);
        r3.writeString(this.SubAuthorComment);
        r3.writeString(this.SubAddDate);
        r3.writeString(this.SubBad);
        r3.writeString(this.SubRating);
        r3.writeString(this.SubSumVotes);
        r3.writeString(this.SubDownloadsCnt);
        r3.writeString(this.MovieReleaseName);
        r3.writeString(this.MovieFPS);
        r3.writeString(this.IDMovie);
        r3.writeString(this.IDMovieImdb);
        r3.writeString(this.MovieName);
        r3.writeString(this.MovieNameEng);
        r3.writeString(this.MovieYear);
        r3.writeString(this.MovieImdbRating);
        r3.writeString(this.SubFeatured);
        r3.writeString(this.UserNickName);
        r3.writeString(this.SubTranslator);
        r3.writeString(this.ISO639);
        r3.writeString(this.LanguageName);
        r3.writeString(this.SubComments);
        r3.writeString(this.SubHearingImpaired);
        r3.writeString(this.UserRank);
        r3.writeString(this.SeriesSeason);
        r3.writeString(this.SeriesEpisode);
        r3.writeString(this.MovieKind);
        r3.writeString(this.SubHD);
        r3.writeString(this.SeriesIMDBParent);
        r3.writeString(this.SubEncoding);
        r3.writeString(this.SubAutoTranslation);
        r3.writeString(this.SubForeignPartsOnly);
        r3.writeString(this.SubFromTrusted);
        r3.writeString(this.SubTSGroupHash);
        r3.writeString(this.SubDownloadLink);
        r3.writeString(this.ZipDownloadLink);
        r3.writeString(this.SubtitlesLink);
        r3.writeString(this.QueryNumber);
        r3.writeDouble(this.Score);
    }

    public OpenSubtitleItem(@NotNull Parcel r61) {
        Intrinsics.h(r61, "parcel");
        this(r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readString(), r61.readDouble());
    }
}
