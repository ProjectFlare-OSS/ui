package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalIOSAlt;
import defpackage.an2;
import defpackage.bk1;
import defpackage.d55;
import defpackage.ei4;
import defpackage.go2;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.ra;
import defpackage.sn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vv;
import defpackage.yc0;
import defpackage.zm2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelHorizontalIOSAlt extends zm2 {
    public static final /* synthetic */ int e0 = 0;
    public final ut3 a0;
    public ConstraintLayout b0;
    public boolean c0;
    public final int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalIOSAlt(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a0 = ut3.u;
        this.c0 = true;
        this.d0 = d55.o(context, 330);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ArrowAnim expandBtn = getExpandBtn();
        expandBtn.getClass();
        expandBtn.setOnClickListener(new vv(14, this));
        if (getShowTools()) {
            ArrowAnim expandBtn2 = getExpandBtn();
            expandBtn2.getClass();
            expandBtn2.setVisibility(0);
        }
        int i = 0;
        for (Object obj : getTypes()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_horizontal_ios_alt, (ViewGroup) null);
            viewInflate.getClass();
            WrapperHorizontalIOSAlt wrapperHorizontalIOSAlt = (WrapperHorizontalIOSAlt) viewInflate;
            wrapperHorizontalIOSAlt.setType(o44Var);
            wrapperHorizontalIOSAlt.setPanelActions(getPanelActions());
            wrapperHorizontalIOSAlt.setSliderListener(new bk1(this, o44Var, wrapperHorizontalIOSAlt, 22));
            wrapperHorizontalIOSAlt.setOrientation(go2.a);
            getWrappers().add(wrapperHorizontalIOSAlt);
            getSliderArea().addView(wrapperHorizontalIOSAlt);
            i = i2;
        }
        R();
        B(false);
        k();
        super.C();
        PanelShortcuts panelShortcuts = getPanelShortcuts();
        Context context = getContext();
        context.getClass();
        panelShortcuts.setItemSize(d55.o(context, 48));
        post(new an2(this, 1));
    }

    @Override // defpackage.zm2
    public final void P() {
    }

    @Override // defpackage.zm2
    public final void Q() {
        if (getWrappers().isEmpty()) {
            return;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        ArrowAnim expandBtn = getExpandBtn();
        expandBtn.getClass();
        expandBtn.getLayoutParams().height = mi1Var.getView().getHeight();
        ArrowAnim expandBtn2 = getExpandBtn();
        expandBtn2.getClass();
        expandBtn2.requestLayout();
    }

    @Override // defpackage.zm2
    public int getMaxPanelWidth() {
        return this.d0;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.a0;
    }

    @Override // defpackage.vo2
    public final boolean h() {
        return this.c0;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ViewGroup panelCardContent = getPanelCardContent();
        panelCardContent.getClass();
        this.b0 = (ConstraintLayout) panelCardContent;
        getSliderArea().getLayoutTransition().enableTransitionType(4);
        LayoutTransition layoutTransition = getLayoutTransition();
        if (layoutTransition != null) {
            t83.C(layoutTransition);
        }
        ViewGroup panelCardContent2 = getPanelCardContent();
        panelCardContent2.getClass();
        LayoutTransition layoutTransition2 = panelCardContent2.getLayoutTransition();
        if (layoutTransition2 != null) {
            t83.C(layoutTransition2);
        }
        LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        LayoutTransition layoutTransition4 = getLayoutTransition();
        if (layoutTransition4 != null) {
            layoutTransition4.disableTransitionType(4);
        }
        ViewGroup panelCardContent3 = getPanelCardContent();
        panelCardContent3.getClass();
        LayoutTransition layoutTransition5 = panelCardContent3.getLayoutTransition();
        if (layoutTransition5 != null) {
            layoutTransition5.disableTransitionType(4);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.d0;
        }
        post(new an2(this, 0));
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        if (z && this.c0) {
            setFirstExpand(false);
            post(new ra(4));
        }
    }

    @Override // defpackage.vo2
    public void setFirstExpand(boolean z) {
        this.c0 = z;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 2) {
            yc0 yc0Var = new yc0();
            ConstraintLayout constraintLayout = this.b0;
            if (constraintLayout == null) {
                um1.w("constraintLayout");
                throw null;
            }
            yc0Var.b(constraintLayout);
            yc0Var.j(0.0f);
            ConstraintLayout constraintLayout2 = this.b0;
            if (constraintLayout2 == null) {
                um1.w("constraintLayout");
                throw null;
            }
            yc0Var.a(constraintLayout2);
            constraintLayout2.setConstraintSet(null);
            constraintLayout2.requestLayout();
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        yc0 yc0Var2 = new yc0();
        ConstraintLayout constraintLayout3 = this.b0;
        if (constraintLayout3 == null) {
            um1.w("constraintLayout");
            throw null;
        }
        yc0Var2.b(constraintLayout3);
        yc0Var2.j(1.0f);
        ConstraintLayout constraintLayout4 = this.b0;
        if (constraintLayout4 == null) {
            um1.w("constraintLayout");
            throw null;
        }
        yc0Var2.a(constraintLayout4);
        constraintLayout4.setConstraintSet(null);
        constraintLayout4.requestLayout();
    }

    @Override // defpackage.zm2, defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        Context context = getContext();
        context.getClass();
        set_wrapperThickness(d55.o(context, Integer.valueOf(i)));
        R();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalIOSAlt(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalIOSAlt(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelHorizontalIOSAlt(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
