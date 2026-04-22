package com.tombayley.volumepanel.service.ui.wrappers;

import ads_mobile_sdk.ib;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalWindowsPhone;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import com.tombayley.volumepanel.service.ui.views.WindowsPhoneValueMaxTitleView;
import defpackage.a04;
import defpackage.as4;
import defpackage.d55;
import defpackage.ea4;
import defpackage.ii1;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.qg0;
import defpackage.rn2;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperHorizontalWindowsPhone extends ConstraintLayout implements mi1 {
    public static final /* synthetic */ int v = 0;
    public o44 q;
    public rn2 r;
    public SliderMaster s;
    public AppCompatImageView t;
    public WindowsPhoneValueMaxTitleView u;

    public /* synthetic */ WrapperHorizontalWindowsPhone(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void setWrapperTitle(String str) {
        WindowsPhoneValueMaxTitleView windowsPhoneValueMaxTitleView = this.u;
        if (windowsPhoneValueMaxTitleView != null) {
            WindowsPhoneValueMaxTitleView.g(windowsPhoneValueMaxTitleView, null, null, str, 11);
        } else {
            um1.w("valueMaxTitleView");
            throw null;
        }
    }

    public rn2 getPanelActions() {
        return this.r;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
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

    public final void o(int i, int i2) {
        WindowsPhoneValueMaxTitleView windowsPhoneValueMaxTitleView = this.u;
        if (windowsPhoneValueMaxTitleView != null) {
            WindowsPhoneValueMaxTitleView.g(windowsPhoneValueMaxTitleView, String.valueOf(i), String.valueOf(i2), null, 12);
        } else {
            um1.w("valueMaxTitleView");
            throw null;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.slider);
        SliderMaster sliderMaster = (SliderMaster) viewFindViewById;
        sliderMaster.setDirection(pm3.a);
        Context context = sliderMaster.getContext();
        context.getClass();
        float fP = d55.p(context, 14);
        Context context2 = sliderMaster.getContext();
        context2.getClass();
        sliderMaster.setThumb(new a04(fP, d55.p(context2, 20), 0));
        Context context3 = sliderMaster.getContext();
        context3.getClass();
        sliderMaster.setThickness(d55.p(context3, 8));
        sliderMaster.f();
        viewFindViewById.getClass();
        this.s = (SliderMaster) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        this.t = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.value_max_title_text);
        viewFindViewById3.getClass();
        this.u = (WindowsPhoneValueMaxTitleView) viewFindViewById3;
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView == null) {
            um1.w("toggleBtn");
            throw null;
        }
        appCompatImageView.setOnClickListener(new ea4(10, this));
        getLayoutTransition().enableTransitionType(4);
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        SliderMaster sliderMaster = this.s;
        if (sliderMaster != null) {
            sliderMaster.setAccentColorData(v50Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f) {
    }

    public void setPanelActions(rn2 rn2Var) {
        this.r = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        SliderMaster sliderMaster = this.s;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.setPanelBackgroundColor(i);
        int i2 = PanelHorizontalWindowsPhone.m0;
        int iZ = qg0.z(i);
        int i3 = x60.c(i) > 0.4d ? -16777216 : -1;
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.4f, Color.red(i3) / 255.0f, Color.green(i3) / 255.0f, Color.blue(i3) / 255.0f) : Color.argb(ib.U0, Color.red(i3), Color.green(i3), Color.blue(i3));
        WindowsPhoneValueMaxTitleView windowsPhoneValueMaxTitleView = this.u;
        if (windowsPhoneValueMaxTitleView == null) {
            um1.w("valueMaxTitleView");
            throw null;
        }
        windowsPhoneValueMaxTitleView.k = new ForegroundColorSpan(iZ);
        windowsPhoneValueMaxTitleView.l = new ForegroundColorSpan(iArgb);
        WindowsPhoneValueMaxTitleView.g(windowsPhoneValueMaxTitleView, null, null, null, 7);
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView == null) {
            um1.w("toggleBtn");
            throw null;
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(iZ));
        SliderMaster sliderMaster2 = this.s;
        if (sliderMaster2 == null) {
            um1.w("slider");
            throw null;
        }
        int i4 = x60.c(i) > 0.4d ? -16777216 : -1;
        sliderMaster2.setThumbColor(x60.c(i4) > 0.2d ? x60.b(i4, 0.2f, -16777216) : x60.b(i4, 0.2f, -1));
        SliderMaster sliderMaster3 = this.s;
        if (sliderMaster3 != null) {
            sliderMaster3.setProgressBackgroundColor(x60.c(i) > 0.2d ? x60.b(i, 0.15f, -16777216) : x60.b(i, 0.15f, -1));
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        SliderMaster sliderMaster = this.s;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.getLayoutParams().height = i;
        SliderMaster sliderMaster2 = this.s;
        if (sliderMaster2 != null) {
            sliderMaster2.requestLayout();
        } else {
            um1.w("slider");
            throw null;
        }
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
        SliderMaster sliderMaster = this.s;
        if (sliderMaster != null) {
            sliderMaster.setSliderListener(om3Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.q = o44Var;
        if (o44Var != null) {
            Context context = getContext();
            context.getClass();
            setWrapperTitle(as4.x(o44Var, context));
        }
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalWindowsPhone(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalWindowsPhone(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalWindowsPhone(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
