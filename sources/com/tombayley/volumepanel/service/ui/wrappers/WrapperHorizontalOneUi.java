package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.as4;
import defpackage.cn3;
import defpackage.ea4;
import defpackage.go2;
import defpackage.ii1;
import defpackage.ki4;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.tz3;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;
import defpackage.zz3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperHorizontalOneUi extends ConstraintLayout implements mi1 {
    public static final /* synthetic */ int v = 0;
    public o44 q;
    public rn2 r;
    public SliderMaster s;
    public AppCompatImageView t;
    public AppCompatTextView u;

    public /* synthetic */ WrapperHorizontalOneUi(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public rn2 getPanelActions() {
        return this.r;
    }

    @Override // defpackage.mi1
    public final SliderMaster getSlider() {
        SliderMaster sliderMaster = this.s;
        if (sliderMaster != null) {
            return sliderMaster;
        }
        um1.w("slider");
        throw null;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.q;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        float dimension = getContext().getResources().getDimension(R.dimen.one_ui_slider_horizontal_thickness);
        float dimension2 = getContext().getResources().getDimension(R.dimen.one_ui_slider_thickness_expanded);
        View viewFindViewById = findViewById(R.id.slider);
        SliderMaster sliderMaster = (SliderMaster) viewFindViewById;
        sliderMaster.setDirection(pm3.a);
        sliderMaster.setThickness(dimension);
        sliderMaster.setThumb(new tz3(0, dimension2 / 2.0f));
        sliderMaster.d(new zz3(4, 0.0f));
        sliderMaster.c(new cn3(dimension, dimension2, 12));
        sliderMaster.setCornerRadius(dimension2);
        sliderMaster.f();
        viewFindViewById.getClass();
        setSlider((SliderMaster) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        this.t = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.sound_type_title);
        viewFindViewById3.getClass();
        this.u = (AppCompatTextView) viewFindViewById3;
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ea4(8, this));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        getSlider().setAccentColorData(v50Var);
        getSlider().setThumbColor(v50Var.b);
        SliderMaster slider = getSlider();
        int i = v50Var.b;
        slider.setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.2f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.2f * 255.0f), Color.red(i), Color.green(i), Color.blue(i)));
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(v50Var.b));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f) {
    }

    public final void setOrientation(go2 go2Var) {
        go2Var.getClass();
        int iOrdinal = go2Var.ordinal();
        if (iOrdinal == 0) {
            getSlider().setDirection(pm3.a);
        } else if (iOrdinal == 1) {
            getSlider().setDirection(pm3.c);
        } else {
            ki4.a();
        }
    }

    public void setPanelActions(rn2 rn2Var) {
        this.r = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        AppCompatTextView appCompatTextView = this.u;
        if (appCompatTextView == null) {
            um1.w("sliderTitle");
            throw null;
        }
        int i2 = x60.c(i) > 0.4d ? -16777216 : -1;
        appCompatTextView.setTextColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.8f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.8f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
    }

    public final void setSlider(SliderMaster sliderMaster) {
        sliderMaster.getClass();
        this.s = sliderMaster;
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        getSlider().getLayoutParams().height = i;
        getSlider().requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        AppCompatImageView appCompatImageView = this.t;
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

    public final void setTitleVisibility(boolean z) {
        AppCompatTextView appCompatTextView = this.u;
        if (appCompatTextView == null) {
            um1.w("sliderTitle");
            throw null;
        }
        appCompatTextView.getLayoutParams().height = z ? -2 : 1;
        AppCompatTextView appCompatTextView2 = this.u;
        if (appCompatTextView2 != null) {
            appCompatTextView2.requestLayout();
        } else {
            um1.w("sliderTitle");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.q = o44Var;
        if (o44Var != null) {
            AppCompatTextView appCompatTextView = this.u;
            if (appCompatTextView == null) {
                um1.w("sliderTitle");
                throw null;
            }
            Context context = getContext();
            context.getClass();
            appCompatTextView.setText(as4.x(o44Var, context));
        }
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
    public WrapperHorizontalOneUi(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalOneUi(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalOneUi(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
