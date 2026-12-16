package com.facebook.appevents;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/facebook/appevents/ParameterClassification;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CustomData", "OperationalData", "CustomAndOperationalData", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum ParameterClassification extends Enum<ParameterClassification> {
    private static final /* synthetic */ ParameterClassification[] $VALUES = null;
    public static final ParameterClassification CustomAndOperationalData = null;
    public static final ParameterClassification CustomData = null;
    public static final ParameterClassification OperationalData = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ ParameterClassification[] $values() {
        return new ParameterClassification[]{CustomData, OperationalData, CustomAndOperationalData};
    }

    static {
        CustomData = new ParameterClassification("CustomData", 0, "custom_data");
        OperationalData = new ParameterClassification("OperationalData", 1, "operational_data");
        CustomAndOperationalData = new ParameterClassification("CustomAndOperationalData", 2, "custom_and_operational_data");
        $VALUES = $values();
    }

    private ParameterClassification(String r3, int r4, String r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static ParameterClassification valueOf(String r3) {
        return (ParameterClassification) Enum.valueOf(ParameterClassification.class, r3);
    }

    public static ParameterClassification[] values() {
        return (ParameterClassification[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
