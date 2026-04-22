package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWave;
import defpackage.as4;
import defpackage.d55;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.jo2;
import defpackage.l50;
import defpackage.m51;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.s82;
import defpackage.sn2;
import defpackage.so2;
import defpackage.t83;
import defpackage.tt3;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.xm2;
import defpackage.xt3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelWave extends dp2 {
    public static final /* synthetic */ int c0 = 0;
    public final ut3 T;
    public final int U;
    public CardView V;
    public ArrowAnim W;
    public int a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelWave(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.i;
        this.U = d55.o(context, 10);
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_wave, (ViewGroup) null);
            viewInflate.getClass();
            WrapperWave wrapperWave = (WrapperWave) viewInflate;
            wrapperWave.setType(o44Var);
            wrapperWave.setPanelActions(getPanelActions());
            dp2.L(this, i, wrapperWave);
            getWrappers().add(wrapperWave);
            wrapperWave.setExternalSliderListener(new jo2(this, o44Var, wrapperWave, 6));
            getSliderArea().addView(wrapperWave);
            I(i, wrapperWave);
            i = i2;
        }
        P();
        B(false);
        k();
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView.setVisibility((getShowTools() && getShowExpandBtn()) ? 0 : 8);
        super.C();
        post(new f62(17, this));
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

    @Override // defpackage.vo2
    public final void G() {
        Context context = getContext();
        context.getClass();
        setWaveVelocity(as4.A(context));
        Context context2 = getContext();
        context2.getClass();
        setWaveHeight(s82.m(context2, 0).getInt(context2.getString(R.string.key_wave_height), context2.getResources().getInteger(R.integer.wave_height_default)));
        Context context3 = getContext();
        context3.getClass();
        setWaveCount(s82.m(context3, 0).getInt(context3.getString(R.string.key_wave_count), context3.getResources().getInteger(R.integer.wave_count_default)));
        Context context4 = getContext();
        context4.getClass();
        setParticles(s82.m(context4, 0).getBoolean(context4.getString(R.string.key_wave_particles), context4.getResources().getBoolean(R.bool.default_wave_particles)));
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
        if (cardView3 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView3.requestLayout();
    }

    @Override // defpackage.vo2
    public so2 getItemTouchListener() {
        return new m51(14);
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

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        int i = 0;
        for (Object obj : getWrappers()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            if (i != 0) {
                mi1Var.h(z);
            }
            i = i2;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        int iIntValue = v50Var.b;
        if (v50Var.a == tt3.b) {
            ArrayList arrayList = v50Var.c.a;
            if (arrayList.size() > 1) {
                iIntValue = ((Number) l50.U(arrayList)).intValue();
            }
        }
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView.setCardBackgroundColor(iIntValue);
        getPanelShortcuts().setItemIconColor(iIntValue);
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

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        int i2 = this.U;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (i2 / 2) + i;
        this.a0 = (i2 / 2) + i;
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
        layoutParams2.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.a0 + this.b0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
        ArrowAnim arrowAnim = this.W;
        arrowAnim.getClass();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        colorStateListValueOf.getClass();
        arrowAnim.setArrowColor(colorStateListValueOf);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int i = sn2Var == sn2.b ? 5 : 3;
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
    }

    public final void setParticles(boolean z) {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperWave) mi1Var).setParticles(z);
        }
    }

    public final void setWaveCount(int i) {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperWave) mi1Var).setWaveCount(i);
        }
    }

    public final void setWaveHeight(int i) {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperWave) mi1Var).setWaveHeight(i);
        }
    }

    public final void setWaveVelocity(float f) {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperWave) mi1Var).setWaveVelocity(f);
        }
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        P();
    }

    @Override // defpackage.vo2
    public final void v() {
        int i = get_wrapperThickness();
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView.getLayoutParams().width = i;
        CardView cardView2 = this.V;
        if (cardView2 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView2.getLayoutParams().height = i;
        CardView cardView3 = this.V;
        if (cardView3 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        cardView3.requestLayout();
        ut3 ut3Var = xt3.a;
        Context context = getContext();
        context.getClass();
        this.b0 = xt3.i(getStyle(), context) / 2;
        CardView cardView4 = this.V;
        if (cardView4 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = cardView4.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.a0 + this.b0;
        CardView cardView5 = this.V;
        if (cardView5 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = cardView5.getLayoutParams();
        layoutParams2.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = this.b0;
        CardView cardView6 = this.V;
        if (cardView6 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams3 = cardView6.getLayoutParams();
        layoutParams3.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = this.b0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelWave(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelWave(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelWave(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
