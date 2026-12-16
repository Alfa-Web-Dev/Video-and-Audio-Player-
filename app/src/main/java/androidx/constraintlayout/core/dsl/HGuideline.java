package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
class HGuideline extends Guideline {
    public HGuideline(String r3) {
        super(r3);
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.HORIZONTAL_GUIDELINE));
    }

    public HGuideline(String r3, String r4) {
        super(r3);
        this.config = r4;
        this.type = new Helper.HelperType(Helper.typeMap.get(Helper.Type.HORIZONTAL_GUIDELINE));
        this.configMap = convertConfigToMap();
    }
}
