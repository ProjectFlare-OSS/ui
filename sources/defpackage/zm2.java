package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zm2 extends dp2 {
    public MyCardView T;
    public ViewGroup U;
    public ArrowAnim V;
    public final int W;

    public zm2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.W = d55.o(context, 500);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        A(this.V);
    }

    @Override // defpackage.vo2
    public final void D() {
        if (this.T != null) {
            getPanelCard().setTouchListener(getInterceptTouchListener());
        }
    }

    public void P() {
        ArrowAnim arrowAnim = this.V;
        arrowAnim.getClass();
        ViewGroup.LayoutParams layoutParams = arrowAnim.getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = ym2.a[getPanelPosition().ordinal()] == 1 ? 48 : 80;
    }

    public void Q() {
        ArrowAnim arrowAnim = this.V;
        arrowAnim.getClass();
        arrowAnim.getLayoutParams().height = get_wrapperThickness();
        ArrowAnim arrowAnim2 = this.V;
        arrowAnim2.getClass();
        arrowAnim2.requestLayout();
    }

    public final void R() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(-1);
            mi1Var.setSliderHeight(get_wrapperThickness());
        }
        Q();
    }

    @Override // defpackage.vo2
    public final void e() {
        LayoutTransition layoutTransition;
        LayoutTransition layoutTransition2 = getLayoutTransition();
        if (layoutTransition2 != null) {
            layoutTransition2.disableTransitionType(4);
        }
        ViewGroup viewGroup = this.U;
        if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null) {
            return;
        }
        layoutTransition.disableTransitionType(4);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void f(FrameLayout frameLayout, tn2 tn2Var, on2 on2Var) {
        float translationY;
        boolean z = tn2Var == tn2.b;
        float visiblePanelHeight = getVisiblePanelHeight();
        wd3 wd3Var = z ? wd3.a : wd3.b;
        xd3 xd3Var = getPanelPosition() == sn2.c ? xd3.c : xd3.d;
        int iOrdinal = getPanelPosition().ordinal();
        float f = 0.0f;
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                visiblePanelHeight = 0.0f;
                vd3 vd3Var = new vd3(f, visiblePanelHeight, xd3Var, wd3Var);
                getScreenAnimator().c(this, vd3Var);
                frameLayout.post(new ya0(this, vd3Var, on2Var, 9));
            }
            translationY = z ? visiblePanelHeight : getTranslationY();
            if (z) {
            }
            f = translationY;
            vd3 vd3Var2 = new vd3(f, visiblePanelHeight, xd3Var, wd3Var);
            getScreenAnimator().c(this, vd3Var2);
            frameLayout.post(new ya0(this, vd3Var2, on2Var, 9));
        }
        translationY = z ? -visiblePanelHeight : getTranslationY();
        if (!z) {
            f = -visiblePanelHeight;
        }
        visiblePanelHeight = f;
        f = translationY;
        vd3 vd3Var22 = new vd3(f, visiblePanelHeight, xd3Var, wd3Var);
        getScreenAnimator().c(this, vd3Var22);
        frameLayout.post(new ya0(this, vd3Var22, on2Var, 9));
    }

    public final ArrowAnim getExpandBtn() {
        return this.V;
    }

    public int getMaxPanelWidth() {
        return this.W;
    }

    public final MyCardView getPanelCard() {
        MyCardView myCardView = this.T;
        if (myCardView != null) {
            return myCardView;
        }
        um1.w("panelCard");
        throw null;
    }

    public final ViewGroup getPanelCardContent() {
        return this.U;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return getPanelCard().getWidth();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        int i3 = (int) ((i / i2) * 100.0f);
        for (mi1 mi1Var : getWrappers()) {
            if (mi1Var.getType() == o44Var) {
                O(mi1Var, i3, o44Var);
                if (mi1Var.getSlider().getSliderProgress() < 0.0f || ((int) Math.ceil((r5 * r7) / 100.0f)) != i) {
                    mi1Var.a(i3, true);
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public void onFinishInflate() {
        LayoutTransition layoutTransition;
        super.onFinishInflate();
        this.V = (ArrowAnim) findViewById(R.id.expand_btn);
        View viewFindViewById = findViewById(R.id.panel_card);
        viewFindViewById.getClass();
        setPanelCard((MyCardView) viewFindViewById);
        this.U = (ViewGroup) findViewById(R.id.panel_card_content);
        LayoutTransition layoutTransition2 = getLayoutTransition();
        if (layoutTransition2 != null) {
            layoutTransition2.enableTransitionType(4);
        }
        ViewGroup viewGroup = this.U;
        if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null) {
            return;
        }
        layoutTransition.enableTransitionType(4);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void s(boolean z, boolean z2) {
        super.s(z, z2);
        if (getPanelPosition() == sn2.c) {
            vn vnVar = new vn();
            vnVar.K(new um2(z, this, 1));
            g24.a(getSliderArea(), vnVar);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        getPanelCard().setRadius(f);
    }

    public final void setExpandBtn(ArrowAnim arrowAnim) {
        this.V = arrowAnim;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
        t83.D(getPanelCard(), i, getPanelElevation());
        int i2 = x60.c(i) > 0.4d ? -16777216 : -1;
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.8f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.8f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
        getPanelShortcuts().setItemIconColor(iArgb);
        Iterator<T> it = getWrappers().iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setPanelBackgroundColor(i);
        }
        ArrowAnim arrowAnim = this.V;
        arrowAnim.getClass();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArgb);
        colorStateListValueOf.getClass();
        arrowAnim.setArrowColor(colorStateListValueOf);
    }

    public final void setPanelCard(MyCardView myCardView) {
        myCardView.getClass();
        this.T = myCardView;
    }

    public final void setPanelCardContent(ViewGroup viewGroup) {
        this.U = viewGroup;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        int i;
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        if (ym2.a[sn2Var.ordinal()] == 1) {
            if (!um1.d(getChildAt(1), getPanelShortcuts())) {
                removeView(getPanelShortcuts());
                addView(getPanelShortcuts());
            }
            i = 48;
        } else {
            if (!um1.d(getChildAt(0), getPanelShortcuts())) {
                removeView(getPanelShortcuts());
                addView(getPanelShortcuts(), 0);
            }
            i = 80;
        }
        setGravity(i);
        P();
        setSpacingPx(getItemSpacing());
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
    }

    @Override // defpackage.vo2
    public void setSliderLengthDp(int i) {
        super.setSliderLengthDp(i);
        R();
    }

    @Override // defpackage.dp2
    public void setWrapperSpacing(int i) {
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        R();
    }

    @Override // defpackage.vo2
    public final void x() {
        LayoutTransition layoutTransition;
        getLayoutTransition().disableTransitionType(4);
        ViewGroup viewGroup = this.U;
        if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null) {
            return;
        }
        layoutTransition.disableTransitionType(4);
    }

    @Override // defpackage.vo2
    public final void y() {
        LayoutTransition layoutTransition;
        getLayoutTransition().enableTransitionType(4);
        ViewGroup viewGroup = this.U;
        if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null) {
            return;
        }
        layoutTransition.enableTransitionType(4);
    }
}
