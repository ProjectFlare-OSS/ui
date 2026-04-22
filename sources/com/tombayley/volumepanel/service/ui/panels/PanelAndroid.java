package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid;
import defpackage.be3;
import defpackage.bk1;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.t83;
import defpackage.ut3;
import defpackage.vv;
import defpackage.yd3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelAndroid extends dp2 {
    public static final /* synthetic */ int W = 0;
    public final ut3 T;
    public ArrowAnim U;
    public yd3 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelAndroid(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.a;
        this.V = new be3(1);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        A(this.U);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = 0;
        for (Object obj : getTypes()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_android, (ViewGroup) null);
            viewInflate.getClass();
            WrapperAndroid wrapperAndroid = (WrapperAndroid) viewInflate;
            wrapperAndroid.setType(o44Var);
            wrapperAndroid.setPanelActions(getPanelActions());
            dp2.L(this, i, wrapperAndroid);
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                wrapperAndroid.getExpandBtn().setVisibility(0);
                wrapperAndroid.getExpandBtn().setOnClickListener(new vv(9, this));
            }
            getWrappers().add(wrapperAndroid);
            wrapperAndroid.setSliderListener(new bk1(this, o44Var, wrapperAndroid, 15));
            getSliderArea().addView(wrapperAndroid);
            i = i2;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        this.U = ((WrapperAndroid) mi1Var).getExpandBtn();
        P();
        B(false);
        k();
        super.C();
        post(new f62(3, this));
    }

    @Override // defpackage.vo2
    public final void D() {
        if (this.n) {
            return;
        }
        getSliderArea().setTouchListener(getInterceptTouchListener());
    }

    @Override // defpackage.vo2
    public final void F() {
        super.F();
        N();
        P();
    }

    @Override // defpackage.dp2
    public final void J(boolean z, boolean z2) {
        H(z, z2);
    }

    public final void P() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
    }

    public final ArrowAnim getExpandBtn() {
        return this.U;
    }

    @Override // defpackage.vo2
    public yd3 getScreenAnimator() {
        return this.V;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return getSliderArea().getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return get_wrapperThickness();
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LayoutTransition layoutTransition = getSliderArea().getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
    }

    public final void setExpandBtn(ArrowAnim arrowAnim) {
        this.U = arrowAnim;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
    }

    @Override // defpackage.vo2
    public void setScreenAnimator(yd3 yd3Var) {
        yd3Var.getClass();
        this.V = yd3Var;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        P();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelAndroid(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
