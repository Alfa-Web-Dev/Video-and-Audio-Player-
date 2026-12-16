package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class SearchSuggestionListItemForRecyclerviewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f75895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f75896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75897c;

    private SearchSuggestionListItemForRecyclerviewBinding(LinearLayout r3, ImageView r4, TextView r5) {
        this.f75895a = r3;
        this.f75896b = r4;
        this.f75897c = r5;
    }

    public static SearchSuggestionListItemForRecyclerviewBinding a(View r3) {
        int r4 = R.id.put_in_search_box;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.suggest;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new SearchSuggestionListItemForRecyclerviewBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static SearchSuggestionListItemForRecyclerviewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.search_suggestion_list_item_for_recyclerview, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f75895a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
