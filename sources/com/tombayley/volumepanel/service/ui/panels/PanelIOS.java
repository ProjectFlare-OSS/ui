package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperIOS;
import defpackage.be3;
import defpackage.d55;
import defpackage.dn2;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.el3;
import defpackage.en2;
import defpackage.eo2;
import defpackage.f62;
import defpackage.gj2;
import defpackage.hn3;
import defpackage.ig;
import defpackage.ki4;
import defpackage.mi1;
import defpackage.nm4;
import defpackage.o30;
import defpackage.o44;
import defpackage.pk4;
import defpackage.pl0;
import defpackage.qh;
import defpackage.s82;
import defpackage.sn2;
import defpackage.so2;
import defpackage.t83;
import defpackage.tn2;
import defpackage.u11;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vm3;
import defpackage.wm3;
import defpackage.x60;
import defpackage.xm2;
import defpackage.xm3;
import defpackage.xt3;
import defpackage.yd3;
import defpackage.ym3;
import defpackage.zp;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelIOS extends dp2 {
    public static final /* synthetic */ int n0 = 0;
    public final ut3 T;
    public final int U;
    public CardView V;
    public ArrowAnim W;
    public boolean a0;
    public int b0;
    public dn2 c0;
    public ValueAnimator d0;
    public final zp e0;
    public final int f0;
    public boolean g0;
    public int h0;
    public int i0;
    public yd3 j0;
    public final LinkedList k0;
    public v50 l0;
    public final gj2 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelIOS(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.c;
        this.U = d55.o(context, 10);
        this.c0 = dn2.a;
        this.e0 = zp.i;
        this.f0 = context.getColor(R.color.ios_background_dim_color);
        this.g0 = nm4.o(context, R.bool.default_ios_dim_background_while_sliding, s82.m(context, 0), context.getString(R.string.key_ios_dim_background_while_sliding));
        this.j0 = new be3(2);
        this.k0 = new LinkedList();
        this.m0 = new gj2((Object) this);
    }

    public static final void P(PanelIOS panelIOS) {
        panelIOS.a0 = true;
        panelIOS.Q(dn2.a);
        panelIOS.setToolsVisibility(0);
        panelIOS.getPanelShortcuts().setVisibility(0);
    }

    private final void setMainSliderState(dn2 dn2Var) {
        this.c0 = dn2Var;
        if (getWrappers().size() == 0) {
            Exception exc = new Exception(pk4.k(getTypes().size(), "wrappers size is 0. Types length="));
            nm4.n("VolumeStyles", "", exc, exc);
            return;
        }
        View view = getWrappers().get(0).getView();
        view.getClass();
        WrapperIOS wrapperIOS = (WrapperIOS) view;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(wrapperIOS.getToggleBtn().getAlpha(), dn2Var == dn2.b ? 0.0f : 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new qh(wrapperIOS, valueAnimatorOfFloat, 1));
        valueAnimatorOfFloat.start();
    }

    private final void setToolsVisibility(int i) {
        if (getShowTools() && getShowExpandBtn()) {
            CardView cardView = this.V;
            if (cardView != null) {
                cardView.setVisibility(i);
            } else {
                um1.w("toolsAreaCard");
                throw null;
            }
        }
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        A(this.W);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_ios, (ViewGroup) null);
            viewInflate.getClass();
            WrapperIOS wrapperIOS = (WrapperIOS) viewInflate;
            if (i == 0) {
                wrapperIOS.setMain(getPanelPosition());
            }
            wrapperIOS.setType(o44Var);
            wrapperIOS.setPanelActions(getPanelActions());
            dp2.L(this, i, wrapperIOS);
            getWrappers().add(wrapperIOS);
            wrapperIOS.setExternalSliderListener(new ig(this, o44Var, i, wrapperIOS));
            getSliderArea().addView(wrapperIOS);
            I(i, wrapperIOS);
            i = i2;
        }
        U();
        B(false);
        k();
        T();
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView.setVisibility((getShowTools() && getShowExpandBtn()) ? 0 : 8);
        S();
        super.C();
        post(new f62(11, this));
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
        U();
    }

    @Override // defpackage.dp2
    public final void J(boolean z, boolean z2) {
        H(z, z2);
    }

    public final void Q(dn2 dn2Var) {
        setMainSliderState(dn2Var);
        View view = getWrappers().get(0).getView();
        view.getClass();
        WrapperIOS wrapperIOS = (WrapperIOS) view;
        int iOrdinal = dn2Var.ordinal();
        if (iOrdinal == 0) {
            wrapperIOS.getSliderCollapseModifier().e();
            return;
        }
        int i = 1;
        if (iOrdinal != 1) {
            ki4.a();
            return;
        }
        ym3 sliderCollapseModifier = wrapperIOS.getSliderCollapseModifier();
        wm3 wm3Var = sliderCollapseModifier.h;
        wm3 wm3Var2 = wm3.b;
        if (wm3Var == wm3Var2) {
            return;
        }
        sliderCollapseModifier.h = wm3Var2;
        ValueAnimator valueAnimator = sliderCollapseModifier.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = sliderCollapseModifier.g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = sliderCollapseModifier.g;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        float sliderThickness = sliderCollapseModifier.b().getSliderThickness();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(sliderThickness, sliderCollapseModifier.b);
        valueAnimatorOfFloat.setDuration(sliderCollapseModifier.c);
        valueAnimatorOfFloat.setInterpolator(sliderCollapseModifier.d);
        valueAnimatorOfFloat.addUpdateListener(new vm3(valueAnimatorOfFloat, sliderCollapseModifier, sliderThickness, i));
        valueAnimatorOfFloat.start();
        sliderCollapseModifier.g = valueAnimatorOfFloat;
    }

    public final void R(en2 en2Var) {
        final float f;
        View view = getWrappers().get(0).getView();
        view.getClass();
        final WrapperIOS wrapperIOS = (WrapperIOS) view;
        final float scaleY = wrapperIOS.getScaleY();
        int iOrdinal = en2Var.ordinal();
        if (iOrdinal == 0) {
            f = 1.0f;
        } else {
            if (iOrdinal != 1 && iOrdinal != 2) {
                ki4.a();
                return;
            }
            f = 1.15f;
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i = PanelIOS.n0;
                valueAnimator2.getClass();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                float fFloatValue = ((Float) animatedValue).floatValue() / 100.0f;
                float f2 = f;
                float f3 = scaleY;
                wrapperIOS.setScaleY(((f2 - f3) * fFloatValue) + f3);
            }
        });
        valueAnimatorOfFloat.addListener(new o30(en2Var, this));
        valueAnimatorOfFloat.start();
        this.d0 = valueAnimatorOfFloat;
    }

    public final void S() {
        this.a0 = false;
        this.b0 = 0;
        setMainSliderState(dn2.a);
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        ((WrapperIOS) mi1Var).getSliderCollapseModifier().e();
        setToolsVisibility(0);
        getPanelShortcuts().setVisibility(0);
    }

    public final void T() {
        if (getWrappers().size() == 0) {
            return;
        }
        int i = getPanelPosition() == sn2.b ? 5 : 3;
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        ym3 sliderCollapseModifier = ((WrapperIOS) mi1Var).getSliderCollapseModifier();
        xm3 xm3Var = getPanelPosition() == sn2.a ? xm3.a : xm3.b;
        sliderCollapseModifier.getClass();
        sliderCollapseModifier.e = xm3Var;
    }

    public final void U() {
        int i = 0;
        for (Object obj : getWrappers()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            if (i == 0) {
                mi1 mi1Var2 = getWrappers().get(0);
                mi1Var2.getClass();
                ((WrapperIOS) mi1Var2).getSliderCollapseModifier().e();
            }
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
            i = i2;
        }
    }

    public final boolean getDimBackgroundWhileSliding() {
        return this.g0;
    }

    @Override // defpackage.vo2
    public so2 getItemTouchListener() {
        return new u11(13);
    }

    @Override // defpackage.vo2
    public yd3 getScreenAnimator() {
        return this.j0;
    }

    @Override // defpackage.vo2
    public el3 getShortcutCreatedListener() {
        return this.m0;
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
        if (this.e) {
            return getMeasuredWidth();
        }
        return (int) ((((double) getMeasuredWidth()) * 0.3d) + ((double) get_wrapperThickness()));
    }

    @Override // defpackage.vo2
    public final void l(tn2 tn2Var) {
        eo2 panelManager = getPanelManager();
        tn2 tn2VarN = panelManager != null ? panelManager.g().n() : null;
        if (tn2VarN == tn2.a || tn2VarN == tn2.d) {
            S();
        }
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.tools_area_card);
        viewFindViewById.getClass();
        this.V = (CardView) viewFindViewById;
        this.W = (ArrowAnim) findViewById(R.id.expand_btn);
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView.setOnTouchListener(new xm2(this));
        int i = this.U;
        setPadding(i, i, i, i);
        LayoutTransition layoutTransition = getSliderArea().getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fe  */
    @Override // defpackage.vo2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(defpackage.nr1 r17) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.service.ui.panels.PanelIOS.p(nr1):void");
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.l0 = v50Var;
        super.setAccentColorData(v50Var);
        int i = v50Var.b;
        int iB = x60.c(i) > 0.2d ? x60.b(i, 0.65f, -16777216) : x60.b(i, 0.65f, -1);
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB) / 255.0f, Color.green(iB) / 255.0f, Color.blue(iB) / 255.0f) : Color.argb((int) (1.0f * 255.0f), Color.red(iB), Color.green(iB), Color.blue(iB));
        getPanelShortcuts().setItemIconColor(iArgb);
        ArrowAnim arrowAnim = this.W;
        arrowAnim.getClass();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArgb);
        colorStateListValueOf.getClass();
        arrowAnim.setArrowColor(colorStateListValueOf);
        getPanelShortcuts().setItemBackgroundColor(i);
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        t83.D(cardView, i, getPanelElevation());
        Iterator it = this.k0.iterator();
        while (it.hasNext()) {
            ((hn3) it.next()).b(v50Var);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        CardView cardView = this.V;
        if (cardView != null) {
            cardView.setRadius(f);
        } else {
            um1.w("toolsAreaCard");
            throw null;
        }
    }

    public final void setDimBackgroundWhileSliding(boolean z) {
        this.g0 = z;
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        int i2 = this.U;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (i2 / 2) + i;
        this.h0 = (i2 / 2) + i;
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
        layoutParams2.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.h0 + this.i0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        T();
    }

    @Override // defpackage.vo2
    public void setScreenAnimator(yd3 yd3Var) {
        yd3Var.getClass();
        this.j0 = yd3Var;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        U();
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView.getLayoutParams().width = get_wrapperThickness();
        CardView cardView2 = this.V;
        if (cardView2 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView2.getLayoutParams().height = get_wrapperThickness();
        CardView cardView3 = this.V;
        if (cardView3 != null) {
            cardView3.requestLayout();
        } else {
            um1.w("toolsAreaCard");
            throw null;
        }
    }

    @Override // defpackage.vo2
    public final void v() {
        ut3 ut3Var = xt3.a;
        Context context = getContext();
        context.getClass();
        this.i0 = xt3.i(getStyle(), context) / 2;
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.h0 + this.i0;
        CardView cardView2 = this.V;
        if (cardView2 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = cardView2.getLayoutParams();
        layoutParams2.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = this.i0;
        CardView cardView3 = this.V;
        if (cardView3 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams3 = cardView3.getLayoutParams();
        layoutParams3.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = this.i0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        Iterator it = this.k0.iterator();
        while (it.hasNext()) {
            ((hn3) it.next()).d(z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelIOS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelIOS(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelIOS(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
