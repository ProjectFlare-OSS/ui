package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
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
import defpackage.tz3;
import defpackage.um1;
import defpackage.v50;
import defpackage.zz3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperAndroid extends CardView implements mi1 {
    public static final /* synthetic */ int m = 0;
    public o44 g;
    public rn2 h;
    public SliderMaster i;
    public AppCompatImageView j;
    public ArrowAnim k;
    public final float l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.l = context.getResources().getDimension(R.dimen.elevation_volume_panel);
    }

    public final ArrowAnim getExpandBtn() {
        ArrowAnim arrowAnim = this.k;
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
    public ii1 getSlider() {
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
        Context context = sliderMaster.getContext();
        context.getClass();
        sliderMaster.setThumb(new tz3(0, d55.p(context, 6)));
        Context context2 = sliderMaster.getContext();
        context2.getClass();
        sliderMaster.setThickness(d55.p(context2, 2));
        sliderMaster.d(new zz3(6, 1.4f));
        sliderMaster.f();
        viewFindViewById.getClass();
        this.i = (SliderMaster) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        this.j = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.expand_btn);
        viewFindViewById3.getClass();
        setExpandBtn((ArrowAnim) viewFindViewById3);
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ea4(2, this));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        SliderMaster sliderMaster = this.i;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.setAccentColorData(v50Var);
        SliderMaster sliderMaster2 = this.i;
        if (sliderMaster2 == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster2.setThumbColor(v50Var.b);
        SliderMaster sliderMaster3 = this.i;
        if (sliderMaster3 == null) {
            um1.w("slider");
            throw null;
        }
        int i = v50Var.b;
        sliderMaster3.setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.2f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.2f * 255.0f), Color.red(i), Color.green(i), Color.blue(i)));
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

    public final void setExpandBtn(ArrowAnim arrowAnim) {
        arrowAnim.getClass();
        this.k = arrowAnim;
    }

    public void setPanelActions(rn2 rn2Var) {
        this.h = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        t83.D(this, i, this.l);
        int iF = k85.F(i, 0.1f);
        getExpandBtn().setBackgroundColor(iF);
        ArrowAnim expandBtn = getExpandBtn();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(k85.q(k85.l(iF), 0.8f));
        colorStateListValueOf.getClass();
        expandBtn.setArrowColor(colorStateListValueOf);
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        SliderMaster sliderMaster = this.i;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = sliderMaster.getLayoutParams();
        SliderMaster sliderMaster2 = this.i;
        if (sliderMaster2 == null) {
            um1.w("slider");
            throw null;
        }
        int paddingTop = sliderMaster2.getPaddingTop() + i;
        SliderMaster sliderMaster3 = this.i;
        if (sliderMaster3 == null) {
            um1.w("slider");
            throw null;
        }
        layoutParams.height = sliderMaster3.getPaddingBottom() + paddingTop;
        SliderMaster sliderMaster4 = this.i;
        if (sliderMaster4 != null) {
            sliderMaster4.requestLayout();
        } else {
            um1.w("slider");
            throw null;
        }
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
        SliderMaster sliderMaster = this.i;
        if (sliderMaster != null) {
            sliderMaster.setSliderListener(om3Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.g = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperAndroid(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
