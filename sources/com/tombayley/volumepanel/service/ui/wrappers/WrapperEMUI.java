package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import defpackage.d55;
import defpackage.ea4;
import defpackage.ii1;
import defpackage.k85;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.uz3;
import defpackage.v50;
import defpackage.wk3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperEMUI extends CardView implements mi1 {
    public static final /* synthetic */ int q = 0;
    public o44 g;
    public rn2 h;
    public SliderMaster i;
    public AppCompatImageView j;
    public CustomShortcutView k;
    public View l;
    public ArrowAnim m;
    public final float n;
    public final uz3 o;
    public wk3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperEMUI(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.n = context.getResources().getDimension(R.dimen.elevation_volume_panel);
        this.o = new uz3(d55.p(context, 8));
    }

    public final CustomShortcutView getCustomShortcut() {
        CustomShortcutView customShortcutView = this.k;
        if (customShortcutView != null) {
            return customShortcutView;
        }
        um1.w("customShortcut");
        throw null;
    }

    public final wk3 getCustomShortcutClickListener() {
        return this.p;
    }

    public final ArrowAnim getExpandBtn() {
        ArrowAnim arrowAnim = this.m;
        if (arrowAnim != null) {
            return arrowAnim;
        }
        um1.w("expandBtn");
        throw null;
    }

    public rn2 getPanelActions() {
        return this.h;
    }

    @Override // defpackage.mi1
    public final SliderMaster getSlider() {
        SliderMaster sliderMaster = this.i;
        if (sliderMaster != null) {
            return sliderMaster;
        }
        um1.w("slider");
        throw null;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.g;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.slider);
        SliderMaster sliderMaster = (SliderMaster) viewFindViewById;
        sliderMaster.setDirection(pm3.c);
        sliderMaster.setThumb(this.o);
        Context context = sliderMaster.getContext();
        context.getClass();
        sliderMaster.setThickness(d55.p(context, 2));
        sliderMaster.f();
        viewFindViewById.getClass();
        setSlider((SliderMaster) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        this.j = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.expand_btn);
        viewFindViewById3.getClass();
        setExpandBtn((ArrowAnim) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.divider);
        viewFindViewById4.getClass();
        this.l = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.custom_shortcut);
        viewFindViewById5.getClass();
        this.k = (CustomShortcutView) viewFindViewById5;
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ea4(4, this));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        getSlider().setAccentColorData(v50Var);
        getSlider().setProgressBackgroundColor(k85.q(v50Var.b, 0.2f));
        int iQ = k85.q(v50Var.b, 1.0f);
        uz3 uz3Var = this.o;
        uz3Var.f.setColor(iQ);
        uz3Var.b().invalidate();
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(v50Var.b));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f) {
        setRadius(f);
    }

    public final void setCustomShortcutClickListener(wk3 wk3Var) {
        this.p = wk3Var;
        getCustomShortcut().setShortcutClickListener(wk3Var);
    }

    public final void setExpandBtn(ArrowAnim arrowAnim) {
        arrowAnim.getClass();
        this.m = arrowAnim;
    }

    public void setPanelActions(rn2 rn2Var) {
        this.h = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        t83.D(this, i, this.n);
        int iL = k85.l(i);
        int iF = k85.F(i, 0.1f);
        getExpandBtn().setBackgroundColor(iF);
        ArrowAnim expandBtn = getExpandBtn();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(k85.q(k85.l(iF), 0.8f));
        colorStateListValueOf.getClass();
        expandBtn.setArrowColor(colorStateListValueOf);
        getSlider().setThumbColor(i);
        getCustomShortcut().setImageTintList(ColorStateList.valueOf(iL));
        View view = this.l;
        if (view != null) {
            view.setBackgroundColor(iL);
        } else {
            um1.w("divider");
            throw null;
        }
    }

    public final void setSlider(SliderMaster sliderMaster) {
        sliderMaster.getClass();
        this.i = sliderMaster;
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        getSlider().getLayoutParams().height = getSlider().getPaddingBottom() + getSlider().getPaddingTop() + i;
        getSlider().requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    public final void setSliderListener(om3 om3Var) {
        om3Var.getClass();
        getSlider().setSliderListener(om3Var);
    }

    public void setType(o44 o44Var) {
        this.g = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return getSlider();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperEMUI(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperEMUI(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperEMUI(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
