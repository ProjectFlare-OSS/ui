package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperEMUI;
import defpackage.bk1;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.s82;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vv;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelEMUI extends dp2 {
    public static final /* synthetic */ int V = 0;
    public final ut3 T;
    public ArrowAnim U;

    public /* synthetic */ PanelEMUI(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        A(this.U);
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_emui, (ViewGroup) null);
            viewInflate.getClass();
            WrapperEMUI wrapperEMUI = (WrapperEMUI) viewInflate;
            wrapperEMUI.setType(o44Var);
            wrapperEMUI.setPanelActions(getPanelActions());
            wrapperEMUI.setCustomShortcutClickListener(getCustomShortcutClickListener());
            dp2.L(this, i, wrapperEMUI);
            if (i == 0) {
                wrapperEMUI.getCustomShortcut().setVisibility(0);
                View view = wrapperEMUI.l;
                if (view == null) {
                    um1.w("divider");
                    throw null;
                }
                view.setVisibility(0);
                if (getShowTools() && getShowExpandBtn()) {
                    wrapperEMUI.getExpandBtn().setVisibility(0);
                    wrapperEMUI.getExpandBtn().setOnClickListener(new vv(11, this));
                }
            }
            getWrappers().add(wrapperEMUI);
            wrapperEMUI.setSliderListener(new bk1(this, o44Var, wrapperEMUI, 18));
            getSliderArea().addView(wrapperEMUI);
            I(i, wrapperEMUI);
            i = i2;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        this.U = ((WrapperEMUI) mi1Var).getExpandBtn();
        P();
        B(false);
        k();
        super.C();
        post(new f62(7, this));
        Context context = getContext();
        context.getClass();
        setCustomShortcut(s82.m(context, 0).getInt(context.getString(R.string.key_emui_panel_shortcut), context.getResources().getInteger(R.integer.default_emui_panel_shortcut)));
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
    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        if (getWrappers().size() == 0) {
            return null;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        return ei4.e(((WrapperEMUI) mi1Var).getCustomShortcut());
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

    public final void setCustomShortcut(int i) {
        if (getWrappers().size() == 0) {
            return;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        CustomShortcutView customShortcut = ((WrapperEMUI) mi1Var).getCustomShortcut();
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_emui_panel_shortcut);
        string.getClass();
        customShortcut.a(i, style, string);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        P();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelEMUI(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelEMUI(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.h;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelEMUI(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
