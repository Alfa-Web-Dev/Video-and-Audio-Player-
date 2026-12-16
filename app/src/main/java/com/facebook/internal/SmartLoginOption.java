package com.facebook.internal;

import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/internal/SmartLoginOption;", "", "value", "", "(Ljava/lang/String;IJ)V", "getValue", "()J", "None", "Enabled", "RequireConfirm", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum SmartLoginOption extends Enum<SmartLoginOption> {
    private static final /* synthetic */ SmartLoginOption[] $VALUES = null;

    @NotNull
    private static final EnumSet<SmartLoginOption> ALL = null;

    @NotNull
    public static final Companion Companion = null;
    public static final SmartLoginOption Enabled = null;
    public static final SmartLoginOption None = null;
    public static final SmartLoginOption RequireConfirm = null;
    private final long value;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/facebook/internal/SmartLoginOption$Companion;", "", "()V", "ALL", "Ljava/util/EnumSet;", "Lcom/facebook/internal/SmartLoginOption;", "parseOptions", "bitmask", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EnumSet<SmartLoginOption> parseOptions(long r8) {
            EnumSet<SmartLoginOption> r3 = EnumSet.noneOf(SmartLoginOption.class);
            Iterator r4 = SmartLoginOption.access$getALL$cp().iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            SmartLoginOption r5 = (SmartLoginOption) r4.next();
            if ((r5.getValue() & r8) == 0) goto L4;
            r3.add(r5);
            goto L4
        L8:
            Intrinsics.g(r3, "result");
            return r3;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SmartLoginOption[] $values() {
        return new SmartLoginOption[]{None, Enabled, RequireConfirm};
    }

    static {
        None = new SmartLoginOption("None", 0, 0);
        Enabled = new SmartLoginOption("Enabled", 1, 1);
        RequireConfirm = new SmartLoginOption("RequireConfirm", 2, 2);
        $VALUES = $values();
        Companion = new Companion(null);
        EnumSet<SmartLoginOption> r3 = EnumSet.allOf(SmartLoginOption.class);
        Intrinsics.g(r3, "allOf(SmartLoginOption::class.java)");
        ALL = r3;
    }

    private SmartLoginOption(String r3, int r4, long r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static final /* synthetic */ EnumSet access$getALL$cp() {
        return ALL;
    }

    @JvmStatic
    @NotNull
    public static final EnumSet<SmartLoginOption> parseOptions(long r3) {
        return Companion.parseOptions(r3);
    }

    public static SmartLoginOption valueOf(String r3) {
        return (SmartLoginOption) Enum.valueOf(SmartLoginOption.class, r3);
    }

    public static SmartLoginOption[] values() {
        return (SmartLoginOption[]) $VALUES.clone();
    }

    public final long getValue() {
        return this.value;
    }
}
