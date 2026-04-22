package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalOneUi;
import defpackage.bk1;
import defpackage.d55;
import defpackage.ei4;
import defpackage.f62;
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
import defpackage.x60;
import defpackage.zm2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelHorizontalOneUi extends zm2 {
    public static final /* synthetic */ int f0 = 0;
    public final ut3 a0;
    public ViewGroup b0;
    public AppCompatTextView c0;
    public final int d0;
    public boolean e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalOneUi(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a0 = ut3.n;
        this.d0 = d55.o(context, 20);
        this.e0 = true;
    }

    public static void S(PanelHorizontalOneUi panelHorizontalOneUi, Integer num, Integer num2, Integer num3) {
        ViewGroup.LayoutParams layoutParams = panelHorizontalOneUi.getSliderArea().getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = num.intValue();
        marginLayoutParams.setMarginEnd(num2.intValue());
        marginLayoutParams.bottomMargin = num3.intValue();
        panelHorizontalOneUi.getSliderArea().setLayoutParams(marginLayoutParams);
    }

    private final int getPanelHeaderHeight() {
        ViewGroup viewGroup = this.b0;
        if (viewGroup == null) {
            um1.w("panelHeader");
            throw null;
        }
        int height = viewGroup.getHeight();
        if (height != 0) {
            return height;
        }
        ViewGroup viewGroup2 = this.b0;
        if (viewGroup2 == null) {
            um1.w("panelHeader");
            throw null;
        }
        viewGroup2.measure(0, 0);
        ViewGroup viewGroup3 = this.b0;
        if (viewGroup3 != null) {
            return viewGroup3.getMeasuredHeight();
        }
        um1.w("panelHeader");
        throw null;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ArrowAnim expandBtn = getExpandBtn();
        expandBtn.getClass();
        expandBtn.setVisibility(0);
        expandBtn.setOnClickListener(new vv(15, this));
        expandBtn.post(new f62(9, this));
        int i = 0;
        for (Object obj : getTypes()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_horizontal_one_ui, (ViewGroup) null);
            viewInflate.getClass();
            WrapperHorizontalOneUi wrapperHorizontalOneUi = (WrapperHorizontalOneUi) viewInflate;
            if (!this.n && Build.VERSION.SDK_INT == 24) {
                setLayerType(1, null);
            }
            wrapperHorizontalOneUi.setType(o44Var);
            wrapperHorizontalOneUi.setPanelActions(getPanelActions());
            getWrappers().add(wrapperHorizontalOneUi);
            wrapperHorizontalOneUi.setSliderListener(new bk1(this, o44Var, wrapperHorizontalOneUi, 23));
            wrapperHorizontalOneUi.setOrientation(go2.a);
            getSliderArea().addView(wrapperHorizontalOneUi);
            i = i2;
        }
        R();
        B(false);
        k();
        super.C();
    }

    public final void T() {
        int panelHeaderHeight;
        int iOrdinal = getPanelPosition().ordinal();
        int measuredWidth = this.d0;
        if (iOrdinal == 2) {
            panelHeaderHeight = this.e ? getPanelHeaderHeight() : 0;
            if (!this.e) {
                ArrowAnim expandBtn = getExpandBtn();
                expandBtn.getClass();
                measuredWidth = expandBtn.getMeasuredWidth();
            }
            S(this, Integer.valueOf(panelHeaderHeight), Integer.valueOf(measuredWidth), 0);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        panelHeaderHeight = this.e ? getPanelHeaderHeight() : 0;
        if (!this.e) {
            ArrowAnim expandBtn2 = getExpandBtn();
            expandBtn2.getClass();
            measuredWidth = expandBtn2.getMeasuredWidth();
        }
        S(this, 0, Integer.valueOf(measuredWidth), Integer.valueOf(panelHeaderHeight));
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.a0;
    }

    @Override // defpackage.vo2
    public final boolean h() {
        return this.e0;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ViewGroup panelCardContent = getPanelCardContent();
        panelCardContent.getClass();
        this.b0 = panelCardContent;
        View viewFindViewById = findViewById(R.id.panel_title);
        viewFindViewById.getClass();
        this.c0 = (AppCompatTextView) viewFindViewById;
        getSliderArea().getLayoutTransition().enableTransitionType(4);
        LayoutTransition layoutTransition = getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
        LayoutTransition layoutTransition2 = getPanelCard().getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
        ViewGroup panelCardContent2 = getPanelCardContent();
        panelCardContent2.getClass();
        LayoutTransition layoutTransition3 = panelCardContent2.getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        LayoutTransition layoutTransition4 = getSliderArea().getLayoutTransition();
        layoutTransition4.getClass();
        t83.C(layoutTransition4);
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        if (getWrappers().size() > 0) {
            mi1 mi1Var = getWrappers().get(0);
            mi1Var.getClass();
            ((WrapperHorizontalOneUi) mi1Var).setTitleVisibility(z);
        }
        T();
        AppCompatTextView appCompatTextView = this.c0;
        if (appCompatTextView == null) {
            um1.w("panelTitle");
            throw null;
        }
        appCompatTextView.setVisibility(z ? 0 : 4);
        if (z && this.e0) {
            setFirstExpand(false);
            post(new ra(5));
        }
    }

    @Override // defpackage.vo2
    public void setFirstExpand(boolean z) {
        this.e0 = z;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        AppCompatTextView appCompatTextView = this.c0;
        if (appCompatTextView == null) {
            um1.w("panelTitle");
            throw null;
        }
        int i2 = x60.c(i) > 0.4d ? -16777216 : -1;
        appCompatTextView.setTextColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.5f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.5f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 2) {
            ViewGroup viewGroup = this.b0;
            if (viewGroup == null) {
                um1.w("panelHeader");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.getClass();
            ((FrameLayout.LayoutParams) layoutParams).gravity = 48;
        } else if (iOrdinal == 3) {
            ViewGroup viewGroup2 = this.b0;
            if (viewGroup2 == null) {
                um1.w("panelHeader");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
            layoutParams2.getClass();
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 80;
        }
        T();
    }

    @Override // defpackage.zm2, defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        T();
    }

    @Override // defpackage.vo2
    public final void u() {
        setPadding(getPaddingLeft(), getPanelEdgeMargin(), getPaddingRight(), (int) getPanelElevation());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalOneUi(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalOneUi(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelHorizontalOneUi(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
