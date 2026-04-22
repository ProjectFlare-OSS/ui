package defpackage;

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
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bp2 extends dp2 {
    public MyCardView T;
    public LinearLayout U;
    public AppCompatImageView V;
    public FrameLayout W;
    public v50 a0;
    public final ap2 b0;

    public bp2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ap2(this);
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
            View viewInflate = layoutInflaterFrom.inflate(getWrapperLayout(), (ViewGroup) null);
            viewInflate.getClass();
            gh4 gh4Var = (gh4) viewInflate;
            gh4Var.setType(o44Var);
            gh4Var.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                getExpandBtnArea().setVisibility(0);
            }
            getWrappers().add(gh4Var);
            gh4Var.setExternalSliderListener(new jo2(this, o44Var, gh4Var, 4));
            getSliderArea().addView(gh4Var);
            i = i2;
        }
        R();
        k();
        super.C();
        P();
    }

    @Override // defpackage.vo2
    public final void D() {
        if (this.T != null) {
            getPanelCard().setTouchListener(getInterceptTouchListener());
        }
    }

    @Override // defpackage.vo2
    public final void F() {
        super.F();
        N();
        R();
    }

    @Override // defpackage.dp2
    public final void J(boolean z, boolean z2) {
        int i = 0;
        for (Object obj : getWrappers()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            if (i != 0) {
                mi1Var.getView().setVisibility(z ? 0 : 4);
            }
            i = i2;
        }
    }

    @Override // defpackage.dp2
    public final void K() {
    }

    public final void P() {
        int size = getWrappers().size();
        getPanelShortcuts().v0((getItemSpacing() * size) + (get_wrapperThickness() * size));
        int widthForAllWrappers = getWidthForAllWrappers();
        getSliderArea().getLayoutParams().width = widthForAllWrappers;
        getPanelShortcuts().getLayoutParams().width = widthForAllWrappers;
        getPanelShortcuts().getLayoutParams().height = -2;
        Q();
    }

    public final void Q() {
        if (this.e) {
            getPanelCardContent().getLayoutParams().width = -2;
        } else {
            getPanelCardContent().getLayoutParams().width = getWidthForSingleWrapper();
        }
        getPanelCardContent().requestLayout();
    }

    public final void R() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
        getExpandBtn().getLayoutParams().width = get_wrapperThickness();
        getExpandBtn().requestLayout();
    }

    public final v50 getColorData() {
        v50 v50Var = this.a0;
        if (v50Var != null) {
            return v50Var;
        }
        um1.w("colorData");
        throw null;
    }

    public final AppCompatImageView getExpandBtn() {
        AppCompatImageView appCompatImageView = this.V;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        um1.w("expandBtn");
        throw null;
    }

    public final FrameLayout getExpandBtnArea() {
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            return frameLayout;
        }
        um1.w("expandBtnArea");
        throw null;
    }

    public final MyCardView getPanelCard() {
        MyCardView myCardView = this.T;
        if (myCardView != null) {
            return myCardView;
        }
        um1.w("panelCard");
        throw null;
    }

    public final LinearLayout getPanelCardContent() {
        LinearLayout linearLayout = this.U;
        if (linearLayout != null) {
            return linearLayout;
        }
        um1.w("panelCardContent");
        throw null;
    }

    @Override // defpackage.vo2
    public float getPanelShortcutElevation() {
        return 0.0f;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return getPanelCard().getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return getPanelCard().getWidth();
    }

    public int getWidthForAllWrappers() {
        return getWrappers().size() * (getItemSpacing() + get_wrapperThickness());
    }

    public int getWidthForSingleWrapper() {
        return getItemSpacing() + get_wrapperThickness();
    }

    public abstract int getWrapperLayout();

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.expand_btn_area);
        viewFindViewById.getClass();
        setExpandBtnArea((FrameLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.expand_btn);
        viewFindViewById2.getClass();
        setExpandBtn((AppCompatImageView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.panel_card);
        viewFindViewById3.getClass();
        setPanelCard((MyCardView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.panel_card_content);
        viewFindViewById4.getClass();
        setPanelCardContent((LinearLayout) viewFindViewById4);
        LayoutTransition layoutTransition = getPanelCard().getLayoutTransition();
        layoutTransition.enableTransitionType(4);
        t83.C(layoutTransition);
        LayoutTransition layoutTransition2 = getPanelCardContent().getLayoutTransition();
        layoutTransition2.enableTransitionType(4);
        t83.C(layoutTransition2);
        LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
        layoutTransition3.enableTransitionType(4);
        layoutTransition3.disableTransitionType(2);
        t83.C(layoutTransition3);
        layoutTransition3.addTransitionListener(this.b0);
        FrameLayout expandBtnArea = getExpandBtnArea();
        expandBtnArea.getLayoutTransition().enableTransitionType(4);
        LayoutTransition layoutTransition4 = expandBtnArea.getLayoutTransition();
        layoutTransition4.getClass();
        t83.C(layoutTransition4);
        expandBtnArea.setOnClickListener(new vv(21, this));
        getLayoutTransition().enableTransitionType(4);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        rn2 panelActions;
        if (z2) {
            setAnimatingExpand(true);
            getExpandAnimHandler().removeCallbacks(getExpandAnimRunnable());
            getExpandAnimHandler().postDelayed(getExpandAnimRunnable(), getDeviceAnimationDuration());
        } else {
            setAnimatingExpand(false);
        }
        if (z2 && (panelActions = getPanelActions()) != null) {
            ((eo2) ((vm2) panelActions).b).h();
        }
        setExpanded(z);
        if (this.I) {
            setFirstExpand(false);
            eo2 eo2Var = eo2.O;
            if (eo2Var != null) {
                eo2Var.q();
            }
            post(new ra(8));
        }
        this.b0.a = true;
        if (z) {
            q(false);
            PanelShortcuts panelShortcuts = getPanelShortcuts();
            int size = getWrappers().size();
            int i = PanelShortcuts.Y0;
            panelShortcuts.x0(size, true);
            J(true, z2);
        }
        Q();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        setColorData(v50Var);
        super.setAccentColorData(v50Var);
        getExpandBtn().setImageTintList(ColorStateList.valueOf(v50Var.b));
        getPanelShortcuts().setItemBackgroundColor(v50Var.b);
        getPanelShortcuts().setItemIconColor(x60.c(v50Var.b) > 0.4d ? -16777216 : -1);
    }

    public final void setColorData(v50 v50Var) {
        v50Var.getClass();
        this.a0 = v50Var;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        float itemSpacing = (get_wrapperThickness() * 0.5f) + getItemSpacing();
        MyCardView panelCard = getPanelCard();
        if (f > itemSpacing) {
            f = itemSpacing;
        }
        panelCard.setRadius(f);
    }

    public final void setExpandBtn(AppCompatImageView appCompatImageView) {
        appCompatImageView.getClass();
        this.V = appCompatImageView;
    }

    public final void setExpandBtnArea(FrameLayout frameLayout) {
        frameLayout.getClass();
        this.W = frameLayout;
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        P();
        getExpandBtnArea().setPadding(i, getExpandBtnArea().getPaddingTop(), i, getExpandBtnArea().getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = getSliderArea().getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        t83.D(getPanelCard(), i, getPanelElevation());
        Iterator<T> it = getWrappers().iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setPanelBackgroundColor(i);
        }
    }

    public final void setPanelCard(MyCardView myCardView) {
        myCardView.getClass();
        this.T = myCardView;
    }

    public final void setPanelCardContent(LinearLayout linearLayout) {
        linearLayout.getClass();
        this.U = linearLayout;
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
        ViewGroup.LayoutParams layoutParams = getPanelCard().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        R();
        P();
    }
}
