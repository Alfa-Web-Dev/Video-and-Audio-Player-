package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public class VGuideline extends Guideline {
    public VGuideline(String r3) {
        super(r3);
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.VERTICAL_GUIDELINE));
    }

    public VGuideline(String r3, String r4) {
        super(r3);
        this.config = r4;
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.VERTICAL_GUIDELINE));
        this.configMap = convertConfigToMap();
    }
}
