package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookSdk;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginTargetApp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b=\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b;\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u000eß\u0001à\u0001á\u0001â\u0001ã\u0001ä\u0001å\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0086\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00010\u007fH\u0002J\u0011\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u0001H\u0002J\u0011\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u0001H\u0002J\u0012\u0010\u0089\u0001\u001a\u00020\u00042\u0007\u0010\u008a\u0001\u001a\u00020\u0004H\u0002J\u0014\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\u0010\u008d\u0001\u001a\u00030\u0081\u0001H\u0002J.\u0010\u008e\u0001\u001a\u00020C2\u0010\u0010\u008f\u0001\u001a\u000b\u0012\u0004\u0012\u00020C\u0018\u00010\u0090\u00012\u0007\u0010\u0091\u0001\u001a\u00020C2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0007J\u0018\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0007JÝ\u0001\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0080\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u00042\u0010\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u00042\b\u0010 \u0001\u001a\u00030¡\u00012\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010¦\u0001\u001a\u00020\u00042\b\u0010§\u0001\u001a\u00030¡\u00012\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010©\u0001\u001a\u00030¡\u00012\b\u0010ª\u0001\u001a\u00030¡\u00012\b\u0010«\u0001\u001a\u00030¡\u00012\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010°\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J\u0093\u0001\u0010±\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u00042\u0010\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u00042\b\u0010 \u0001\u001a\u00030¡\u00012\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010¦\u0001\u001a\u00020\u00042\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010©\u0001\u001a\u00030¡\u00012\b\u0010ª\u0001\u001a\u00030¡\u00012\b\u0010«\u0001\u001a\u00030¡\u0001H\u0007Jú\u0001\u0010²\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u008d\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u00042\u0010\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u00042\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010¦\u0001\u001a\u00020\u00042\b\u0010§\u0001\u001a\u00030¡\u00012\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010©\u0001\u001a\u00030¡\u00012\b\u0010³\u0001\u001a\u00030´\u00012\b\u0010ª\u0001\u001a\u00030¡\u00012\b\u0010«\u0001\u001a\u00030¡\u00012\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010®\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010°\u0001\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010µ\u0001\u001a\u00030¡\u00012\u000b\b\u0002\u0010¶\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010·\u0001\u001a\u0004\u0018\u00010\u0004H\u0002JD\u0010¸\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010º\u0001\u001a\u0004\u0018\u00010\u00042\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u00012\n\u0010½\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0007J\u0016\u0010¾\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0007J.\u0010¿\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010À\u0001\u001a\u00030\u0099\u00012\n\u0010Á\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010Â\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0007Jö\u0001\u0010Ã\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0080\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u00042\u0010\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u00042\b\u0010 \u0001\u001a\u00030¡\u00012\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010¦\u0001\u001a\u00020\u00042\b\u0010§\u0001\u001a\u00030¡\u00012\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010©\u0001\u001a\u00030¡\u00012\b\u0010ª\u0001\u001a\u00030¡\u00012\b\u0010«\u0001\u001a\u00030¡\u00012\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010°\u0001\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010µ\u0001\u001a\u00030¡\u00012\u000b\b\u0002\u0010·\u0001\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010Ä\u0001\u001a\t\u0012\u0004\u0012\u00020C0\u0090\u00012\b\u0010\u008d\u0001\u001a\u00030\u0081\u0001H\u0002J\u0016\u0010Å\u0001\u001a\u0005\u0018\u00010\u0095\u00012\b\u0010Æ\u0001\u001a\u00030\u0099\u0001H\u0007J\u0018\u0010Ç\u0001\u001a\u0005\u0018\u00010È\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0007J\u0016\u0010É\u0001\u001a\u0005\u0018\u00010\u0095\u00012\b\u0010Ê\u0001\u001a\u00030\u0099\u0001H\u0007J\u0018\u0010Ë\u0001\u001a\u0005\u0018\u00010\u0097\u00012\n\u0010Ì\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0007J\u001d\u0010Í\u0001\u001a\u00030¼\u00012\u0007\u0010º\u0001\u001a\u00020\u00042\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0007J'\u0010Î\u0001\u001a\u00030¼\u00012\u0011\u0010Ï\u0001\u001a\f\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u0080\u00012\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0002J\u0012\u0010Ð\u0001\u001a\u00020C2\u0007\u0010Ñ\u0001\u001a\u00020CH\u0007J\t\u0010Ò\u0001\u001a\u00020CH\u0007J\u0016\u0010Ó\u0001\u001a\u0005\u0018\u00010\u0095\u00012\b\u0010Æ\u0001\u001a\u00030\u0099\u0001H\u0007J\u0013\u0010Ô\u0001\u001a\u00020C2\b\u0010Æ\u0001\u001a\u00030\u0099\u0001H\u0007J\u0016\u0010Õ\u0001\u001a\u0005\u0018\u00010\u0095\u00012\b\u0010Ê\u0001\u001a\u00030\u0099\u0001H\u0007J\u0014\u0010Ö\u0001\u001a\u00030¡\u00012\b\u0010Ê\u0001\u001a\u00030\u0099\u0001H\u0007J\u0013\u0010×\u0001\u001a\u00030¡\u00012\u0007\u0010Ø\u0001\u001a\u00020CH\u0007J?\u0010Ù\u0001\u001a\u00030Ú\u00012\b\u0010Æ\u0001\u001a\u00030\u0099\u00012\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010º\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010Ø\u0001\u001a\u00020C2\n\u0010Û\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0007J\n\u0010Ü\u0001\u001a\u00030Ú\u0001H\u0007J.\u0010Ý\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0099\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0007J.\u0010Þ\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0099\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u000e\u0010E\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020CX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010x\u001a\n y*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\"\u0010~\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00010\u007fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0082\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0084\u0001\u001a\u00030\u0085\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006æ\u0001"}, d2 = {"Lcom/facebook/internal/NativeProtocol;", "", "()V", "ACTION_APPINVITE_DIALOG", "", "ACTION_CAMERA_EFFECT", "ACTION_FEED_DIALOG", "ACTION_LIKE_DIALOG", "ACTION_MESSAGE_DIALOG", "ACTION_OGACTIONPUBLISH_DIALOG", "ACTION_OGMESSAGEPUBLISH_DIALOG", "ACTION_SHARE_STORY", "AUDIENCE_EVERYONE", "AUDIENCE_FRIENDS", "AUDIENCE_ME", "BRIDGE_ARG_ACTION_ID_STRING", "BRIDGE_ARG_APP_NAME_STRING", "BRIDGE_ARG_ERROR_BUNDLE", "BRIDGE_ARG_ERROR_CODE", "BRIDGE_ARG_ERROR_DESCRIPTION", "BRIDGE_ARG_ERROR_JSON", "BRIDGE_ARG_ERROR_SUBCODE", "BRIDGE_ARG_ERROR_TYPE", "CONTENT_SCHEME", "ERROR_APPLICATION_ERROR", "ERROR_NETWORK_ERROR", "ERROR_PERMISSION_DENIED", "ERROR_PROTOCOL_ERROR", "ERROR_SERVICE_DISABLED", "ERROR_UNKNOWN_ERROR", "ERROR_USER_CANCELED", "EXTRA_ACCESS_TOKEN", "EXTRA_APPLICATION_ID", "EXTRA_APPLICATION_NAME", "EXTRA_AUTHENTICATION_TOKEN", "EXTRA_DATA_ACCESS_EXPIRATION_TIME", "EXTRA_DIALOG_COMPLETE_KEY", "EXTRA_DIALOG_COMPLETION_GESTURE_KEY", "EXTRA_EXPIRES_SECONDS_SINCE_EPOCH", "EXTRA_GET_INSTALL_DATA_PACKAGE", "EXTRA_GRAPH_API_VERSION", "EXTRA_LOGGER_REF", "EXTRA_NONCE", "EXTRA_PERMISSIONS", "EXTRA_PROTOCOL_ACTION", "EXTRA_PROTOCOL_BRIDGE_ARGS", "EXTRA_PROTOCOL_CALL_ID", "EXTRA_PROTOCOL_METHOD_ARGS", "EXTRA_PROTOCOL_METHOD_RESULTS", "EXTRA_PROTOCOL_VERSION", "EXTRA_PROTOCOL_VERSIONS", "EXTRA_REDIRECT_URI", "EXTRA_TOAST_DURATION_MS", "EXTRA_USER_ID", "FACEBOOK_PROXY_AUTH_ACTIVITY", "FACEBOOK_PROXY_AUTH_APP_ID_KEY", "FACEBOOK_PROXY_AUTH_E2E_KEY", "FACEBOOK_PROXY_AUTH_PERMISSIONS_KEY", "FACEBOOK_SDK_VERSION_KEY", "FACEBOOK_SSO_LOGIN_ACTIVITY", "FACEBOOK_TOKEN_REFRESH_ACTIVITY", "IMAGE_URL_KEY", "IMAGE_USER_GENERATED_KEY", "INTENT_ACTION_PLATFORM_ACTIVITY", "INTENT_ACTION_PLATFORM_SERVICE", "KNOWN_PROTOCOL_VERSIONS", "", "", "[Ljava/lang/Integer;", "MESSAGE_GET_ACCESS_TOKEN_REPLY", "MESSAGE_GET_ACCESS_TOKEN_REQUEST", "MESSAGE_GET_AK_SEAMLESS_TOKEN_REPLY", "MESSAGE_GET_AK_SEAMLESS_TOKEN_REQUEST", "MESSAGE_GET_INSTALL_DATA_REPLY", "MESSAGE_GET_INSTALL_DATA_REQUEST", "MESSAGE_GET_LIKE_STATUS_REPLY", "MESSAGE_GET_LIKE_STATUS_REQUEST", "MESSAGE_GET_LOGIN_STATUS_REPLY", "MESSAGE_GET_LOGIN_STATUS_REQUEST", "MESSAGE_GET_PROTOCOL_VERSIONS_REPLY", "MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST", "NO_PROTOCOL_AVAILABLE", "OPEN_GRAPH_CREATE_OBJECT_KEY", "PLATFORM_PROVIDER", "PLATFORM_PROVIDER_VERSIONS", "PLATFORM_PROVIDER_VERSION_COLUMN", "PROTOCOL_VERSION_20121101", "PROTOCOL_VERSION_20130502", "PROTOCOL_VERSION_20130618", "PROTOCOL_VERSION_20131024", "PROTOCOL_VERSION_20131107", "PROTOCOL_VERSION_20140204", "PROTOCOL_VERSION_20140313", "PROTOCOL_VERSION_20140324", "PROTOCOL_VERSION_20140701", "PROTOCOL_VERSION_20141001", "PROTOCOL_VERSION_20141028", "PROTOCOL_VERSION_20141107", "PROTOCOL_VERSION_20141218", "PROTOCOL_VERSION_20150401", "PROTOCOL_VERSION_20150702", "PROTOCOL_VERSION_20160327", "PROTOCOL_VERSION_20161017", "PROTOCOL_VERSION_20170213", "PROTOCOL_VERSION_20170411", "PROTOCOL_VERSION_20170417", "PROTOCOL_VERSION_20171115", "PROTOCOL_VERSION_20210906", "RESULT_ARGS_ACCESS_TOKEN", "RESULT_ARGS_DIALOG_COMPLETE_KEY", "RESULT_ARGS_DIALOG_COMPLETION_GESTURE_KEY", "RESULT_ARGS_EXPIRES_SECONDS_SINCE_EPOCH", "RESULT_ARGS_GRAPH_DOMAIN", "RESULT_ARGS_PERMISSIONS", "RESULT_ARGS_SIGNED_REQUEST", "STATUS_ERROR_CODE", "STATUS_ERROR_DESCRIPTION", "STATUS_ERROR_JSON", "STATUS_ERROR_SUBCODE", "STATUS_ERROR_TYPE", AbstractID3v1Tag.TAG, "kotlin.jvm.PlatformType", "WEB_DIALOG_ACTION", "WEB_DIALOG_IS_FALLBACK", "WEB_DIALOG_PARAMS", "WEB_DIALOG_URL", "actionToAppInfoMap", "", "", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "effectCameraAppInfoList", "facebookAppInfoList", "protocolVersionsAsyncUpdating", "Ljava/util/concurrent/atomic/AtomicBoolean;", "buildActionToAppInfoMap", "buildEffectCameraAppInfoList", "buildFacebookAppList", "buildIntentUriFromPackage", "packageName", "buildPlatformProviderVersionURI", "Landroid/net/Uri;", "appInfo", "computeLatestAvailableVersionFromVersionSpec", "allAvailableFacebookAppVersions", "Ljava/util/TreeSet;", "latestSdkVersion", "versionSpec", "", "createBundleForException", "Landroid/os/Bundle;", "e", "Lcom/facebook/FacebookException;", "createFBLoginSSOIntents", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "applicationId", NativeProtocol.RESULT_ARGS_PERMISSIONS, "", "e2e", "isRerequest", "", "isForPublish", "defaultAudience", "Lcom/facebook/login/DefaultAudience;", "clientState", "authType", "ignoreAppSwitchToLoggedOut", "messengerPageId", "resetMessengerState", "isFamilyLogin", "shouldSkipAccountDedupe", "nonce", "codeChallenge", "codeChallengeMethod", "redirectURI", "intentUriPackageTarget", "createInstagramIntent", "createNativeAppIntent", "targetApp", "Lcom/facebook/login/LoginTargetApp;", "forceConfirmation", "activityNameOverride", "androidSsoContext", "createPlatformActivityIntent", "callId", "action", "versionResult", "Lcom/facebook/internal/NativeProtocol$ProtocolVersionQueryResult;", "extras", "createPlatformServiceIntent", "createProtocolResultIntent", "requestIntent", "results", "error", "createProxyAuthIntents", "fetchAllAvailableProtocolVersionsForAppInfo", "getBridgeArgumentsFromIntent", "intent", "getCallIdFromIntent", "Ljava/util/UUID;", "getErrorDataFromResultIntent", "resultIntent", "getExceptionFromErrorData", "errorData", "getLatestAvailableProtocolVersionForAction", "getLatestAvailableProtocolVersionForAppInfoList", "appInfoList", "getLatestAvailableProtocolVersionForService", "minimumVersion", "getLatestKnownVersion", "getMethodArgumentsFromIntent", "getProtocolVersionFromIntent", "getSuccessResultsFromIntent", "isErrorResult", "isVersionCompatibleWithBucketedIntent", "version", "setupProtocolRequestIntent", "", NativeProtocol.WEB_DIALOG_PARAMS, "updateAllAvailableProtocolVersionsAsync", "validateActivityIntent", "validateServiceIntent", "EffectTestAppInfo", "InstagramAppInfo", "KatanaAppInfo", "MessengerAppInfo", "NativeAppInfo", "ProtocolVersionQueryResult", "WakizashiAppInfo", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class NativeProtocol {

    @NotNull
    public static final String ACTION_APPINVITE_DIALOG = "com.facebook.platform.action.request.APPINVITES_DIALOG";

    @NotNull
    public static final String ACTION_CAMERA_EFFECT = "com.facebook.platform.action.request.CAMERA_EFFECT";

    @NotNull
    public static final String ACTION_FEED_DIALOG = "com.facebook.platform.action.request.FEED_DIALOG";

    @NotNull
    public static final String ACTION_LIKE_DIALOG = "com.facebook.platform.action.request.LIKE_DIALOG";

    @NotNull
    public static final String ACTION_MESSAGE_DIALOG = "com.facebook.platform.action.request.MESSAGE_DIALOG";

    @NotNull
    public static final String ACTION_OGACTIONPUBLISH_DIALOG = "com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG";

    @NotNull
    public static final String ACTION_OGMESSAGEPUBLISH_DIALOG = "com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG";

    @NotNull
    public static final String ACTION_SHARE_STORY = "com.facebook.platform.action.request.SHARE_STORY";

    @NotNull
    public static final String AUDIENCE_EVERYONE = "everyone";

    @NotNull
    public static final String AUDIENCE_FRIENDS = "friends";

    @NotNull
    public static final String AUDIENCE_ME = "only_me";

    @NotNull
    public static final String BRIDGE_ARG_ACTION_ID_STRING = "action_id";

    @NotNull
    public static final String BRIDGE_ARG_APP_NAME_STRING = "app_name";

    @NotNull
    public static final String BRIDGE_ARG_ERROR_BUNDLE = "error";

    @NotNull
    public static final String BRIDGE_ARG_ERROR_CODE = "error_code";

    @NotNull
    public static final String BRIDGE_ARG_ERROR_DESCRIPTION = "error_description";

    @NotNull
    public static final String BRIDGE_ARG_ERROR_JSON = "error_json";

    @NotNull
    public static final String BRIDGE_ARG_ERROR_SUBCODE = "error_subcode";

    @NotNull
    public static final String BRIDGE_ARG_ERROR_TYPE = "error_type";

    @NotNull
    private static final String CONTENT_SCHEME = "content://";

    @NotNull
    public static final String ERROR_APPLICATION_ERROR = "ApplicationError";

    @NotNull
    public static final String ERROR_NETWORK_ERROR = "NetworkError";

    @NotNull
    public static final String ERROR_PERMISSION_DENIED = "PermissionDenied";

    @NotNull
    public static final String ERROR_PROTOCOL_ERROR = "ProtocolError";

    @NotNull
    public static final String ERROR_SERVICE_DISABLED = "ServiceDisabled";

    @NotNull
    public static final String ERROR_UNKNOWN_ERROR = "UnknownError";

    @NotNull
    public static final String ERROR_USER_CANCELED = "UserCanceled";

    @NotNull
    public static final String EXTRA_ACCESS_TOKEN = "com.facebook.platform.extra.ACCESS_TOKEN";

    @NotNull
    public static final String EXTRA_APPLICATION_ID = "com.facebook.platform.extra.APPLICATION_ID";

    @NotNull
    public static final String EXTRA_APPLICATION_NAME = "com.facebook.platform.extra.APPLICATION_NAME";

    @NotNull
    public static final String EXTRA_AUTHENTICATION_TOKEN = "com.facebook.platform.extra.ID_TOKEN";

    @NotNull
    public static final String EXTRA_DATA_ACCESS_EXPIRATION_TIME = "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME";

    @NotNull
    public static final String EXTRA_DIALOG_COMPLETE_KEY = "com.facebook.platform.extra.DID_COMPLETE";

    @NotNull
    public static final String EXTRA_DIALOG_COMPLETION_GESTURE_KEY = "com.facebook.platform.extra.COMPLETION_GESTURE";

    @NotNull
    public static final String EXTRA_EXPIRES_SECONDS_SINCE_EPOCH = "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH";

    @NotNull
    public static final String EXTRA_GET_INSTALL_DATA_PACKAGE = "com.facebook.platform.extra.INSTALLDATA_PACKAGE";

    @NotNull
    public static final String EXTRA_GRAPH_API_VERSION = "com.facebook.platform.extra.GRAPH_API_VERSION";

    @NotNull
    public static final String EXTRA_LOGGER_REF = "com.facebook.platform.extra.LOGGER_REF";

    @NotNull
    public static final String EXTRA_NONCE = "com.facebook.platform.extra.NONCE";

    @NotNull
    public static final String EXTRA_PERMISSIONS = "com.facebook.platform.extra.PERMISSIONS";

    @NotNull
    public static final String EXTRA_PROTOCOL_ACTION = "com.facebook.platform.protocol.PROTOCOL_ACTION";

    @NotNull
    public static final String EXTRA_PROTOCOL_BRIDGE_ARGS = "com.facebook.platform.protocol.BRIDGE_ARGS";

    @NotNull
    public static final String EXTRA_PROTOCOL_CALL_ID = "com.facebook.platform.protocol.CALL_ID";

    @NotNull
    public static final String EXTRA_PROTOCOL_METHOD_ARGS = "com.facebook.platform.protocol.METHOD_ARGS";

    @NotNull
    public static final String EXTRA_PROTOCOL_METHOD_RESULTS = "com.facebook.platform.protocol.RESULT_ARGS";

    @NotNull
    public static final String EXTRA_PROTOCOL_VERSION = "com.facebook.platform.protocol.PROTOCOL_VERSION";

    @NotNull
    public static final String EXTRA_PROTOCOL_VERSIONS = "com.facebook.platform.extra.PROTOCOL_VERSIONS";

    @NotNull
    public static final String EXTRA_REDIRECT_URI = "com.facebook.platform.extra.REDIRECT_URI";

    @NotNull
    public static final String EXTRA_TOAST_DURATION_MS = "com.facebook.platform.extra.EXTRA_TOAST_DURATION_MS";

    @NotNull
    public static final String EXTRA_USER_ID = "com.facebook.platform.extra.USER_ID";

    @NotNull
    private static final String FACEBOOK_PROXY_AUTH_ACTIVITY = "com.facebook.katana.ProxyAuth";

    @NotNull
    public static final String FACEBOOK_PROXY_AUTH_APP_ID_KEY = "client_id";

    @NotNull
    public static final String FACEBOOK_PROXY_AUTH_E2E_KEY = "e2e";

    @NotNull
    public static final String FACEBOOK_PROXY_AUTH_PERMISSIONS_KEY = "scope";

    @NotNull
    public static final String FACEBOOK_SDK_VERSION_KEY = "facebook_sdk_version";

    @NotNull
    private static final String FACEBOOK_SSO_LOGIN_ACTIVITY = "com.facebook.katana.FBLoginSSOActivity";

    @NotNull
    private static final String FACEBOOK_TOKEN_REFRESH_ACTIVITY = "com.facebook.katana.platform.TokenRefreshService";

    @NotNull
    public static final String IMAGE_URL_KEY = "url";

    @NotNull
    public static final String IMAGE_USER_GENERATED_KEY = "user_generated";

    @NotNull
    public static final NativeProtocol INSTANCE = null;

    @NotNull
    public static final String INTENT_ACTION_PLATFORM_ACTIVITY = "com.facebook.platform.PLATFORM_ACTIVITY";

    @NotNull
    public static final String INTENT_ACTION_PLATFORM_SERVICE = "com.facebook.platform.PLATFORM_SERVICE";

    @NotNull
    private static final Integer[] KNOWN_PROTOCOL_VERSIONS = null;
    public static final int MESSAGE_GET_ACCESS_TOKEN_REPLY = 65537;
    public static final int MESSAGE_GET_ACCESS_TOKEN_REQUEST = 65536;
    public static final int MESSAGE_GET_AK_SEAMLESS_TOKEN_REPLY = 65545;
    public static final int MESSAGE_GET_AK_SEAMLESS_TOKEN_REQUEST = 65544;
    public static final int MESSAGE_GET_INSTALL_DATA_REPLY = 65541;
    public static final int MESSAGE_GET_INSTALL_DATA_REQUEST = 65540;
    public static final int MESSAGE_GET_LIKE_STATUS_REPLY = 65543;
    public static final int MESSAGE_GET_LIKE_STATUS_REQUEST = 65542;
    public static final int MESSAGE_GET_LOGIN_STATUS_REPLY = 65547;
    public static final int MESSAGE_GET_LOGIN_STATUS_REQUEST = 65546;
    public static final int MESSAGE_GET_PROTOCOL_VERSIONS_REPLY = 65539;
    public static final int MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST = 65538;
    public static final int NO_PROTOCOL_AVAILABLE = -1;

    @NotNull
    public static final String OPEN_GRAPH_CREATE_OBJECT_KEY = "fbsdk:create_object";

    @NotNull
    private static final String PLATFORM_PROVIDER = ".provider.PlatformProvider";

    @NotNull
    private static final String PLATFORM_PROVIDER_VERSIONS = ".provider.PlatformProvider/versions";

    @NotNull
    private static final String PLATFORM_PROVIDER_VERSION_COLUMN = "version";
    public static final int PROTOCOL_VERSION_20121101 = 20121101;
    public static final int PROTOCOL_VERSION_20130502 = 20130502;
    public static final int PROTOCOL_VERSION_20130618 = 20130618;
    public static final int PROTOCOL_VERSION_20131024 = 20131024;
    public static final int PROTOCOL_VERSION_20131107 = 20131107;
    public static final int PROTOCOL_VERSION_20140204 = 20140204;
    public static final int PROTOCOL_VERSION_20140313 = 20140313;
    public static final int PROTOCOL_VERSION_20140324 = 20140324;
    public static final int PROTOCOL_VERSION_20140701 = 20140701;
    public static final int PROTOCOL_VERSION_20141001 = 20141001;
    public static final int PROTOCOL_VERSION_20141028 = 20141028;
    public static final int PROTOCOL_VERSION_20141107 = 20141107;
    public static final int PROTOCOL_VERSION_20141218 = 20141218;
    public static final int PROTOCOL_VERSION_20150401 = 20150401;
    public static final int PROTOCOL_VERSION_20150702 = 20150702;
    public static final int PROTOCOL_VERSION_20160327 = 20160327;
    public static final int PROTOCOL_VERSION_20161017 = 20161017;
    public static final int PROTOCOL_VERSION_20170213 = 20170213;
    public static final int PROTOCOL_VERSION_20170411 = 20170411;
    public static final int PROTOCOL_VERSION_20170417 = 20170417;
    public static final int PROTOCOL_VERSION_20171115 = 20171115;
    public static final int PROTOCOL_VERSION_20210906 = 20210906;

    @NotNull
    public static final String RESULT_ARGS_ACCESS_TOKEN = "access_token";

    @NotNull
    public static final String RESULT_ARGS_DIALOG_COMPLETE_KEY = "didComplete";

    @NotNull
    public static final String RESULT_ARGS_DIALOG_COMPLETION_GESTURE_KEY = "completionGesture";

    @NotNull
    public static final String RESULT_ARGS_EXPIRES_SECONDS_SINCE_EPOCH = "expires_seconds_since_epoch";

    @NotNull
    public static final String RESULT_ARGS_GRAPH_DOMAIN = "graph_domain";

    @NotNull
    public static final String RESULT_ARGS_PERMISSIONS = "permissions";

    @NotNull
    public static final String RESULT_ARGS_SIGNED_REQUEST = "signed request";

    @NotNull
    public static final String STATUS_ERROR_CODE = "com.facebook.platform.status.ERROR_CODE";

    @NotNull
    public static final String STATUS_ERROR_DESCRIPTION = "com.facebook.platform.status.ERROR_DESCRIPTION";

    @NotNull
    public static final String STATUS_ERROR_JSON = "com.facebook.platform.status.ERROR_JSON";

    @NotNull
    public static final String STATUS_ERROR_SUBCODE = "com.facebook.platform.status.ERROR_SUBCODE";

    @NotNull
    public static final String STATUS_ERROR_TYPE = "com.facebook.platform.status.ERROR_TYPE";
    private static final String TAG = null;

    @NotNull
    public static final String WEB_DIALOG_ACTION = "action";

    @NotNull
    public static final String WEB_DIALOG_IS_FALLBACK = "is_fallback";

    @NotNull
    public static final String WEB_DIALOG_PARAMS = "params";

    @NotNull
    public static final String WEB_DIALOG_URL = "url";

    @NotNull
    private static final Map<String, List<NativeAppInfo>> actionToAppInfoMap = null;

    @NotNull
    private static final List<NativeAppInfo> effectCameraAppInfoList = null;

    @NotNull
    private static final List<NativeAppInfo> facebookAppInfoList = null;

    @NotNull
    private static final AtomicBoolean protocolVersionsAsyncUpdating = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/facebook/internal/NativeProtocol$EffectTestAppInfo;", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "()V", "getLoginActivity", "", "getPackage", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class EffectTestAppInfo extends NativeAppInfo {
        public EffectTestAppInfo() {
        }

        @Nullable
        /* JADX INFO: renamed from: getLoginActivity, reason: collision with other method in class */
        public Void m222getLoginActivity() {
            return null;
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getPackage() {
            return "com.facebook.arstudio.player";
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        public /* bridge */ /* synthetic */ String getLoginActivity() {
            return (String) m222getLoginActivity();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"Lcom/facebook/internal/NativeProtocol$InstagramAppInfo;", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "()V", "getLoginActivity", "", "getPackage", "getResponseType", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class InstagramAppInfo extends NativeAppInfo {
        public InstagramAppInfo() {
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getLoginActivity() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getPackage() {
            return "com.instagram.android";
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getResponseType() {
            return ServerProtocol.DIALOG_RESPONSE_TYPE_TOKEN_AND_SCOPES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/facebook/internal/NativeProtocol$KatanaAppInfo;", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "()V", "getLoginActivity", "", "getPackage", "isAndroidAPIVersionNotLessThan30", "", "onAvailableVersionsNullOrEmpty", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class KatanaAppInfo extends NativeAppInfo {
        public KatanaAppInfo() {
        }

        private final boolean isAndroidAPIVersionNotLessThan30() {
            if (FacebookSdk.getApplicationContext().getApplicationInfo().targetSdkVersion < 30) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getLoginActivity() {
            return NativeProtocol.FACEBOOK_PROXY_AUTH_ACTIVITY;
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getPackage() {
            return "com.facebook.katana";
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        public void onAvailableVersionsNullOrEmpty() {
            if (isAndroidAPIVersionNotLessThan30() == false) goto L6;
            Log.w(NativeProtocol.access$getTAG$p(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            return;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/facebook/internal/NativeProtocol$MessengerAppInfo;", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "()V", "getLoginActivity", "", "getPackage", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class MessengerAppInfo extends NativeAppInfo {
        public MessengerAppInfo() {
        }

        @Nullable
        /* JADX INFO: renamed from: getLoginActivity, reason: collision with other method in class */
        public Void m223getLoginActivity() {
            return null;
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getPackage() {
            return "com.facebook.orca";
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        public /* bridge */ /* synthetic */ String getLoginActivity() {
            return (String) m223getLoginActivity();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "", "()V", "availableVersions", "Ljava/util/TreeSet;", "", "fetchAvailableVersions", "", "force", "", "getAvailableVersions", "getLoginActivity", "", "getPackage", "getResponseType", "onAvailableVersionsNullOrEmpty", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class NativeAppInfo {

        @Nullable
        private TreeSet<Integer> availableVersions;

        public NativeAppInfo() {
        }

        public final synchronized void fetchAvailableVersions(boolean r3) {
            monitor-enter(this);
            if (r3 == false) goto L22;
        L12:
            this.availableVersions = NativeProtocol.access$fetchAllAvailableProtocolVersionsForAppInfo(NativeProtocol.INSTANCE, this);     // Catch: Throwable -> L10
        L13:
            TreeSet<Integer> r4 = this.availableVersions;     // Catch: Throwable -> L10
            if (r4 != null) goto L16;
        L17:
            onAvailableVersionsNullOrEmpty();     // Catch: Throwable -> L10
        L18:
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        L16:
            if (r4.isEmpty() == false) goto L18;
        L22:
            TreeSet<Integer> r5 = this.availableVersions;     // Catch: Throwable -> L10
            if (r5 == null) goto L12;
            if (r5 == null) goto L12;
            if (r5.isEmpty() == true) goto L12;
            goto L12
        }

        @Nullable
        public final TreeSet<Integer> getAvailableVersions() {
            TreeSet<Integer> r3 = this.availableVersions;
            if (r3 == null) goto L8;
            if (r3 == null) goto L8;
            if (r3.isEmpty() == true) goto L8;
        L10:
            return this.availableVersions;
        L8:
            fetchAvailableVersions(false);
            goto L10
        }

        @Nullable
        public abstract String getLoginActivity();

        @NotNull
        public abstract String getPackage();

        @NotNull
        public String getResponseType() {
            return ServerProtocol.DIALOG_RESPONSE_TYPE_ID_TOKEN_AND_SIGNED_REQUEST;
        }

        public void onAvailableVersionsNullOrEmpty() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/facebook/internal/NativeProtocol$ProtocolVersionQueryResult;", "", "()V", "<set-?>", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "appInfo", "getAppInfo", "()Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "", "protocolVersion", "getProtocolVersion", "()I", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ProtocolVersionQueryResult {

        @NotNull
        public static final Companion Companion = null;

        @Nullable
        private NativeAppInfo appInfo;
        private int protocolVersion;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/facebook/internal/NativeProtocol$ProtocolVersionQueryResult$Companion;", "", "()V", "create", "Lcom/facebook/internal/NativeProtocol$ProtocolVersionQueryResult;", "nativeAppInfo", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "protocolVersion", "", "createEmpty", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            @JvmStatic
            @NotNull
            public final ProtocolVersionQueryResult create(@Nullable NativeAppInfo r3, int r4) {
                ProtocolVersionQueryResult r5 = new ProtocolVersionQueryResult(null);
                ProtocolVersionQueryResult.access$setAppInfo$p(r5, r3);
                ProtocolVersionQueryResult.access$setProtocolVersion$p(r5, r4);
                return r5;
            }

            @JvmStatic
            @NotNull
            public final ProtocolVersionQueryResult createEmpty() {
                ProtocolVersionQueryResult r3 = new ProtocolVersionQueryResult(null);
                ProtocolVersionQueryResult.access$setProtocolVersion$p(r3, -1);
                return r3;
            }

            private Companion() {
            }
        }

        static {
            Companion = new Companion(null);
        }

        public /* synthetic */ ProtocolVersionQueryResult(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ void access$setAppInfo$p(ProtocolVersionQueryResult r3, NativeAppInfo r4) {
            r3.appInfo = r4;
        }

        public static final /* synthetic */ void access$setProtocolVersion$p(ProtocolVersionQueryResult r3, int r4) {
            r3.protocolVersion = r4;
        }

        @JvmStatic
        @NotNull
        public static final ProtocolVersionQueryResult create(@Nullable NativeAppInfo r3, int r4) {
            return Companion.create(r3, r4);
        }

        @JvmStatic
        @NotNull
        public static final ProtocolVersionQueryResult createEmpty() {
            return Companion.createEmpty();
        }

        @Nullable
        public final NativeAppInfo getAppInfo() {
            return this.appInfo;
        }

        public final int getProtocolVersion() {
            return this.protocolVersion;
        }

        private ProtocolVersionQueryResult() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/facebook/internal/NativeProtocol$WakizashiAppInfo;", "Lcom/facebook/internal/NativeProtocol$NativeAppInfo;", "()V", "getLoginActivity", "", "getPackage", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class WakizashiAppInfo extends NativeAppInfo {
        public WakizashiAppInfo() {
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getLoginActivity() {
            return NativeProtocol.FACEBOOK_PROXY_AUTH_ACTIVITY;
        }

        @Override // com.facebook.internal.NativeProtocol.NativeAppInfo
        @NotNull
        public String getPackage() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        NativeProtocol r3 = new NativeProtocol();
        INSTANCE = r3;
        TAG = NativeProtocol.class.getName();
        facebookAppInfoList = r3.buildFacebookAppList();
        effectCameraAppInfoList = r3.buildEffectCameraAppInfoList();
        actionToAppInfoMap = r3.buildActionToAppInfoMap();
        protocolVersionsAsyncUpdating = new AtomicBoolean(false);
        KNOWN_PROTOCOL_VERSIONS = new Integer[]{Integer.valueOf(PROTOCOL_VERSION_20210906), Integer.valueOf(PROTOCOL_VERSION_20171115), Integer.valueOf(PROTOCOL_VERSION_20170417), Integer.valueOf(PROTOCOL_VERSION_20170411), Integer.valueOf(PROTOCOL_VERSION_20170213), Integer.valueOf(PROTOCOL_VERSION_20161017), Integer.valueOf(PROTOCOL_VERSION_20160327), Integer.valueOf(PROTOCOL_VERSION_20150702), Integer.valueOf(PROTOCOL_VERSION_20150401), Integer.valueOf(PROTOCOL_VERSION_20141218), Integer.valueOf(PROTOCOL_VERSION_20141107), Integer.valueOf(PROTOCOL_VERSION_20141028), Integer.valueOf(PROTOCOL_VERSION_20141001), Integer.valueOf(PROTOCOL_VERSION_20140701), Integer.valueOf(PROTOCOL_VERSION_20140324), Integer.valueOf(PROTOCOL_VERSION_20140313), Integer.valueOf(PROTOCOL_VERSION_20140204), Integer.valueOf(PROTOCOL_VERSION_20131107), Integer.valueOf(PROTOCOL_VERSION_20131024), Integer.valueOf(PROTOCOL_VERSION_20130618), Integer.valueOf(PROTOCOL_VERSION_20130502), Integer.valueOf(PROTOCOL_VERSION_20121101)};
    }

    private NativeProtocol() {
    }

    public static /* synthetic */ void a() {
        updateAllAvailableProtocolVersionsAsync$lambda$2();
    }

    public static final /* synthetic */ TreeSet access$fetchAllAvailableProtocolVersionsForAppInfo(NativeProtocol r3, NativeAppInfo r4) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L10;
        return null;
    L10:
        return r3.fetchAllAvailableProtocolVersionsForAppInfo(r4);
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    public static final /* synthetic */ String access$getTAG$p() {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L10;
        return null;
    L10:
        return TAG;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    private final Map<String, List<NativeAppInfo>> buildActionToAppInfoMap() {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return null;
    L10:
        HashMap r3 = new HashMap();     // Catch: Throwable -> L7
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L7
        r4.add(new MessengerAppInfo());     // Catch: Throwable -> L7
        List<NativeAppInfo> r5 = facebookAppInfoList;     // Catch: Throwable -> L7
        r3.put(ACTION_OGACTIONPUBLISH_DIALOG, r5);     // Catch: Throwable -> L7
        r3.put(ACTION_FEED_DIALOG, r5);     // Catch: Throwable -> L7
        r3.put(ACTION_LIKE_DIALOG, r5);     // Catch: Throwable -> L7
        r3.put(ACTION_APPINVITE_DIALOG, r5);     // Catch: Throwable -> L7
        r3.put(ACTION_MESSAGE_DIALOG, r4);     // Catch: Throwable -> L7
        r3.put(ACTION_OGMESSAGEPUBLISH_DIALOG, r4);     // Catch: Throwable -> L7
        r3.put(ACTION_CAMERA_EFFECT, effectCameraAppInfoList);     // Catch: Throwable -> L7
        r3.put(ACTION_SHARE_STORY, r5);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    private final List<NativeAppInfo> buildEffectCameraAppInfoList() {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return null;
    L10:
        ArrayList r3 = CollectionsKt.i(new NativeAppInfo[]{new EffectTestAppInfo()});     // Catch: Throwable -> L7
        r3.addAll(buildFacebookAppList());     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    private final List<NativeAppInfo> buildFacebookAppList() {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return null;
    L10:
        return CollectionsKt.i(new NativeAppInfo[]{new KatanaAppInfo(), new WakizashiAppInfo()});
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    private final String buildIntentUriFromPackage(String r4) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return null;
    L10:
        return "intent://" + r4;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    private final Uri buildPlatformProviderVersionURI(NativeAppInfo r4) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return null;
    L10:
        Uri r5 = Uri.parse(CONTENT_SCHEME + r4.getPackage() + PLATFORM_PROVIDER_VERSIONS);     // Catch: Throwable -> L7
        Intrinsics.g(r5, "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)");     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    @JvmStatic
    public static final int computeLatestAvailableVersionFromVersionSpec(@Nullable TreeSet<Integer> r8, int r9, @NotNull int[] r10) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L29;
        return 0;
    L29:
        Intrinsics.h(r10, "versionSpec");     // Catch: Throwable -> L16
        if (r8 != null) goto L8;
        return -1;
    L8:
        int r3 = r10.length - 1;     // Catch: Throwable -> L16
        Iterator<Integer> r11 = r8.descendingIterator();     // Catch: Throwable -> L16
        int r4 = -1;
    L10:
        if (r11.hasNext() == false) goto L26;
        Integer r5 = r11.next();     // Catch: Throwable -> L16
        Intrinsics.g(r5, "fbAppVersion");     // Catch: Throwable -> L16
        r4 = Math.max(r4, r5.intValue());     // Catch: Throwable -> L16
    L12:
        if (r3 < 0) goto L18;
        if (r10[r3] <= r5.intValue()) goto L18;
        r3 = r3 - 1;     // Catch: Throwable -> L16
    L18:
        if (r3 < 0) goto L19;
        if (r10[r3] != r5.intValue()) goto L10;
        if ((r3 % 2) != 0) goto L26;
        return Math.min(r4, r9);
    L19:
        return -1;
    L26:
        return -1;
    L16:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return 0;
    }

    @JvmStatic
    @Nullable
    public static final Bundle createBundleForException(@Nullable FacebookException r5) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L5;
        return null;
    L5:
        if (r5 != null) goto L16;
        return null;
    L16:
        Bundle r3 = new Bundle();     // Catch: Throwable -> L11
        r3.putString(BRIDGE_ARG_ERROR_DESCRIPTION, r5.toString());     // Catch: Throwable -> L11
        if ((r5 instanceof FacebookOperationCanceledException) == false) goto L13;
        r3.putString(BRIDGE_ARG_ERROR_TYPE, ERROR_USER_CANCELED);     // Catch: Throwable -> L11
        return r3;
    L13:
        return r3;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final List<Intent> createFBLoginSSOIntents(@Nullable Context r28, @NotNull String r29, @NotNull Collection<String> r30, @NotNull String r31, boolean r32, boolean r33, @NotNull DefaultAudience r34, @NotNull String r35, @NotNull String r36, boolean r37, @Nullable String r38, boolean r39, boolean r40, boolean r41, @Nullable String r42, @Nullable String r43, @Nullable String r44, @Nullable String r45, @Nullable String r46) {
        List<Intent> r3 = null;
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L23;
        return null;
    L23:
        String r5 = r29;
        Intrinsics.h(r5, "applicationId");     // Catch: Throwable -> L17
        Collection<String> r6 = r30;
        Intrinsics.h(r6, RESULT_ARGS_PERMISSIONS);     // Catch: Throwable -> L17
        String r7 = r31;
        Intrinsics.h(r7, "e2e");     // Catch: Throwable -> L17
        DefaultAudience r9 = r34;
        Intrinsics.h(r9, "defaultAudience");     // Catch: Throwable -> L17
        String r10 = r35;
        Intrinsics.h(r10, "clientState");     // Catch: Throwable -> L17
        String r11 = r36;
        Intrinsics.h(r11, "authType");     // Catch: Throwable -> L17
        List<NativeAppInfo> r4 = facebookAppInfoList;     // Catch: Throwable -> L17
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L17
        Iterator<T> r12 = r4.iterator();     // Catch: Throwable -> L17
    L7:
        if (r12.hasNext() == false) goto L20;
        NativeAppInfo r13 = (NativeAppInfo) r12.next();     // Catch: Throwable -> L17
        ArrayList r14 = r8;
        List<Intent> r210 = r3;
        Intent r15 = createNativeAppIntent$default(INSTANCE, r13, r5, r6, r7, r33, r9, r10, r11, r37, r38, r39, LoginTargetApp.FACEBOOK, r40, r41, r42, r43, r44, r45, r46, false, FACEBOOK_SSO_LOGIN_ACTIVITY, null, 2621440, null);     // Catch: Throwable -> L14
        if (r15 == null) goto L16;
        r14.add(r15);     // Catch: Throwable -> L14
    L16:
        r5 = r29;
        r6 = r30;
        r7 = r31;
        r9 = r34;
        r10 = r35;
        r11 = r36;
        r8 = r14;
        r3 = r210;
    L14:
        th = th;
    L21:
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return r210;
    L20:
        return r8;
    L17:
        th = th;
        r210 = r3;
        goto L21
    }

    public static /* synthetic */ List createFBLoginSSOIntents$default(Context r22, String r23, Collection r24, String r25, boolean r26, boolean r27, DefaultAudience r28, String r29, String r30, boolean r31, String r32, boolean r33, boolean r34, boolean r35, String r36, String r37, String r38, String r39, String r40, int r41, Object r42) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L6;
        return null;
    L6:
        if ((r41 & 65536) == 0) goto L11;
        String r19 = "S256";
    L16:
        return createFBLoginSSOIntents(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r19, r39, r40);
    L9:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    L11:
        r19 = r38;
        goto L16
    }

    @JvmStatic
    @Nullable
    public static final Intent createInstagramIntent(@NotNull Context r29, @NotNull String r30, @NotNull Collection<String> r31, @NotNull String r32, boolean r33, boolean r34, @NotNull DefaultAudience r35, @NotNull String r36, @NotNull String r37, @Nullable String r38, boolean r39, boolean r40, boolean r41) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.h(r29, "context");     // Catch: Throwable -> L7
        Intrinsics.h(r30, "applicationId");     // Catch: Throwable -> L7
        Intrinsics.h(r31, RESULT_ARGS_PERMISSIONS);     // Catch: Throwable -> L7
        Intrinsics.h(r32, "e2e");     // Catch: Throwable -> L7
        Intrinsics.h(r35, "defaultAudience");     // Catch: Throwable -> L7
        Intrinsics.h(r36, "clientState");     // Catch: Throwable -> L7
        Intrinsics.h(r37, "authType");     // Catch: Throwable -> L7
        InstagramAppInfo r5 = new InstagramAppInfo();     // Catch: Throwable -> L7
        return validateActivityIntent(r29, createNativeAppIntent$default(INSTANCE, r5, r30, r31, r32, r34, r35, r36, r37, false, r38, r39, LoginTargetApp.INSTAGRAM, r40, r41, "", null, null, null, null, false, null, null, 3670016, null), r5);
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    private final Intent createNativeAppIntent(NativeAppInfo r8, String r9, Collection<String> r10, String r11, boolean r12, DefaultAudience r13, String r14, String r15, boolean r16, String r17, boolean r18, LoginTargetApp r19, boolean r20, boolean r21, String r22, String r23, String r24, String r25, String r26, boolean r27, String r28, String r29) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L5;
        return null;
    L5:
        if (r28 == null) goto L49;
        String r3 = r28;
    L12:
        Intent r30 = new Intent().setClassName(r8.getPackage(), r3).putExtra("client_id", r9);     // Catch: Throwable -> L9
        Intrinsics.g(r30, "Intent()\n            .se…PP_ID_KEY, applicationId)");     // Catch: Throwable -> L9
        r30.putExtra(FACEBOOK_SDK_VERSION_KEY, FacebookSdk.getSdkVersion());     // Catch: Throwable -> L9
        if (Utility.isNullOrEmpty(r10) == true) goto L16;
        r30.putExtra("scope", TextUtils.join(",", r10));     // Catch: Throwable -> L9
    L16:
        if (Utility.isNullOrEmpty(r11) == true) goto L18;
        r30.putExtra("e2e", r11);     // Catch: Throwable -> L9
    L18:
        r30.putExtra("state", r14);     // Catch: Throwable -> L9
        r30.putExtra(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, r8.getResponseType());     // Catch: Throwable -> L9
        r30.putExtra("nonce", r22);     // Catch: Throwable -> L9
        r30.putExtra(ServerProtocol.DIALOG_PARAM_RETURN_SCOPES, "true");     // Catch: Throwable -> L9
        if (r12 == false) goto L21;
        r30.putExtra(ServerProtocol.DIALOG_PARAM_DEFAULT_AUDIENCE, r13.getNativeProtocolAudience());     // Catch: Throwable -> L9
    L21:
        r30.putExtra(ServerProtocol.DIALOG_PARAM_LEGACY_OVERRIDE, FacebookSdk.getGraphApiVersion());     // Catch: Throwable -> L9
        r30.putExtra(ServerProtocol.DIALOG_PARAM_AUTH_TYPE, r15);     // Catch: Throwable -> L9
        if (r16 == false) goto L24;
        r30.putExtra(ServerProtocol.DIALOG_PARAM_FAIL_ON_LOGGED_OUT, true);     // Catch: Throwable -> L9
    L24:
        r30.putExtra(ServerProtocol.DIALOG_PARAM_MESSENGER_PAGE_ID, r17);     // Catch: Throwable -> L9
        r30.putExtra(ServerProtocol.DIALOG_PARAM_RESET_MESSENGER_STATE, r18);     // Catch: Throwable -> L9
        if (r20 == false) goto L27;
        r30.putExtra(ServerProtocol.DIALOG_PARAM_FX_APP, r19.toString());     // Catch: Throwable -> L9
    L27:
        if (r21 == false) goto L29;
        r30.putExtra(ServerProtocol.DIALOG_PARAM_SKIP_DEDUPE, true);     // Catch: Throwable -> L9
    L29:
        if (r27 == false) goto L31;
        r30.putExtra(ServerProtocol.DIALOG_PARAM_FORCE_CONFIRMATION, true);     // Catch: Throwable -> L9
    L31:
        if (r25 != null) goto L33;
    L36:
        if (r26 != null) goto L38;
    L41:
        if (r29 != null) goto L43;
    L46:
        return r30;
    L43:
        if (r29.length() == 0) goto L46;
        r30.putExtra(ServerProtocol.DIALOG_PARAM_ANDROID_SSO_CONTEXT, r29);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    L38:
        if (r26.length() == 0) goto L41;
        r30.putExtra("intent_uri_package_target", buildIntentUriFromPackage(r26));     // Catch: Throwable -> L9
        goto L41
    L33:
        if (r25.length() == 0) goto L36;
        r30.putExtra(ServerProtocol.DIALOG_HTTPS_REDIRECT_URI, r25);     // Catch: Throwable -> L9
        goto L41
    L49:
        r3 = r8.getLoginActivity();     // Catch: Throwable -> L9
        if (r3 != null) goto L12;
        return null;
    }

    static /* synthetic */ Intent createNativeAppIntent$default(NativeProtocol r26, NativeAppInfo r27, String r28, Collection r29, String r30, boolean r31, DefaultAudience r32, String r33, String r34, boolean r35, String r36, boolean r37, LoginTargetApp r38, boolean r39, boolean r40, String r41, String r42, String r43, String r44, String r45, boolean r46, String r47, String r48, int r49, Object r50) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L6;
        return null;
    L6:
        if ((r49 & 524288) == 0) goto L8;
        boolean r23 = false;
    L10:
        if ((r49 & 1048576) == 0) goto L12;
        String r24 = null;
    L14:
        if ((r49 & 2097152) == 0) goto L17;
        String r25 = null;
    L23:
        return r26.createNativeAppIntent(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r23, r24, r25);
    L20:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    L17:
        r25 = r48;
        goto L23
    L12:
        r24 = r47;
        goto L14
    L8:
        r23 = r46;
        goto L10
    }

    @JvmStatic
    @Nullable
    public static final Intent createPlatformActivityIntent(@NotNull Context r5, @Nullable String r6, @Nullable String r7, @Nullable ProtocolVersionQueryResult r8, @Nullable Bundle r9) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L19;
        return null;
    L19:
        Intrinsics.h(r5, "context");     // Catch: Throwable -> L16
        if (r8 != null) goto L8;
        return null;
    L8:
        NativeAppInfo r3 = r8.getAppInfo();     // Catch: Throwable -> L16
        if (r3 != null) goto L11;
        return null;
    L11:
        Intent r10 = validateActivityIntent(r5, new Intent().setAction(INTENT_ACTION_PLATFORM_ACTIVITY).setPackage(r3.getPackage()).addCategory("android.intent.category.DEFAULT"), r3);     // Catch: Throwable -> L16
        if (r10 != null) goto L14;
        return null;
    L14:
        setupProtocolRequestIntent(r10, r6, r7, r8.getProtocolVersion(), r9);     // Catch: Throwable -> L16
        return r10;
    L16:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent createPlatformServiceIntent(@NotNull Context r6) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L16;
        return null;
    L16:
        Intrinsics.h(r6, "context");     // Catch: Throwable -> L11
        Iterator<NativeAppInfo> r3 = facebookAppInfoList.iterator();     // Catch: Throwable -> L11
    L7:
        if (r3.hasNext() == false) goto L13;
        NativeAppInfo r4 = r3.next();     // Catch: Throwable -> L11
        Intent r5 = validateServiceIntent(r6, new Intent(INTENT_ACTION_PLATFORM_SERVICE).setPackage(r4.getPackage()).addCategory("android.intent.category.DEFAULT"), r4);     // Catch: Throwable -> L11
        if (r5 == null) goto L7;
        return r5;
    L13:
        return null;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent createProtocolResultIntent(@NotNull Intent r5, @Nullable Bundle r6, @Nullable FacebookException r7) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L19;
        return null;
    L19:
        Intrinsics.h(r5, "requestIntent");     // Catch: Throwable -> L11
        UUID r3 = getCallIdFromIntent(r5);     // Catch: Throwable -> L11
        if (r3 != null) goto L8;
        return null;
    L8:
        Intent r4 = new Intent();     // Catch: Throwable -> L11
        r4.putExtra(EXTRA_PROTOCOL_VERSION, getProtocolVersionFromIntent(r5));     // Catch: Throwable -> L11
        Bundle r8 = new Bundle();     // Catch: Throwable -> L11
        r8.putString("action_id", r3.toString());     // Catch: Throwable -> L11
        if (r7 == null) goto L13;
        r8.putBundle("error", createBundleForException(r7));     // Catch: Throwable -> L11
    L13:
        r4.putExtra(EXTRA_PROTOCOL_BRIDGE_ARGS, r8);     // Catch: Throwable -> L11
        if (r6 == null) goto L16;
        r4.putExtra(EXTRA_PROTOCOL_METHOD_RESULTS, r6);     // Catch: Throwable -> L11
    L16:
        return r4;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final List<Intent> createProxyAuthIntents(@Nullable Context r28, @NotNull String r29, @NotNull Collection<String> r30, @NotNull String r31, boolean r32, boolean r33, @NotNull DefaultAudience r34, @NotNull String r35, @NotNull String r36, boolean r37, @Nullable String r38, boolean r39, boolean r40, boolean r41, @Nullable String r42, @Nullable String r43, @Nullable String r44, @Nullable String r45, @Nullable String r46, boolean r47, @Nullable String r48) {
        List<Intent> r3 = null;
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L23;
        return null;
    L23:
        String r5 = r29;
        Intrinsics.h(r5, "applicationId");     // Catch: Throwable -> L17
        Collection<String> r6 = r30;
        Intrinsics.h(r6, RESULT_ARGS_PERMISSIONS);     // Catch: Throwable -> L17
        String r7 = r31;
        Intrinsics.h(r7, "e2e");     // Catch: Throwable -> L17
        DefaultAudience r9 = r34;
        Intrinsics.h(r9, "defaultAudience");     // Catch: Throwable -> L17
        String r10 = r35;
        Intrinsics.h(r10, "clientState");     // Catch: Throwable -> L17
        String r11 = r36;
        Intrinsics.h(r11, "authType");     // Catch: Throwable -> L17
        List<NativeAppInfo> r4 = facebookAppInfoList;     // Catch: Throwable -> L17
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L17
        Iterator<T> r12 = r4.iterator();     // Catch: Throwable -> L17
    L7:
        if (r12.hasNext() == false) goto L20;
        NativeAppInfo r13 = (NativeAppInfo) r12.next();     // Catch: Throwable -> L17
        ArrayList r14 = r8;
        List<Intent> r210 = r3;
        Intent r15 = createNativeAppIntent$default(INSTANCE, r13, r5, r6, r7, r33, r9, r10, r11, r37, r38, r39, LoginTargetApp.FACEBOOK, r40, r41, r42, r43, r44, r45, r46, r47, null, r48, 1048576, null);     // Catch: Throwable -> L14
        if (r15 == null) goto L16;
        r14.add(r15);     // Catch: Throwable -> L14
    L16:
        r5 = r29;
        r6 = r30;
        r7 = r31;
        r9 = r34;
        r10 = r35;
        r11 = r36;
        r8 = r14;
        r3 = r210;
    L14:
        th = th;
    L21:
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return r210;
    L20:
        return r8;
    L17:
        th = th;
        r210 = r3;
        goto L21
    }

    public static /* synthetic */ List createProxyAuthIntents$default(Context r24, String r25, Collection r26, String r27, boolean r28, boolean r29, DefaultAudience r30, String r31, String r32, boolean r33, String r34, boolean r35, boolean r36, boolean r37, String r38, String r39, String r40, String r41, String r42, boolean r43, String r44, int r45, Object r46) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L6;
        return null;
    L6:
        if ((r45 & 65536) == 0) goto L10;
        String r19 = "S256";
    L24:
    L8:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    L12:
        if ((r45 & 524288) == 0) goto L14;
        boolean r22 = false;
    L16:
        if ((r45 & 1048576) == 0) goto L19;
        String r23 = null;
    L20:
        return createProxyAuthIntents(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r19, r41, r42, r22, r23);
    L19:
        r23 = r44;
        goto L20
    L14:
        r22 = r43;
        goto L16
    L10:
        r19 = r40;
        goto L24
    }

    private final TreeSet<Integer> fetchAllAvailableProtocolVersionsForAppInfo(NativeAppInfo r13) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L43;
        return null;
    L43:
        TreeSet<Integer> r4 = new TreeSet();     // Catch: Throwable -> L35
        ContentResolver r5 = FacebookSdk.getApplicationContext().getContentResolver();     // Catch: Throwable -> L35
        String[] r7 = {"version"};     // Catch: Throwable -> L35
        Uri r6 = buildPlatformProviderVersionURI(r13);     // Catch: Throwable -> L35
    L10:
        th = move-exception;
        Throwable r14 = th;
        Cursor r3 = null;
    L38:
        if (r3 == null) goto L53;
        r3.close();     // Catch: Throwable -> L35
        throw r14;     // Catch: Throwable -> L35
    L53:
        throw r14;     // Catch: Throwable -> L35
    L44:
        ProviderInfo r15 = FacebookSdk.getApplicationContext().getPackageManager().resolveContentProvider(r13.getPackage() + PLATFORM_PROVIDER, 0);     // Catch: Throwable -> L10 RuntimeException -> L12
    L16:
        if (r15 != null) goto L49;
        Cursor r16 = null;
    L33:
        if (r16 == null) goto L37;
        r16.close();     // Catch: Throwable -> L35
    L37:
        return r4;
    L49:
        r16 = r5.query(r6, r7, null, null, null);     // Catch: Throwable -> L10 IllegalArgumentException -> L20 SecurityException -> L22 NullPointerException -> L23
    L25:
        if (r16 == null) goto L33;
    L47:
    L30:
        th = move-exception;
        r3 = r16;
        r14 = th;
        goto L38
    L27:
        if (r16.moveToNext() == false) goto L33;
        r4.add(Integer.valueOf(r16.getInt(r16.getColumnIndex("version"))));     // Catch: Throwable -> L30
        goto L47
    L23:
        Log.e(TAG, "Failed to query content resolver.");     // Catch: Throwable -> L10
    L21:
        r16 = null;
    L20:
        Log.e(TAG, "Failed to query content resolver.");     // Catch: Throwable -> L10
    L22:
        Log.e(TAG, "Failed to query content resolver.");     // Catch: Throwable -> L10
        goto L21
    L12:
        e = move-exception;
        Log.e(TAG, "Failed to query content resolver.", e);     // Catch: Throwable -> L10
        r15 = null;
    L35:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Bundle getBridgeArgumentsFromIntent(@NotNull Intent r3) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.h(r3, "intent");     // Catch: Throwable -> L10
        if (isVersionCompatibleWithBucketedIntent(getProtocolVersionFromIntent(r3)) == true) goto L8;
        return null;
    L8:
        return r3.getBundleExtra(EXTRA_PROTOCOL_BRIDGE_ARGS);
    L10:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final UUID getCallIdFromIntent(@Nullable Intent r6) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L5;
        return null;
    L5:
        if (r6 != null) goto L24;
        return null;
    L24:
    L12:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    L8:
        if (isVersionCompatibleWithBucketedIntent(getProtocolVersionFromIntent(r6)) == false) goto L15;
        Bundle r7 = r6.getBundleExtra(EXTRA_PROTOCOL_BRIDGE_ARGS);     // Catch: Throwable -> L12
        if (r7 == null) goto L14;
        String r8 = r7.getString("action_id");     // Catch: Throwable -> L12
    L16:
        if (r8 != null) goto L25;
    L21:
        return null;
    L25:
        return UUID.fromString(r8);
    L19:
        e = move-exception;
        Utility.logd(TAG, "Failed to parse call ID from string: " + r8, e);     // Catch: Throwable -> L12
        goto L21
    L14:
        r8 = null;
        goto L16
    L15:
        r8 = r6.getStringExtra(EXTRA_PROTOCOL_CALL_ID);     // Catch: Throwable -> L12
        goto L16
    }

    @JvmStatic
    @Nullable
    public static final Bundle getErrorDataFromResultIntent(@NotNull Intent r3) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.h(r3, "resultIntent");     // Catch: Throwable -> L12
        if (isErrorResult(r3) == true) goto L8;
        return null;
    L8:
        Bundle r4 = getBridgeArgumentsFromIntent(r3);     // Catch: Throwable -> L12
        if (r4 == null) goto L15;
        return r4.getBundle("error");
    L15:
        return r3.getExtras();
    L12:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final FacebookException getExceptionFromErrorData(@Nullable Bundle r5) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L5;
        return null;
    L5:
        if (r5 != null) goto L24;
        return null;
    L24:
        String r3 = r5.getString(BRIDGE_ARG_ERROR_TYPE);     // Catch: Throwable -> L10
        if (r3 != null) goto L12;
        r3 = r5.getString(STATUS_ERROR_TYPE);     // Catch: Throwable -> L10
    L12:
        String r4 = r5.getString(BRIDGE_ARG_ERROR_DESCRIPTION);     // Catch: Throwable -> L10
        if (r4 != null) goto L15;
        r4 = r5.getString(STATUS_ERROR_DESCRIPTION);     // Catch: Throwable -> L10
    L15:
        if (r3 == null) goto L21;
        if (StringsKt.L(r3, ERROR_USER_CANCELED, true) == false) goto L21;
        return new FacebookOperationCanceledException(r4);
    L21:
        return new FacebookException(r4);
    L10:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final ProtocolVersionQueryResult getLatestAvailableProtocolVersionForAction(@NotNull String r3, @NotNull int[] r4) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L14;
        return null;
    L14:
        Intrinsics.h(r3, "action");     // Catch: Throwable -> L8
        Intrinsics.h(r4, "versionSpec");     // Catch: Throwable -> L8
        List<NativeAppInfo> r5 = actionToAppInfoMap.get(r3);     // Catch: Throwable -> L8
        if (r5 != null) goto L10;
        r5 = CollectionsKt.n();     // Catch: Throwable -> L8
    L10:
        return INSTANCE.getLatestAvailableProtocolVersionForAppInfoList(r5, r4);
    L8:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    private final ProtocolVersionQueryResult getLatestAvailableProtocolVersionForAppInfoList(List<? extends NativeAppInfo> r5, int[] r6) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L22;
        return null;
    L22:
        updateAllAvailableProtocolVersionsAsync();     // Catch: Throwable -> L9
        if (r5 == null) goto L8;
        Iterator<? extends NativeAppInfo> r7 = r5.iterator();     // Catch: Throwable -> L9
    L13:
        if (r7.hasNext() == false) goto L19;
        NativeAppInfo r3 = r7.next();     // Catch: Throwable -> L9
        int r4 = computeLatestAvailableVersionFromVersionSpec(r3.getAvailableVersions(), getLatestKnownVersion(), r6);     // Catch: Throwable -> L9
        if (r4 == (-1)) goto L13;
        return ProtocolVersionQueryResult.Companion.create(r3, r4);
    L19:
        return ProtocolVersionQueryResult.Companion.createEmpty();
    L8:
        return ProtocolVersionQueryResult.Companion.createEmpty();
    L9:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    }

    @JvmStatic
    public static final int getLatestAvailableProtocolVersionForService(int r4) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L10;
        return 0;
    L10:
        return INSTANCE.getLatestAvailableProtocolVersionForAppInfoList(facebookAppInfoList, new int[]{r4}).getProtocolVersion();
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return 0;
    }

    @JvmStatic
    public static final int getLatestKnownVersion() {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L10;
        return 0;
    L10:
        return KNOWN_PROTOCOL_VERSIONS[0].intValue();
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return 0;
    }

    @JvmStatic
    @Nullable
    public static final Bundle getMethodArgumentsFromIntent(@NotNull Intent r3) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L15;
        return null;
    L15:
        Intrinsics.h(r3, "intent");     // Catch: Throwable -> L9
        if (isVersionCompatibleWithBucketedIntent(getProtocolVersionFromIntent(r3)) == true) goto L12;
        return r3.getExtras();
    L12:
        return r3.getBundleExtra(EXTRA_PROTOCOL_METHOD_ARGS);
    L9:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    public static final int getProtocolVersionFromIntent(@NotNull Intent r3) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L10;
        return 0;
    L10:
        Intrinsics.h(r3, "intent");     // Catch: Throwable -> L7
        return r3.getIntExtra(EXTRA_PROTOCOL_VERSION, 0);
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return 0;
    }

    @JvmStatic
    @Nullable
    public static final Bundle getSuccessResultsFromIntent(@NotNull Intent r3) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L16;
        return null;
    L16:
        Intrinsics.h(r3, "resultIntent");     // Catch: Throwable -> L11
        int r4 = getProtocolVersionFromIntent(r3);     // Catch: Throwable -> L11
        Bundle r5 = r3.getExtras();     // Catch: Throwable -> L11
        if (isVersionCompatibleWithBucketedIntent(r4) == false) goto L13;
        if (r5 == null) goto L13;
        return r5.getBundle(EXTRA_PROTOCOL_METHOD_RESULTS);
    L13:
        return r5;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    public static final boolean isErrorResult(@NotNull Intent r3) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L15;
        return false;
    L15:
        Intrinsics.h(r3, "resultIntent");     // Catch: Throwable -> L9
        Bundle r4 = getBridgeArgumentsFromIntent(r3);     // Catch: Throwable -> L9
        if (r4 == null) goto L12;
        return r4.containsKey("error");
    L12:
        return r3.hasExtra(STATUS_ERROR_TYPE);
    L9:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return false;
    }

    @JvmStatic
    public static final boolean isVersionCompatibleWithBucketedIntent(int r4) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L15;
        return false;
    L15:
        if (ArraysKt.X(KNOWN_PROTOCOL_VERSIONS, Integer.valueOf(r4)) == true) goto L8;
    L11:
        return false;
    L8:
        if (r4 < 20140701) goto L11;
        return true;
    L12:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return false;
    }

    @JvmStatic
    public static final void setupProtocolRequestIntent(@NotNull Intent r5, @Nullable String r6, @Nullable String r7, int r8, @Nullable Bundle r9) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == true) goto L24;
        Intrinsics.h(r5, "intent");     // Catch: Throwable -> L10
        String r3 = FacebookSdk.getApplicationId();     // Catch: Throwable -> L10
        String r4 = FacebookSdk.getApplicationName();     // Catch: Throwable -> L10
        r5.putExtra(EXTRA_PROTOCOL_VERSION, r8).putExtra(EXTRA_PROTOCOL_ACTION, r7).putExtra(EXTRA_APPLICATION_ID, r3);     // Catch: Throwable -> L10
        if (isVersionCompatibleWithBucketedIntent(r8) == false) goto L14;
        Bundle r10 = new Bundle();     // Catch: Throwable -> L10
        r10.putString("action_id", r6);     // Catch: Throwable -> L10
        Utility.putNonEmptyString(r10, BRIDGE_ARG_APP_NAME_STRING, r4);     // Catch: Throwable -> L10
        r5.putExtra(EXTRA_PROTOCOL_BRIDGE_ARGS, r10);     // Catch: Throwable -> L10
        if (r9 != null) goto L12;
        r9 = new Bundle();     // Catch: Throwable -> L10
    L12:
        r5.putExtra(EXTRA_PROTOCOL_METHOD_ARGS, r9);     // Catch: Throwable -> L10
        return;
    L14:
        r5.putExtra(EXTRA_PROTOCOL_CALL_ID, r6);     // Catch: Throwable -> L10
        if (Utility.isNullOrEmpty(r4) == true) goto L17;
        r5.putExtra(EXTRA_APPLICATION_NAME, r4);     // Catch: Throwable -> L10
    L17:
        if (r9 == null) goto L23;
        r5.putExtras(r9);     // Catch: Throwable -> L10
        return;
    L23:
        return;
    L10:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return;
    }

    @JvmStatic
    public static final void updateAllAvailableProtocolVersionsAsync() {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == true) goto L15;
    L10:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return;
    L6:
        if (protocolVersionsAsyncUpdating.compareAndSet(false, true) == true) goto L8;
        return;
    L8:
        FacebookSdk.getExecutor().execute(new l());     // Catch: Throwable -> L10
        return;
    }

    private static final void updateAllAvailableProtocolVersionsAsync$lambda$2() {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L21;
        return;
    L21:
        Iterator<NativeAppInfo> r3 = facebookAppInfoList.iterator();     // Catch: Throwable -> L11
    L8:
        if (r3.hasNext() == false) goto L13;
        r3.next().fetchAvailableVersions(true);     // Catch: Throwable -> L11
    L13:
        protocolVersionsAsyncUpdating.set(false);     // Catch: Throwable -> L15
        return;
    L11:
        th = move-exception;
        protocolVersionsAsyncUpdating.set(false);     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
    }

    @JvmStatic
    @Nullable
    public static final Intent validateActivityIntent(@NotNull Context r3, @Nullable Intent r4, @Nullable NativeAppInfo r5) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.h(r3, "context");     // Catch: Throwable -> L15
        if (r4 != null) goto L8;
        return null;
    L8:
        ResolveInfo r6 = r3.getPackageManager().resolveActivity(r4, 0);     // Catch: Throwable -> L15
        if (r6 != null) goto L11;
        return null;
    L11:
        String r7 = r6.activityInfo.packageName;     // Catch: Throwable -> L15
        Intrinsics.g(r7, "resolveInfo.activityInfo.packageName");     // Catch: Throwable -> L15
        if (FacebookSignatureValidator.validateSignature(r3, r7) == true) goto L14;
        return null;
    L14:
        return r4;
    L15:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent validateServiceIntent(@NotNull Context r3, @Nullable Intent r4, @Nullable NativeAppInfo r5) {
        if (CrashShieldHandler.isObjectCrashing(NativeProtocol.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.h(r3, "context");     // Catch: Throwable -> L15
        if (r4 != null) goto L8;
        return null;
    L8:
        ResolveInfo r6 = r3.getPackageManager().resolveService(r4, 0);     // Catch: Throwable -> L15
        if (r6 != null) goto L11;
        return null;
    L11:
        String r7 = r6.serviceInfo.packageName;     // Catch: Throwable -> L15
        Intrinsics.g(r7, "resolveInfo.serviceInfo.packageName");     // Catch: Throwable -> L15
        if (FacebookSignatureValidator.validateSignature(r3, r7) == true) goto L14;
        return null;
    L14:
        return r4;
    L15:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, NativeProtocol.class);
        return null;
    }
}
