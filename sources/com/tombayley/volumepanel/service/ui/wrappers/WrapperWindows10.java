package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.a04;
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
import defpackage.um1;
import defpackage.v50;
import defpackage.vm2;
import defpackage.xz3;
import defpackage.zz3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperWindows10 extends LinearLayout implements mi1 {
    public static final /* synthetic */ int i = 0;
    public o44 a;
    public rn2 b;
    public SliderMaster c;
    public AppCompatImageView d;
    public AppCompatTextView e;
    public final xz3 f;
    public om3 g;
    public final vm2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperWindows10(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        xz3 xz3Var = new xz3();
        xz3Var.a = 0;
        this.f = xz3Var;
        this.h = new vm2(26, this);
    }

    @Override // defpackage.mi1
    public final void a(int i2, boolean z) {
        super.a(i2, z);
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setText(String.valueOf(i2));
        } else {
            um1.w("progressText");
            throw null;
        }
    }

    public rn2 getPanelActions() {
        return this.b;
    }

    @Override // defpackage.mi1
    public final SliderMaster getSlider() {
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
        float fP = d55.p(context, 24);
        Context context2 = sliderMaster.getContext();
        context2.getClass();
        sliderMaster.setThumb(new a04(fP, d55.p(context2, 8), 1));
        Context context3 = sliderMaster.getContext();
        context3.getClass();
        sliderMaster.setThickness(d55.p(context3, 2));
        sliderMaster.d(new zz3(6, 1.4f));
        sliderMaster.d(this.f);
        sliderMaster.f();
        sliderMaster.setSliderListener(this.h);
        viewFindViewById.getClass();
        setSlider((SliderMaster) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        this.d = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.progress_text);
        viewFindViewById3.getClass();
        this.e = (AppCompatTextView) viewFindViewById3;
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ea4(16, this));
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
        int i2 = v50Var.b;
        slider.setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.2f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.2f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f) {
    }

    public void setPanelActions(rn2 rn2Var) {
        this.b = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i2) {
        getSlider().setPanelBackgroundColor(i2);
        int iQ = k85.q(k85.l(i2), 0.8f);
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView == null) {
            um1.w("progressText");
            throw null;
        }
        appCompatTextView.setTextColor(iQ);
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView == null) {
            um1.w("toggleBtn");
            throw null;
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(iQ));
        this.f.a = k85.l(i2);
    }

    public final void setSlider(SliderMaster sliderMaster) {
        sliderMaster.getClass();
        this.c = sliderMaster;
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i2) {
        getSlider().getLayoutParams().height = getSlider().getPaddingBottom() + getSlider().getPaddingTop() + i2;
        getSlider().requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i2) {
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i2);
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    public final void setSliderListener(om3 om3Var) {
        om3Var.getClass();
        this.g = om3Var;
    }

    public void setType(o44 o44Var) {
        this.a = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i2) {
        super.setWrapperWidth(i2);
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return getSlider();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperWindows10(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperWindows10(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperWindows10(Context context, AttributeSet attributeSet, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
