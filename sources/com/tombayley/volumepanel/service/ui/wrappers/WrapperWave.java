package com.tombayley.volumepanel.service.ui.wrappers;

import android.animation.ValueAnimator;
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
import defpackage.ii1;
import defpackage.io2;
import defpackage.l50;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.qm3;
import defpackage.rn2;
import defpackage.tm3;
import defpackage.tt3;
import defpackage.um1;
import defpackage.v50;
import defpackage.yc4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperWave extends SliderMaster implements mi1 {
    public static final /* synthetic */ int k0 = 0;
    public o44 d0;
    public rn2 e0;
    public om3 f0;
    public AppCompatImageView g0;
    public ValueAnimator h0;
    public boolean i0;
    public v50 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperWave(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
        this.i0 = true;
    }

    @Override // defpackage.mi1
    public final void a(int i, boolean z) {
        super.a(i, z);
        m();
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public ValueAnimator getCurrentAnimator() {
        return this.h0;
    }

    public rn2 getPanelActions() {
        return this.e0;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return this;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster
    public boolean getSliderJumpToTouch() {
        return this.i0;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster
    public om3 getSliderListener() {
        return this.f0;
    }

    public final AppCompatImageView getToggleBtn() {
        AppCompatImageView appCompatImageView = this.g0;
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
        float height = getHeight() - ((getProgress() / 100.0f) * getHeight());
        float y = getToggleBtn().getY() + (getToggleBtn().getHeight() / 2);
        v50 v50Var = this.j0;
        int iIntValue = v50Var != null ? v50Var.b : 0;
        if ((v50Var != null ? v50Var.a : null) == tt3.b) {
            v50Var.getClass();
            ArrayList arrayList = v50Var.c.a;
            if (arrayList.size() > 1) {
                iIntValue = ((Number) l50.U(arrayList)).intValue();
            }
        }
        if (height > y) {
            iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.75f, Color.red(iIntValue) / 255.0f, Color.green(iIntValue) / 255.0f, Color.blue(iIntValue) / 255.0f) : Color.argb(191, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        } else {
            int progressBackgroundColor = getProgressBackgroundColor();
            iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.75f, Color.red(progressBackgroundColor) / 255.0f, Color.green(progressBackgroundColor) / 255.0f, Color.blue(progressBackgroundColor) / 255.0f) : Color.argb(191, Color.red(progressBackgroundColor), Color.green(progressBackgroundColor), Color.blue(progressBackgroundColor));
        }
        getToggleBtn().setImageTintList(ColorStateList.valueOf(iArgb));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setEffect(qm3.b);
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        c(new an3(6, 1.08f));
        f();
        setProgressChangedListener(new io2(26, this));
        View viewFindViewById = findViewById(R.id.toggle_mute_btn);
        viewFindViewById.getClass();
        setToggleBtn((AppCompatImageView) viewFindViewById);
        post(new yc4(10, this));
        if (Build.VERSION.SDK_INT == 24) {
            setLayerType(1, null);
        }
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.j0 = v50Var;
        super.setAccentColorData(v50Var);
        setWaveParticleSplashColor(v50Var.b);
        m();
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.h0 = valueAnimator;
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
        setWaveParticleBubbleColor(i);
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

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setSliderJumpToTouch(boolean z) {
        this.i0 = z;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setSliderListener(om3 om3Var) {
        this.f0 = om3Var;
    }

    public final void setToggleBtn(AppCompatImageView appCompatImageView) {
        appCompatImageView.getClass();
        this.g0 = appCompatImageView;
    }

    public void setType(o44 o44Var) {
        this.d0 = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperWave(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperWave(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperWave(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
