package defpackage;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import com.tombayley.volumepanel.service.ui.views.SliderArea;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dp2 extends vo2 {
    public SliderArea P;
    public final LinkedList Q;
    public Handler R;
    public final float S;

    public dp2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Q = new LinkedList();
        this.S = d55.o(context, 15);
    }

    public static void L(dp2 dp2Var, int i, mi1 mi1Var) {
        if (i == 0 || dp2Var.e || !dp2Var.n) {
            return;
        }
        mi1Var.getView().setVisibility(4);
    }

    @Override // defpackage.vo2
    public void C() {
        this.s.clear();
        setSpacingPx(getItemSpacing());
        setCornerRadiusPx(get_cornerRadius());
        PanelShortcuts panelShortcuts = getPanelShortcuts();
        int size = getTypes().size();
        int i = PanelShortcuts.Y0;
        panelShortcuts.x0(size, true);
        if (i()) {
            getPanelShortcuts().setFixedHeight(true);
        } else {
            getPanelShortcuts().setAutoFit(true);
        }
        G();
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).getSlider().setSliderJumpToTouch(getSliderJumpToTouch());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void H(final boolean r11, boolean r12) {
        /*
            r10 = this;
            java.util.LinkedList r0 = r10.Q
            int r1 = r0.size()
            if (r1 != 0) goto La
            goto L9e
        La:
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            r2.getClass()
            mi1 r2 = (defpackage.mi1) r2
            if (r11 == 0) goto L17
            goto L1d
        L17:
            w73 r3 = new w73
            r3.<init>(r0)
            r0 = r3
        L1d:
            android.os.Handler r3 = r10.R
            if (r3 != 0) goto L28
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r10.R = r3
        L28:
            android.os.Handler r3 = r10.R
            r3.getClass()
            r4 = 0
            r3.removeCallbacksAndMessages(r4)
            com.tombayley.volumepanel.service.ui.views.SliderArea r3 = r10.getSliderArea()
            android.animation.LayoutTransition r3 = r3.getLayoutTransition()
            if (r3 == 0) goto L40
            r5 = 200(0xc8, double:9.9E-322)
            r3.setDuration(r5)
        L40:
            sn2 r3 = r10.getPanelPosition()
            int r3 = r3.ordinal()
            float r5 = r10.S
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L57
            if (r3 == r7) goto L58
            if (r3 == r6) goto L57
            r8 = 3
            if (r3 == r8) goto L58
            r5 = 0
            goto L58
        L57:
            float r5 = -r5
        L58:
            int r3 = r0.size()
            int r3 = r3 - r6
            if (r3 > 0) goto L60
            goto L61
        L60:
            r7 = r3
        L61:
            if (r12 == 0) goto L69
            r12 = 1120403456(0x42c80000, float:100.0)
            float r3 = (float) r7
            float r12 = r12 / r3
            long r6 = (long) r12
            goto L6b
        L69:
            r6 = 0
        L6b:
            java.util.Iterator r12 = r0.iterator()
        L6f:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r12.next()
            int r3 = r1 + 1
            if (r1 < 0) goto L9a
            mi1 r0 = (defpackage.mi1) r0
            boolean r8 = defpackage.um1.d(r0, r2)
            if (r8 != 0) goto L98
            android.view.View r0 = r0.getView()
            android.os.Handler r8 = r10.R
            r8.getClass()
            cp2 r9 = new cp2
            r9.<init>()
            long r0 = (long) r1
            long r0 = r0 * r6
            r8.postDelayed(r9, r0)
        L98:
            r1 = r3
            goto L6f
        L9a:
            defpackage.ei4.A()
            throw r4
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp2.H(boolean, boolean):void");
    }

    public final void I(int i, mi1 mi1Var) {
        mi1Var.getClass();
        View view = mi1Var.getView();
        if (view.getTranslationZ() + view.getElevation() <= 0.0f) {
            return;
        }
        mi1Var.getView().setTranslationZ(getPanelPosition() == sn2.b ? (getTypes().size() - 1) - i : i);
    }

    public void J(boolean z, boolean z2) {
        int i = 0;
        for (Object obj : this.Q) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            if (i != 0) {
                mi1Var.getView().setVisibility(z ? 0 : 8);
            }
            i = i2;
        }
    }

    public void K() {
        if (getPanelPosition().ordinal() != 0) {
            return;
        }
        vn vnVar = new vn();
        vnVar.K(new mm2(this, 1));
        g24.a(getSliderArea(), vnVar);
    }

    public final void M() {
        if (i() && getSliderArea().getFlexLines().size() != 0) {
            int i = getSliderArea().getFlexLines().get(0).h;
            if (getTypes().size() > i && i != 0) {
                PanelShortcuts panelShortcuts = getPanelShortcuts();
                int i2 = PanelShortcuts.Y0;
                panelShortcuts.x0(i, true);
            } else {
                PanelShortcuts panelShortcuts2 = getPanelShortcuts();
                int size = getTypes().size();
                int i3 = PanelShortcuts.Y0;
                panelShortcuts2.x0(size, true);
            }
        }
    }

    public final void N() {
        Integer usableScreenHeight = getUsableScreenHeight();
        if (usableScreenHeight != null) {
            int iIntValue = usableScreenHeight.intValue();
            measure(0, 0);
            int measuredHeight = getMeasuredHeight();
            if (measuredHeight == 0) {
                return;
            }
            int sliderLengthScaledOld = measuredHeight - getSliderLengthScaledOld();
            setSliderLengthScaled(get_sliderLength() + sliderLengthScaledOld < iIntValue ? get_sliderLength() : Math.min(iIntValue, iIntValue - sliderLengthScaledOld));
        }
    }

    public void O(mi1 mi1Var, int i, o44 o44Var) {
        mi1Var.getClass();
        o44Var.getClass();
        ut3 ut3Var = xt3.a;
        int iK = xt3.k(getStyle(), o44Var, i);
        if (j(iK, o44Var)) {
            mi1Var.setSliderIcon(iK);
        }
    }

    @Override // defpackage.vo2
    public void f(FrameLayout frameLayout, tn2 tn2Var, on2 on2Var) {
        float translationX;
        boolean z = tn2Var == tn2.b;
        float visiblePanelWidth = getVisiblePanelWidth();
        wd3 wd3Var = z ? wd3.a : wd3.b;
        xd3 xd3Var = getPanelPosition() == sn2.a ? xd3.b : xd3.a;
        int iOrdinal = getPanelPosition().ordinal();
        float f = 0.0f;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                visiblePanelWidth = 0.0f;
                vd3 vd3Var = new vd3(f, visiblePanelWidth, xd3Var, wd3Var);
                getScreenAnimator().c(this, vd3Var);
                frameLayout.post(new ya0(this, vd3Var, on2Var, 11));
            }
            translationX = z ? visiblePanelWidth : getTranslationX();
            if (z) {
            }
            f = translationX;
            vd3 vd3Var2 = new vd3(f, visiblePanelWidth, xd3Var, wd3Var);
            getScreenAnimator().c(this, vd3Var2);
            frameLayout.post(new ya0(this, vd3Var2, on2Var, 11));
        }
        translationX = z ? -visiblePanelWidth : getTranslationX();
        if (!z) {
            f = -visiblePanelWidth;
        }
        visiblePanelWidth = f;
        f = translationX;
        vd3 vd3Var22 = new vd3(f, visiblePanelWidth, xd3Var, wd3Var);
        getScreenAnimator().c(this, vd3Var22);
        frameLayout.post(new ya0(this, vd3Var22, on2Var, 11));
    }

    public final SliderArea getSliderArea() {
        SliderArea sliderArea = this.P;
        if (sliderArea != null) {
            return sliderArea;
        }
        um1.w("sliderArea");
        throw null;
    }

    public final float getSoloWrapperMoveDist() {
        return this.S;
    }

    public final Handler getWrapperAnimateHandler() {
        return this.R;
    }

    public final LinkedList<mi1> getWrappers() {
        return this.Q;
    }

    @Override // defpackage.vo2
    public void m(boolean z) {
        super.m(z);
        w(z);
    }

    @Override // defpackage.vo2
    public void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        int i3 = (int) ((i / i2) * 100.0f);
        for (mi1 mi1Var : this.Q) {
            if (mi1Var.getType() == o44Var) {
                O(mi1Var, i3, o44Var);
                if (mi1Var.getSlider().getSliderProgress() < 0.0f || ((int) Math.ceil((r8 * r7) / 100.0f)) != i) {
                    mi1Var.a(i3, getAnimateSliderProgressSets());
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.vo2, android.view.View
    public void onFinishInflate() {
        View viewFindViewById = findViewById(R.id.slider_area);
        viewFindViewById.getClass();
        setSliderArea((SliderArea) viewFindViewById);
        super.onFinishInflate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (i()) {
            return;
        }
        getPanelShortcuts().v0(getMeasuredWidth());
    }

    @Override // defpackage.vo2
    public void s(boolean z, boolean z2) {
        t(z, z2);
        J(z, z2);
        K();
    }

    @Override // defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        getPanelShortcuts().setItemIconColor(v50Var.b);
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setAccentColorData(v50Var);
        }
    }

    @Override // defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        LinkedList linkedList = this.Q;
        if (linkedList.size() == 0) {
            return;
        }
        float f2 = get_wrapperThickness() * 0.5f;
        if (f > f2) {
            f = f2;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setCornerRadius(f);
        }
    }

    @Override // defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setPanelBackgroundColor(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    @Override // defpackage.vo2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPanelPositionSide(defpackage.sn2 r7) {
        /*
            r6 = this;
            r7.getClass()
            super.setPanelPositionSide(r7)
            android.content.Context r0 = r6.getContext()
            r0.getClass()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.getLayoutDirection()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1f
            r0 = r2
            goto L20
        L1f:
            r0 = r1
        L20:
            int r7 = r7.ordinal()
            r3 = 3
            r4 = 2
            java.util.LinkedList r5 = r6.Q
            if (r7 == 0) goto L49
            if (r7 == r2) goto L45
            if (r7 == r4) goto L41
            if (r7 == r3) goto L32
            goto L9a
        L32:
            r5.getClass()
            w73 r7 = new w73
            r7.<init>(r5)
            r0 = 80
            r5 = r3
            r3 = r0
            r0 = r5
        L3f:
            r5 = r7
            goto L52
        L41:
            r3 = 48
            r0 = r4
            goto L52
        L45:
            r0 = r0 ^ 1
            r3 = 5
            goto L52
        L49:
            r5.getClass()
            w73 r7 = new w73
            r7.<init>(r5)
            goto L3f
        L52:
            ut3 r7 = r6.getStyle()
            ut3 r2 = defpackage.ut3.g
            if (r7 != r2) goto L5b
            goto L5c
        L5b:
            r4 = r0
        L5c:
            com.tombayley.volumepanel.service.ui.views.SliderArea r7 = r6.getSliderArea()
            r7.setFlexDirection(r4)
            com.tombayley.volumepanel.service.ui.views.SliderArea r7 = r6.getSliderArea()
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            boolean r0 = r7 instanceof android.widget.LinearLayout.LayoutParams
            if (r0 == 0) goto L74
            android.widget.LinearLayout$LayoutParams r7 = (android.widget.LinearLayout.LayoutParams) r7
            r7.gravity = r3
            goto L7c
        L74:
            boolean r0 = r7 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L7c
            android.widget.FrameLayout$LayoutParams r7 = (android.widget.FrameLayout.LayoutParams) r7
            r7.gravity = r3
        L7c:
            java.util.Iterator r7 = r5.iterator()
        L80:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r7.next()
            int r2 = r1 + 1
            if (r1 < 0) goto L95
            mi1 r0 = (defpackage.mi1) r0
            r6.I(r1, r0)
            r1 = r2
            goto L80
        L95:
            defpackage.ei4.A()
            r6 = 0
            throw r6
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp2.setPanelPositionSide(sn2):void");
    }

    public final void setSliderArea(SliderArea sliderArea) {
        sliderArea.getClass();
        this.P = sliderArea;
    }

    @Override // defpackage.vo2
    public void setSliderJumpToTouchValue(boolean z) {
        super.setSliderJumpToTouchValue(z);
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).getSlider().setSliderJumpToTouch(getSliderJumpToTouch());
        }
    }

    @Override // defpackage.vo2
    public void setSpacingPx(int i) {
        super.setSpacingPx(i);
        setWrapperSpacing(i);
    }

    public final void setWrapperAnimateHandler(Handler handler) {
        this.R = handler;
    }

    public void setWrapperSpacing(int i) {
        int i2 = (int) (i / 2.0f);
        for (mi1 mi1Var : this.Q) {
            ViewGroup.LayoutParams layoutParams = mi1Var.getView().getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.rightMargin = i2;
            mi1Var.getView().requestLayout();
        }
    }

    @Override // defpackage.vo2
    public void w(boolean z) {
        for (mi1 mi1Var : this.Q) {
            mi1Var.h(z && mi1Var.getView().getVisibility() == 0);
        }
    }
}
