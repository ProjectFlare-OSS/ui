package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.an3;
import defpackage.d55;
import defpackage.ii1;
import defpackage.io2;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.sn2;
import defpackage.tm3;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;
import defpackage.xm3;
import defpackage.yc4;
import defpackage.ym3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperIOS extends SliderMaster implements mi1 {
    public static final /* synthetic */ int i0 = 0;
    public o44 d0;
    public rn2 e0;
    public AppCompatImageView f0;
    public int g0;
    public final ym3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperIOS(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
        this.h0 = new ym3(d55.p(context, 8));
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

    public final ym3 getSliderCollapseModifier() {
        return this.h0;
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
        int iArgb;
        if (getHeight() - ((getProgress() / 100.0f) * getHeight()) > getToggleBtn().getY() + (getToggleBtn().getHeight() / 2)) {
            int progressBackgroundColor = getProgressBackgroundColor();
            int iB = x60.c(progressBackgroundColor) > 0.2d ? x60.b(progressBackgroundColor, 0.5f, -16777216) : x60.b(progressBackgroundColor, 0.5f, -1);
            iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB) / 255.0f, Color.green(iB) / 255.0f, Color.blue(iB) / 255.0f) : Color.argb((int) (1.0f * 255.0f), Color.red(iB), Color.green(iB), Color.blue(iB));
        } else {
            int i = this.g0;
            int iB2 = x60.c(i) > 0.2d ? x60.b(i, 0.5f, -16777216) : x60.b(i, 0.5f, -1);
            iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB2) / 255.0f, Color.green(iB2) / 255.0f, Color.blue(iB2) / 255.0f) : Color.argb((int) (1.0f * 255.0f), Color.red(iB2), Color.green(iB2), Color.blue(iB2));
        }
        getToggleBtn().setImageTintList(ColorStateList.valueOf(iArgb));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        c(new an3(6, 1.14f));
        f();
        setProgressChangedListener(new io2(25, this));
        View viewFindViewById = findViewById(R.id.ios_toggle_mute_btn);
        viewFindViewById.getClass();
        setToggleBtn((AppCompatImageView) viewFindViewById);
        post(new yc4(6, this));
        if (Build.VERSION.SDK_INT == 24) {
            setLayerType(1, null);
        }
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

    public final void setMain(sn2 sn2Var) {
        sn2Var.getClass();
        xm3 xm3Var = sn2Var == sn2.a ? xm3.a : xm3.b;
        ym3 ym3Var = this.h0;
        ym3Var.getClass();
        ym3Var.e = xm3Var;
        c(ym3Var);
    }

    public void setPanelActions(rn2 rn2Var) {
        this.e0 = rn2Var;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        setProgressBackgroundColor(i);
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
    public WrapperIOS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperIOS(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperIOS(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
