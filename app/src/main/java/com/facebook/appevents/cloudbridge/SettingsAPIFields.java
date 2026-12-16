package com.facebook.appevents.cloudbridge;

import kotlin.Metadata;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/appevents/cloudbridge/SettingsAPIFields;", "", "rawValue", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", DataTypes.OBJ_URL, "ENABLED", "DATASETID", "ACCESSKEY", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum SettingsAPIFields extends Enum<SettingsAPIFields> {
    private static final /* synthetic */ SettingsAPIFields[] $VALUES = null;
    public static final SettingsAPIFields ACCESSKEY = null;
    public static final SettingsAPIFields DATASETID = null;
    public static final SettingsAPIFields ENABLED = null;
    public static final SettingsAPIFields URL = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ SettingsAPIFields[] $values() {
        return new SettingsAPIFields[]{URL, ENABLED, DATASETID, ACCESSKEY};
    }

    static {
        URL = new SettingsAPIFields(DataTypes.OBJ_URL, 0, "endpoint");
        ENABLED = new SettingsAPIFields("ENABLED", 1, "is_enabled");
        DATASETID = new SettingsAPIFields("DATASETID", 2, "dataset_id");
        ACCESSKEY = new SettingsAPIFields("ACCESSKEY", 3, "access_key");
        $VALUES = $values();
    }

    private SettingsAPIFields(String r3, int r4, String r5) {
        super(r3, r4);
        this.rawValue = r5;
    }

    public static SettingsAPIFields valueOf(String r3) {
        return (SettingsAPIFields) Enum.valueOf(SettingsAPIFields.class, r3);
    }

    public static SettingsAPIFields[] values() {
        return (SettingsAPIFields[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
