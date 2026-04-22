package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperRealme;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.jo2;
import defpackage.k85;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.sn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vv;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelRealme extends dp2 {
    public static final /* synthetic */ int b0 = 0;
    public final ut3 T;
    public MyCardView U;
    public AppCompatImageView V;
    public FrameLayout W;
    public View a0;

    public /* synthetic */ PanelRealme(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_realme, (ViewGroup) null);
            viewInflate.getClass();
            WrapperRealme wrapperRealme = (WrapperRealme) viewInflate;
            wrapperRealme.setType(o44Var);
            wrapperRealme.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                FrameLayout frameLayout = this.W;
                if (frameLayout == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                frameLayout.setVisibility(0);
            }
            getWrappers().add(wrapperRealme);
            wrapperRealme.setSliderListener(new jo2(this, o44Var, wrapperRealme, 3));
            getSliderArea().addView(wrapperRealme);
            i = i2;
        }
        P();
        k();
        super.C();
        post(new f62(15, this));
    }

    @Override // defpackage.vo2
    public final void D() {
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            if (myCardView != null) {
                myCardView.setTouchListener(getInterceptTouchListener());
            } else {
                um1.w("panelCard");
                throw null;
            }
        }
    }

    @Override // defpackage.vo2
    public final void F() {
        super.F();
        N();
        P();
    }

    public final void P() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
        AppCompatImageView appCompatImageView = this.V;
        if (appCompatImageView == null) {
            um1.w("expandBtn");
            throw null;
        }
        appCompatImageView.getLayoutParams().width = get_wrapperThickness();
        AppCompatImageView appCompatImageView2 = this.V;
        if (appCompatImageView2 == null) {
            um1.w("expandBtn");
            throw null;
        }
        appCompatImageView2.requestLayout();
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            return myCardView.getHeight();
        }
        um1.w("panelCard");
        throw null;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            return myCardView.getWidth();
        }
        um1.w("panelCard");
        throw null;
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.expand_btn);
        viewFindViewById.getClass();
        this.V = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.panel_card);
        viewFindViewById2.getClass();
        this.U = (MyCardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.expand_divider);
        viewFindViewById3.getClass();
        this.a0 = viewFindViewById3;
        getSliderArea().getLayoutTransition().disableTransitionType(2);
        View viewFindViewById4 = findViewById(R.id.expand_btn_area);
        viewFindViewById4.getClass();
        FrameLayout frameLayout = (FrameLayout) viewFindViewById4;
        this.W = frameLayout;
        frameLayout.getLayoutTransition().enableTransitionType(4);
        FrameLayout frameLayout2 = this.W;
        if (frameLayout2 == null) {
            um1.w("expandBtnArea");
            throw null;
        }
        frameLayout2.setOnClickListener(new vv(20, this));
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        LayoutTransition layoutTransition = myCardView.getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
        LayoutTransition layoutTransition2 = ((ViewGroup) findViewById(R.id.panel_card_content)).getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
        LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        FrameLayout frameLayout3 = this.W;
        if (frameLayout3 == null) {
            um1.w("expandBtnArea");
            throw null;
        }
        LayoutTransition layoutTransition4 = frameLayout3.getLayoutTransition();
        layoutTransition4.getClass();
        t83.C(layoutTransition4);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        AppCompatImageView appCompatImageView = this.V;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(v50Var.b));
        } else {
            um1.w("expandBtn");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            myCardView.setRadius(f);
        } else {
            um1.w("panelCard");
            throw null;
        }
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i * 2;
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            um1.w("expandBtnArea");
            throw null;
        }
        if (frameLayout == null) {
            um1.w("expandBtnArea");
            throw null;
        }
        int paddingTop = frameLayout.getPaddingTop();
        FrameLayout frameLayout2 = this.W;
        if (frameLayout2 != null) {
            frameLayout.setPadding(i, paddingTop, i, frameLayout2.getPaddingBottom());
        } else {
            um1.w("expandBtnArea");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        t83.D(myCardView, i, getPanelElevation());
        View view = this.a0;
        if (view == null) {
            um1.w("expandDivider");
            throw null;
        }
        view.setBackgroundColor(k85.q(k85.l(i), 0.2f));
        int iQ = k85.q(k85.l(i), 0.7f);
        Iterator<T> it = getWrappers().iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setPanelBackgroundColor(iQ);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        int i = 3;
        if (iOrdinal != 0 && iOrdinal == 1) {
            i = 5;
        }
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = myCardView.getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        P();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelRealme(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelRealme(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.s;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelRealme(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
