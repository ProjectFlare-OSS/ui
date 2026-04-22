package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.ii1;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.tc4;
import defpackage.tm3;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;
import defpackage.yc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperColorOs6 extends SliderMaster implements mi1 {
    public static final /* synthetic */ int i0 = 0;
    public o44 d0;
    public rn2 e0;
    public AppCompatImageView f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperColorOs6(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    @Override // defpackage.mi1
    public final void a(int i, boolean z) {
        super.a(i, z);
        m();
    }

    public rn2 getPanelActions() {
        return this.e0;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return this;
    }

    public final AppCompatImageView getToggleBtn() {
        AppCompatImageView appCompatImageView = this.f0;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        um1.w("toggleBtn");
        throw null;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.d0;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    public final void m() {
        int i = -1;
        if (getHeight() - ((getProgress() / 100.0f) * getHeight()) <= getToggleBtn().getY() + (getToggleBtn().getHeight() / 2) ? x60.c(this.g0) > 0.4d : x60.c(this.h0) > 0.4d) {
            i = -16777216;
        }
        getToggleBtn().setImageTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        f();
        setProgressChangedListener(new tc4(3, this));
        View viewFindViewById = findViewById(R.id.color_os_toggle_mute_btn);
        viewFindViewById.getClass();
        setToggleBtn((AppCompatImageView) viewFindViewById);
        post(new yc4(4, this));
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.g0 = v50Var.b;
        super.setAccentColorData(v50Var);
        m();
    }

    public final void setExternalSliderListener(om3 om3Var) {
        om3Var.getClass();
        setSliderListener(om3Var);
    }

    public void setPanelActions(rn2 rn2Var) {
        this.e0 = rn2Var;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        setProgressBackgroundColor(i);
        m();
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        getToggleBtn().setImageResource(i);
    }

    public final void setToggleBtn(AppCompatImageView appCompatImageView) {
        appCompatImageView.getClass();
        this.f0 = appCompatImageView;
    }

    public void setType(o44 o44Var) {
        this.d0 = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperColorOs6(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperColorOs6(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperColorOs6(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
