package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import defpackage.be3;
import defpackage.bk1;
import defpackage.d55;
import defpackage.dp2;
import defpackage.el3;
import defpackage.eo2;
import defpackage.hn3;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.so2;
import defpackage.t83;
import defpackage.tn2;
import defpackage.u11;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vm2;
import defpackage.vv;
import defpackage.yd3;
import defpackage.yo2;
import defpackage.z51;
import defpackage.zk3;
import defpackage.zo2;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelOneUi3 extends dp2 {
    public static final /* synthetic */ int c0 = 0;
    public final ut3 T;
    public final int U;
    public yd3 V;
    public final LinkedList W;
    public v50 a0;
    public final vm2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelOneUi3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.D;
        this.U = d55.o(context, 10);
        this.V = new be3(0);
        this.W = new LinkedList();
        this.b0 = new vm2(2, this);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        o44 o44Var = getTypes().get(0);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_one_ui_3, (ViewGroup) null);
        viewInflate.getClass();
        WrapperOneUi3 wrapperOneUi3 = (WrapperOneUi3) viewInflate;
        wrapperOneUi3.getExpandBtn();
        wrapperOneUi3.getExpandBtn().setVisibility(0);
        wrapperOneUi3.getExpandBtn().setOnClickListener(new vv(19, this));
        wrapperOneUi3.setType(o44Var);
        wrapperOneUi3.setPanelActions(getPanelActions());
        dp2.L(this, 0, wrapperOneUi3);
        getWrappers().add(wrapperOneUi3);
        wrapperOneUi3.setExternalSliderListener(new bk1(this, o44Var, wrapperOneUi3, 29));
        getSliderArea().addView(wrapperOneUi3);
        P();
        k();
        super.C();
        if (this.n) {
            return;
        }
        getPanelShortcuts().setMaxSpanCount(4);
        getPanelShortcuts().setAutoFit(true);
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

    @Override // defpackage.vo2
    public so2 getItemTouchListener() {
        return new z51(13);
    }

    @Override // defpackage.vo2
    public yd3 getScreenAnimator() {
        return this.V;
    }

    @Override // defpackage.vo2
    public el3 getShortcutCreatedListener() {
        return this.b0;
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
        if (getSliderArea().getWidth() != 0) {
            return getSliderArea().getWidth();
        }
        return getTypes().size() * get_wrapperThickness();
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.U;
        setPadding(i, i, i, i);
        LayoutTransition layoutTransition = getSliderArea().getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
    }

    @Override // defpackage.vo2
    public final void q(boolean z) {
        if (this.n) {
            getPanelShortcuts().w0(true);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        eo2 panelManager;
        eo2 panelManager2 = getPanelManager();
        if ((panelManager2 != null ? panelManager2.g() : null) instanceof zo2) {
            eo2 panelManager3 = getPanelManager();
            zo2 zo2Var = (zo2) (panelManager3 != null ? panelManager3.g() : null);
            if (zo2Var == null) {
                return;
            }
            if (zo2Var.l == yo2.a && (panelManager = getPanelManager()) != null && panelManager.r) {
                zo2Var.o(false);
                return;
            }
            boolean z3 = this.e != z;
            t(z, z2);
            if (z3 && this.u && zo2Var.f != tn2.d) {
                zo2Var.o(true);
            }
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.a0 = v50Var;
        super.setAccentColorData(v50Var);
        getPanelShortcuts().setItemIconColor(u11.p(v50Var.b));
        getPanelShortcuts().setItemBackgroundColor(v50Var.b);
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ((hn3) it.next()).b(v50Var);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (this.U / 2) + i;
    }

    @Override // defpackage.vo2
    public void setScreenAnimator(yd3 yd3Var) {
        yd3Var.getClass();
        this.V = yd3Var;
    }

    @Override // defpackage.vo2
    public void setShortcuts(LinkedList<zk3> linkedList) {
        linkedList.getClass();
        if (!this.n || linkedList.size() <= 1) {
            getPanelShortcuts().setItems(linkedList);
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(linkedList.get(0));
        getPanelShortcuts().setItems(linkedList2);
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        P();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ((hn3) it.next()).d(z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOneUi3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOneUi3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelOneUi3(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
