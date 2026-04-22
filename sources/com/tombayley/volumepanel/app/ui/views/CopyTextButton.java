package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import defpackage.o4;
import defpackage.pl0;
import defpackage.se0;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class CopyTextButton extends CardView {
    public AppCompatTextView g;

    public /* synthetic */ CopyTextButton(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.copy_textview);
        viewFindViewById.getClass();
        this.g = (AppCompatTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.copy_btn);
        viewFindViewById2.getClass();
    }

    public final void setOnCopyListener(se0 se0Var) {
        se0Var.getClass();
        setOnClickListener(new o4(9, se0Var, this));
    }

    public final void setText(String str) {
        str.getClass();
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setText(str);
        } else {
            um1.w("textView");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CopyTextButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyTextButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CopyTextButton(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
