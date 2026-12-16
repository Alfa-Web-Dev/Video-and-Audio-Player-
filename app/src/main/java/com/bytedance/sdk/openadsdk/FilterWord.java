package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FilterWord {
    private boolean lej;
    private String nf;
    private String qam;
    private List<FilterWord> sh;

    public FilterWord(String r3, String r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public void addOption(FilterWord r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.sh != null) goto L7;
        this.sh = new ArrayList();
    L7:
        this.sh.add(r3);
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof FilterWord) == false) goto L10;
        FilterWord r4 = (FilterWord) r3;
        if (r4.getId().equals(getId()) == true) goto L7;
        return false;
    L7:
        if (r4.getName().equals(getName()) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public String getId() {
        return this.qam;
    }

    public boolean getIsSelected() {
        return this.lej;
    }

    public String getName() {
        return this.nf;
    }

    public List<FilterWord> getOptions() {
        return this.sh;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> r3 = this.sh;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.qam) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(this.nf) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void setId(String r3) {
        this.qam = r3;
    }

    public void setIsSelected(boolean r3) {
        this.lej = r3;
    }

    public void setName(String r3) {
        this.nf = r3;
    }

    public FilterWord() {
    }
}
