package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.as4;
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
import defpackage.tz3;
import defpackage.um1;
import defpackage.v50;
import defpackage.zz3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperVivo extends LinearLayout implements mi1 {
    public static final /* synthetic */ int f = 0;
    public o44 a;
    public rn2 b;
    public SliderMaster c;
    public AppCompatImageView d;
    public AppCompatTextView e;

    public /* synthetic */ WrapperVivo(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public rn2 getPanelActions() {
        return this.b;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        SliderMaster sliderMaster = this.c;
        if (sliderMaster != null) {
            return sliderMaster;
        }
        um1.w("slider");
        throw null;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.a;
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
        sliderMaster.setThumb(new tz3(0, d55.p(context, 8)));
        Context context2 = sliderMaster.getContext();
        context2.getClass();
        sliderMaster.setThickness(d55.p(context2, 2));
        sliderMaster.d(new zz3(6, 1.4f));
        sliderMaster.f();
        viewFindViewById.getClass();
        this.c = (SliderMaster) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        this.d = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.slider_type_text);
        viewFindViewById3.getClass();
        this.e = (AppCompatTextView) viewFindViewById3;
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ea4(15, this));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        SliderMaster sliderMaster = this.c;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.setAccentColorData(v50Var);
        SliderMaster sliderMaster2 = this.c;
        if (sliderMaster2 != null) {
            sliderMaster2.setThumbColor(v50Var.b);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f2) {
    }

    public void setPanelActions(rn2 rn2Var) {
        this.b = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        SliderMaster sliderMaster = this.c;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.setProgressBackgroundColor(k85.F(i, 0.2f));
        int iQ = k85.q(k85.l(i), 0.66f);
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView == null) {
            um1.w("sliderTypeText");
            throw null;
        }
        appCompatTextView.setTextColor(iQ);
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(iQ));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        SliderMaster sliderMaster = this.c;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = sliderMaster.getLayoutParams();
        SliderMaster sliderMaster2 = this.c;
        if (sliderMaster2 == null) {
            um1.w("slider");
            throw null;
        }
        int paddingTop = sliderMaster2.getPaddingTop() + i;
        SliderMaster sliderMaster3 = this.c;
        if (sliderMaster3 == null) {
            um1.w("slider");
            throw null;
        }
        layoutParams.height = sliderMaster3.getPaddingBottom() + paddingTop;
        SliderMaster sliderMaster4 = this.c;
        if (sliderMaster4 != null) {
            sliderMaster4.requestLayout();
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    public final void setSliderListener(om3 om3Var) {
        om3Var.getClass();
        SliderMaster sliderMaster = this.c;
        if (sliderMaster != null) {
            sliderMaster.setSliderListener(om3Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.a = o44Var;
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView == null) {
            um1.w("sliderTypeText");
            throw null;
        }
        o44Var.getClass();
        Context context = getContext();
        context.getClass();
        appCompatTextView.setText(as4.x(o44Var, context));
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperVivo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperVivo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperVivo(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
