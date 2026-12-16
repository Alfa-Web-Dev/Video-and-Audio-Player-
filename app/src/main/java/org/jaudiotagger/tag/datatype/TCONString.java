package org.jaudiotagger.tag.datatype;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class TCONString extends TextEncodedStringSizeTerminated {
    private boolean isNullSeperateMultipleValues;

    public TCONString(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.isNullSeperateMultipleValues = true;
    }

    public static List<String> splitV23(String r3) {
        List<String> r4 = Arrays.asList(r3.replaceAll("(\\(\\d+\\)|\\(RX\\)|\\(CR\\)\\w*)", "$1\u0000").split(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR));
        if (r4.size() != 0) goto L6;
        ArrayList r5 = new ArrayList(1);
        r5.add("");
        return r5;
    L6:
        return r4;
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated
    public void addValue(String r4) {
        if (isNullSeperateMultipleValues() == false) goto L7;
        setValue(this.value + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR + r4);
        return;
    L7:
        if (r4.startsWith("(") == false) goto L10;
        setValue(this.value + r4);
        return;
    L10:
        setValue(this.value + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR + r4);
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated, org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof TCONString) == true) goto L8;
        return false;
    L8:
        if (super.equals(r3) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated
    public int getNumberOfValues() {
        return getValues().size();
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated
    public String getValueAtIndex(int r3) {
        return getValues().get(r3);
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated
    public String getValueWithoutTrailingNull() {
        List<String> r3 = getValues();
        StringBuffer r4 = new StringBuffer();
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L9;
        if (r5 == 0) goto L7;
        r4.append(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
    L7:
        r4.append(r3.get(r5));
        r5 = r5 + 1;
        goto L4
    L9:
        return r4.toString();
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated
    public List<String> getValues() {
        if (isNullSeperateMultipleValues() == false) goto L7;
        return TextEncodedStringSizeTerminated.splitByNullSeperator((String) this.value);
    L7:
        return splitV23((String) this.value);
    }

    public boolean isNullSeperateMultipleValues() {
        return this.isNullSeperateMultipleValues;
    }

    public void setNullSeperateMultipleValues(boolean r3) {
        this.isNullSeperateMultipleValues = r3;
    }

    public TCONString(TCONString r3) {
        super(r3);
        this.isNullSeperateMultipleValues = true;
    }
}
