package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import defpackage.pl0;
import defpackage.t83;
import defpackage.um1;
import defpackage.x60;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperOneUiVert extends WrapperOneUi {
    public AppCompatImageView w;
    public CardView x;
    public final float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperOneUiVert(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.y = context.getResources().getDimension(R.dimen.elevation_volume_panel);
    }

    public final AppCompatImageView getExpandBtn() {
        AppCompatImageView appCompatImageView = this.w;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        um1.w("expandBtn");
        throw null;
    }

    @Override // com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.expand_btn);
        viewFindViewById.getClass();
        setExpandBtn((AppCompatImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.wrapper_card);
        viewFindViewById2.getClass();
        this.x = (CardView) viewFindViewById2;
    }

    @Override // com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi, defpackage.mi1
    public void setCornerRadius(float f) {
        CardView cardView = this.x;
        if (cardView != null) {
            cardView.setRadius(f);
        } else {
            um1.w("wrapperCard");
            throw null;
        }
    }

    public final void setExpandBtn(AppCompatImageView appCompatImageView) {
        appCompatImageView.getClass();
        this.w = appCompatImageView;
    }

    @Override // com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi, defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        CardView cardView = this.x;
        if (cardView == null) {
            um1.w("wrapperCard");
            throw null;
        }
        t83.D(cardView, i, this.y);
        getExpandBtn().setImageTintList(ColorStateList.valueOf(x60.c((x60.c(i) > 0.2d ? 1 : (x60.c(i) == 0.2d ? 0 : -1)) > 0 ? x60.b(i, 0.1f, -16777216) : x60.b(i, 0.1f, -1)) > 0.4d ? -16777216 : -1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperOneUiVert(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperOneUiVert(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperOneUiVert(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
