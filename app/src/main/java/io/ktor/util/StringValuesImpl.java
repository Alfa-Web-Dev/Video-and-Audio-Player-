package io.ktor.util;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00150\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J/\u0010\u001a\u001a\u00020\u00182\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010\u0014R,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lio/ktor/util/StringValuesImpl;", "Lio/ktor/util/StringValues;", "", "caseInsensitiveName", "", "", "", "values", "<init>", "(ZLjava/util/Map;)V", "name", "e", "(Ljava/lang/String;)Ljava/util/List;", "get", "(Ljava/lang/String;)Ljava/lang/String;", "a", "", "names", "()Ljava/util/Set;", "isEmpty", "()Z", "", "d", "Lkotlin/Function2;", "", "body", "c", "(Lkotlin/jvm/functions/Function2;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "getValues", "()Ljava/util/Map;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class StringValuesImpl implements StringValues {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f83937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f83938d;

    public StringValuesImpl(boolean r7, Map r8) {
        Intrinsics.h(r8, "values");
        this.f83937c = r7;
        if (r7 == false) goto L5;
        Map r9 = CollectionsKt.a();
    L6:
        Iterator r10 = r8.entrySet().iterator();
    L8:
        if (r10.hasNext() == false) goto L13;
        Map.Entry r3 = (Map.Entry) r10.next();
        String r4 = (String) r3.getKey();
        List r5 = (List) r3.getValue();
        int r6 = r5.size();
        ArrayList r11 = new ArrayList(r6);
        int r12 = 0;
    L10:
        if (r12 >= r6) goto L12;
        r11.add((String) r5.get(r12));
        r12 = r12 + 1;
        goto L10
    L12:
        r9.put(r4, r11);
        goto L8
    L13:
        this.f83938d = r9;
        return;
    L5:
        r9 = new LinkedHashMap();
        goto L6
    }

    private final List e(String r3) {
        return (List) this.f83938d.get(r3);
    }

    @Override // io.ktor.util.StringValues
    public List a(String r3) {
        Intrinsics.h(r3, "name");
        return e(r3);
    }

    @Override // io.ktor.util.StringValues
    public final boolean b() {
        return this.f83937c;
    }

    @Override // io.ktor.util.StringValues
    public void c(Function2 r4) {
        Intrinsics.h(r4, "body");
        Iterator r3 = this.f83938d.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r3.next();
        r4.invoke((String) r5.getKey(), (List) r5.getValue());
        goto L4
    }

    @Override // io.ktor.util.StringValues
    public Set d() {
        return CollectionsJvmKt.a(this.f83938d.entrySet());
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof StringValues) == true) goto L8;
        return false;
    L8:
        StringValues r5 = (StringValues) r4;
        if (this.f83937c == r5.b()) goto L12;
        return false;
    L12:
        return StringValuesKt.a(d(), r5.d());
    }

    @Override // io.ktor.util.StringValues
    public String get(String r3) {
        Intrinsics.h(r3, "name");
        List r4 = e(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return (String) kotlin.collections.CollectionsKt.t0(r4);
    }

    public int hashCode() {
        return StringValuesKt.b(d(), Boolean.hashCode(this.f83937c) * 31);
    }

    @Override // io.ktor.util.StringValues
    public boolean isEmpty() {
        return this.f83938d.isEmpty();
    }

    @Override // io.ktor.util.StringValues
    public Set names() {
        return CollectionsJvmKt.a(this.f83938d.keySet());
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("StringValues(case=");
        r3.append(!this.f83937c);
        r3.append(") ");
        r3.append(d());
        return r3.toString();
    }

    public /* synthetic */ StringValuesImpl(boolean r3, Map r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = MapsKt.j();
    L8:
        this(r3, r4);
    }
}
