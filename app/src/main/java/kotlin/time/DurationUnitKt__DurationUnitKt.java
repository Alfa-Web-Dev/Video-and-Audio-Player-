package kotlin.time;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlin/time/DurationUnit;", "", "f", "(Lkotlin/time/DurationUnit;)Ljava/lang/String;", "shortName", "e", "(Ljava/lang/String;)Lkotlin/time/DurationUnit;", "", "isoChar", "", "isTimeComponent", "d", "(CZ)Lkotlin/time/DurationUnit;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/time/DurationUnitKt")
class DurationUnitKt__DurationUnitKt extends DurationUnitKt__DurationUnitJvmKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f91012a = null;

        static {
            int[] r3 = new int[DurationUnit.values().length];
            r3[DurationUnit.f91001b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r3[DurationUnit.f91002c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r3[DurationUnit.f91003d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r3[DurationUnit.f91004e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r3[DurationUnit.f91005f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r3[DurationUnit.f91006g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r3[DurationUnit.f91007h.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            f91012a = r3;
        }
    }

    public static final DurationUnit d(char r3, boolean r4) {
        if (r4 == true) goto L10;
        if (r3 != 'D') goto L8;
        return DurationUnit.f91007h;
    L8:
        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + r3);
    L10:
        if (r3 == 'H') goto L22;
        if (r3 == 'M') goto L20;
        if (r3 != 'S') goto L18;
        return DurationUnit.f91004e;
    L18:
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + r3);
    L20:
        return DurationUnit.f91005f;
    L22:
        return DurationUnit.f91006g;
    }

    public static final DurationUnit e(String r3) {
        Intrinsics.h(r3, "shortName");
        int r4 = r3.hashCode();
        if (r4 == 100) goto L41;
        if (r4 == 104) goto L37;
        if (r4 == 109) goto L33;
        if (r4 == 115) goto L29;
        if (r4 == 3494) goto L25;
        if (r4 == 3525) goto L21;
        if (r4 != 3742) goto L45;
        if (r3.equals("us") == false) goto L45;
        return DurationUnit.f91002c;
    L45:
        throw new IllegalArgumentException("Unknown duration unit short name: " + r3);
    L21:
        if (r3.equals("ns") == false) goto L45;
        return DurationUnit.f91001b;
    L25:
        if (r3.equals("ms") == false) goto L45;
        return DurationUnit.f91003d;
    L29:
        if (r3.equals(CmcdData.STREAMING_FORMAT_SS) == false) goto L45;
        return DurationUnit.f91004e;
    L33:
        if (r3.equals(CmcdData.OBJECT_TYPE_MANIFEST) == false) goto L45;
        return DurationUnit.f91005f;
    L37:
        if (r3.equals(CmcdData.STREAMING_FORMAT_HLS) == false) goto L45;
        return DurationUnit.f91006g;
    L41:
        if (r3.equals("d") == false) goto L45;
        return DurationUnit.f91007h;
    }

    public static final String f(DurationUnit r3) {
        Intrinsics.h(r3, "<this>");
        switch(WhenMappings.f91012a[r3.ordinal()]) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return "d";
    L8:
        return CmcdData.STREAMING_FORMAT_HLS;
    L10:
        return CmcdData.OBJECT_TYPE_MANIFEST;
    L12:
        return CmcdData.STREAMING_FORMAT_SS;
    L14:
        return "ms";
    L16:
        return "us";
    L18:
        return "ns";
    L5:
        throw new IllegalStateException(("Unknown unit: " + r3).toString());
    }
}
