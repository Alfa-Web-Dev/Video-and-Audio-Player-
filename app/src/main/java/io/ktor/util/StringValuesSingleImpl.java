package io.ktor.util;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001b\u001a\u00020\u00192\u001e\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0010R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lio/ktor/util/StringValuesSingleImpl;", "Lio/ktor/util/StringValues;", "", "name", "", "a", "(Ljava/lang/String;)Ljava/util/List;", "", "", "d", "()Ljava/util/Set;", "", "isEmpty", "()Z", "names", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function2;", "", "body", "c", "(Lkotlin/jvm/functions/Function2;)V", "get", "(Ljava/lang/String;)Ljava/lang/String;", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "caseInsensitiveName", "Ljava/lang/String;", "e", "Ljava/util/List;", "f", "()Ljava/util/List;", "values", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class StringValuesSingleImpl implements StringValues {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f83943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f83944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f83945e;

    @Override // io.ktor.util.StringValues
    public List a(String r3) {
        Intrinsics.h(r3, "name");
        if (StringsKt.L(this.f83944d, r3, b()) == true) goto L5;
        return null;
    L5:
        return this.f83945e;
    }

    @Override // io.ktor.util.StringValues
    public boolean b() {
        return this.f83943c;
    }

    @Override // io.ktor.util.StringValues
    public void c(Function2 r3) {
        Intrinsics.h(r3, "body");
        r3.invoke(this.f83944d, this.f83945e);
    }

    @Override // io.ktor.util.StringValues
    public Set d() {
        return SetsKt.d(new StringValuesSingleImpl$entries$1(this));
    }

    public final String e() {
        return this.f83944d;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof StringValues) == true) goto L8;
        return false;
    L8:
        StringValues r5 = (StringValues) r4;
        if (b() == r5.b()) goto L12;
        return false;
    L12:
        return StringValuesKt.a(d(), r5.d());
    }

    public final List f() {
        return this.f83945e;
    }

    @Override // io.ktor.util.StringValues
    public String get(String r3) {
        Intrinsics.h(r3, "name");
        if (StringsKt.L(r3, this.f83944d, b()) == true) goto L5;
        return null;
    L5:
        return (String) kotlin.collections.CollectionsKt.t0(this.f83945e);
    }

    public int hashCode() {
        return StringValuesKt.b(d(), Boolean.hashCode(b()) * 31);
    }

    @Override // io.ktor.util.StringValues
    public boolean isEmpty() {
        return false;
    }

    @Override // io.ktor.util.StringValues
    public Set names() {
        return SetsKt.d(this.f83944d);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("StringValues(case=");
        r3.append(!b());
        r3.append(") ");
        r3.append(d());
        return r3.toString();
    }
}
