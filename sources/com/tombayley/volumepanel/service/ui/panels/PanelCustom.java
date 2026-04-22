package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.LenientTypeAdapterFactory;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import defpackage.ah0;
import defpackage.bc1;
import defpackage.bd1;
import defpackage.be3;
import defpackage.bh4;
import defpackage.bk1;
import defpackage.bm;
import defpackage.cn3;
import defpackage.d55;
import defpackage.dp2;
import defpackage.e20;
import defpackage.ec1;
import defpackage.ei4;
import defpackage.el3;
import defpackage.eo2;
import defpackage.f62;
import defpackage.fi0;
import defpackage.g24;
import defpackage.gm2;
import defpackage.ii0;
import defpackage.io2;
import defpackage.ji0;
import defpackage.jt3;
import defpackage.ki4;
import defpackage.ll0;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om2;
import defpackage.on2;
import defpackage.pl0;
import defpackage.pm2;
import defpackage.pm3;
import defpackage.qm2;
import defpackage.rm2;
import defpackage.sm2;
import defpackage.sn2;
import defpackage.t83;
import defpackage.tm3;
import defpackage.tn2;
import defpackage.tt3;
import defpackage.um1;
import defpackage.um2;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vd3;
import defpackage.vk5;
import defpackage.vl5;
import defpackage.vm2;
import defpackage.vn;
import defpackage.vz3;
import defpackage.wd3;
import defpackage.x60;
import defpackage.xd3;
import defpackage.xt3;
import defpackage.ya0;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelCustom extends dp2 {
    public static final /* synthetic */ int l0 = 0;
    public final ut3 T;
    public MyCardView U;
    public ji0 V;
    public final LinkedList W;
    public final LinkedList a0;
    public v50 b0;
    public int c0;
    public CardView d0;
    public ArrowAnim e0;
    public final int f0;
    public final int g0;
    public boolean h0;
    public boolean i0;
    public rm2 j0;
    public final vm2 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelCustom(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.x;
        this.W = new LinkedList();
        this.a0 = new LinkedList();
        this.f0 = d55.o(context, 500);
        this.g0 = d55.o(context, 4);
        this.k0 = new vm2(0, this);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        if (getWrappers().size() == 0) {
            return;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        A(((WrapperCustom) mi1Var).getExpandBtn());
        ArrowAnim arrowAnim = this.e0;
        if (arrowAnim != null) {
            A(arrowAnim);
        } else {
            um1.w("expandBtn");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        w(false);
        if (this.V == null) {
            return;
        }
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Iterator<T> it = getTypes().iterator();
        int i = 0;
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                m0();
                B(false);
                k();
                if (!this.i0) {
                    f0(true);
                }
                ji0 customStyleData = getCustomStyleData();
                Context context = getContext();
                context.getClass();
                fi0 fi0VarE = customStyleData.e(context);
                CardView cardView = this.d0;
                if (cardView == null) {
                    um1.w("expandBtnCard");
                    throw null;
                }
                cardView.setVisibility(fi0VarE != fi0.b ? 8 : 0);
                super.C();
                post(new f62(6, this));
                setSliderCornerRadiusDp(getCustomStyleData().C());
                k0();
                j0();
                e0();
                return;
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) next;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_custom, (ViewGroup) null);
            viewInflate.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) viewInflate;
            wrapperCustom.setMainWrapper(i == 0);
            wrapperCustom.setType(o44Var);
            wrapperCustom.i(getCustomStyleData(), false);
            sn2 panelPosition = getPanelPosition();
            panelPosition.getClass();
            sn2 sn2Var = wrapperCustom.C;
            if (sn2Var == null || sn2Var != panelPosition) {
                wrapperCustom.C = panelPosition;
            }
            Q(wrapperCustom);
            wrapperCustom.setPanelActions(getPanelActions());
            dp2.L(this, i, wrapperCustom);
            if (i == 0) {
                wrapperCustom.getExpandBtnContainer().setOnClickListener(new om2(this, i2));
            }
            wrapperCustom.setSliderListener(new bk1(this, o44Var, wrapperCustom, 17));
            if (!this.n) {
                bh4 bh4Var = wrapperCustom.J;
                bh4Var.a = 5;
                bh4Var.b = 10;
                ah0 ah0Var = wrapperCustom.r;
                if (ah0Var != null) {
                    ah0.g(ah0Var, String.valueOf(5), String.valueOf(wrapperCustom.J.b), 4);
                }
            }
            getWrappers().add(wrapperCustom);
            getSliderArea().addView(wrapperCustom);
            i = i3;
        }
    }

    @Override // defpackage.vo2
    public final void D() {
        if (this.V == null) {
            return;
        }
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int iOrdinal = customStyleData.k1(context).ordinal();
        if (iOrdinal == 0) {
            if (!this.n) {
                getSliderArea().setTouchListener(getInterceptTouchListener());
            }
            if (this.U != null) {
                getPanelCard().setTouchListener(null);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            ki4.a();
            return;
        }
        getSliderArea().setTouchListener(null);
        if (this.U != null) {
            getPanelCard().setTouchListener(getInterceptTouchListener());
        }
    }

    @Override // defpackage.vo2
    public final void F() {
        super.F();
        N();
        m0();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    @Override // defpackage.dp2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(boolean r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.service.ui.panels.PanelCustom.H(boolean, boolean):void");
    }

    @Override // defpackage.dp2
    public final void J(boolean z, boolean z2) {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        if (customStyleData.k1(context) == ii0.a) {
            H(z, z2);
            return;
        }
        LayoutTransition layoutTransition = getSliderArea().getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.setDuration(300L);
        }
        super.J(z, z2);
    }

    @Override // defpackage.dp2
    public final void O(mi1 mi1Var, int i, o44 o44Var) {
        String strP;
        o44Var.getClass();
        if (this.V == null) {
            return;
        }
        switch (o44Var.ordinal()) {
            case 0:
                strP = getCustomStyleData().p();
                break;
            case 1:
                strP = getCustomStyleData().r();
                break;
            case 2:
                strP = getCustomStyleData().q();
                break;
            case 3:
                strP = getCustomStyleData().m();
                break;
            case 4:
                strP = getCustomStyleData().n();
                break;
            case 5:
                strP = getCustomStyleData().s();
                break;
            case 6:
                strP = getCustomStyleData().o();
                break;
            case 7:
                strP = getCustomStyleData().t();
                break;
            case 8:
                strP = getCustomStyleData().u();
                break;
            default:
                ki4.a();
                return;
        }
        ut3 ut3Var = xt3.a;
        strP.getClass();
        int iK = xt3.k(xt3.x(strP), o44Var, i);
        if (j(iK, o44Var)) {
            mi1Var.setSliderIcon(iK);
        }
    }

    public final void Q(WrapperCustom wrapperCustom) {
        if (this.V == null) {
            return;
        }
        Context context = getContext();
        context.getClass();
        wrapperCustom.setSliderThicknessPx(d55.p(context, Integer.valueOf(getCustomStyleData().J())));
        h0(wrapperCustom);
        ji0 customStyleData = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        pm3 pm3VarI1 = customStyleData.i1(context2);
        SliderMaster slider = wrapperCustom.getSlider();
        slider.setDirection(pm3VarI1);
        slider.f();
    }

    public final gm2 R() {
        bc1 bc1Var = new bc1();
        bc1Var.b(get_cornerRadius());
        Context context = getContext();
        context.getClass();
        bc1Var.d(d55.p(context, Integer.valueOf(getCustomStyleData().y())));
        int[] iArrX = getCustomStyleData().x();
        iArrX.getClass();
        bc1Var.a(new ArrayList(bm.o0(iArrX)));
        this.W.add(bc1Var);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setDuration(getCustomStyleData().v());
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new pm2(this, bc1Var, valueAnimatorOfFloat, 0));
        this.a0.add(valueAnimatorOfFloat);
        return new gm2(bc1Var, valueAnimatorOfFloat);
    }

    public final void S(boolean z) {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int iOrdinal = customStyleData.e(context).ordinal();
        if (iOrdinal == 0) {
            CardView cardView = this.d0;
            if (cardView == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            cardView.setVisibility(8);
        } else {
            if (iOrdinal != 1) {
                ki4.a();
                return;
            }
            CardView cardView2 = this.d0;
            if (cardView2 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            cardView2.setVisibility(0);
            int iOrdinal2 = getPanelPosition().ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                CardView cardView3 = this.d0;
                if (cardView3 == null) {
                    um1.w("expandBtnCard");
                    throw null;
                }
                X(cardView3, false, true);
            } else if (iOrdinal2 == 2) {
                CardView cardView4 = this.d0;
                if (cardView4 == null) {
                    um1.w("expandBtnCard");
                    throw null;
                }
                X(cardView4, false, true);
            } else if (iOrdinal2 == 3) {
                CardView cardView5 = this.d0;
                if (cardView5 == null) {
                    um1.w("expandBtnCard");
                    throw null;
                }
                X(cardView5, true, true);
            }
        }
        T(false);
        if (z) {
            f0(false);
        }
        j0();
        a(true);
    }

    public final void T(boolean z) {
        if (z) {
            V();
            return;
        }
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperCustom) mi1Var).m();
        }
        m0();
    }

    public final void U() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            wrapperCustom.r();
            wrapperCustom.setTranslationX(0.0f);
            wrapperCustom.setTranslationY(0.0f);
            wrapperCustom.p();
        }
        D();
        d0();
        Y();
        n0();
        Context context = getContext();
        context.getClass();
        setCornerRadiusPx(d55.p(context, Integer.valueOf(getCustomStyleData().i())));
    }

    public final void V() {
        HashMap map = new HashMap();
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            o44 type = wrapperCustom.getType();
            type.getClass();
            map.put(type, wrapperCustom.getCachedState());
        }
        b();
        C();
        a(true);
        this.s.clear();
        for (mi1 mi1Var2 : getWrappers()) {
            mi1Var2.getClass();
            WrapperCustom wrapperCustom2 = (WrapperCustom) mi1Var2;
            if (map.containsKey(wrapperCustom2.getType())) {
                o44 type2 = wrapperCustom2.getType();
                type2.getClass();
                Object obj = map.get(type2);
                obj.getClass();
                bh4 bh4Var = (bh4) obj;
                wrapperCustom2.setCachedState(bh4Var);
                int i = bh4Var.a;
                int i2 = bh4Var.b;
                o44 type3 = wrapperCustom2.getType();
                type3.getClass();
                n(i, i2, type3);
            }
        }
    }

    public final void W(ji0 ji0Var, boolean z) {
        setCustomStyleData(ji0Var);
        if (z) {
            V();
            return;
        }
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            int i = WrapperCustom.M;
            ((WrapperCustom) mi1Var).i(ji0Var, true);
        }
    }

    public final void X(View view, boolean z, boolean z2) {
        int iIndexOfChild = indexOfChild(getPanelCard());
        int iIndexOfChild2 = indexOfChild(view);
        if (z) {
            int i = z2 ? 0 : iIndexOfChild - 1;
            int i2 = i >= 0 ? i : 0;
            if (iIndexOfChild2 == i2) {
                return;
            }
            view.getClass();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            addView(view, i2);
            return;
        }
        if (z) {
            return;
        }
        int iO = ll0.o(z2 ? getChildCount() - 1 : iIndexOfChild + 1, 0, getChildCount() - 1);
        if (iIndexOfChild2 == iO) {
            return;
        }
        view.getClass();
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        addView(view, iO);
    }

    public final void Y() {
        this.W.clear();
        LinkedList<ValueAnimator> linkedList = this.a0;
        for (ValueAnimator valueAnimator : linkedList) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        linkedList.clear();
        getSliderArea().setForeground(null);
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperCustom) mi1Var).setPanelOutline(null);
        }
        CardView cardView = this.d0;
        if (cardView == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        cardView.setForeground(null);
        int[] iArrX = getCustomStyleData().x();
        iArrX.getClass();
        if (iArrX.length == 0) {
            this.h0 = false;
        }
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int iOrdinal = customStyleData.k1(context).ordinal();
        if (iOrdinal == 0) {
            for (mi1 mi1Var2 : getWrappers()) {
                gm2 gm2VarR = R();
                bc1 bc1Var = (bc1) gm2VarR.a;
                mi1Var2.getClass();
                ((WrapperCustom) mi1Var2).setPanelOutline(bc1Var);
            }
            this.h0 = false;
        } else {
            if (iOrdinal != 1) {
                ki4.a();
                return;
            }
            gm2 gm2VarR2 = R();
            bc1 bc1Var2 = (bc1) gm2VarR2.a;
            getSliderArea().setForeground(bc1Var2);
            this.h0 = true;
        }
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        int iOrdinal2 = customStyleData2.e(context2).ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 != 1) {
                ki4.a();
                return;
            }
            gm2 gm2VarR3 = R();
            bc1 bc1Var3 = (bc1) gm2VarR3.a;
            CardView cardView2 = this.d0;
            if (cardView2 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            cardView2.setForeground(bc1Var3);
        }
        a0(Z());
        e0();
    }

    public final boolean Z() {
        boolean z;
        rm2 rm2Var = this.j0;
        if ((rm2Var != null ? ((jt3) ((io2) rm2Var).b).h : true) && ((!(z = this.n) || (z && this.u)) && getCustomStyleData().w())) {
            int[] iArrX = getCustomStyleData().x();
            iArrX.getClass();
            if (!(iArrX.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.vo2
    public final void a(boolean z) {
        if (this.V == null) {
            return;
        }
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            if (!wrapperCustom.getHasInitialisedLayout()) {
                wrapperCustom.m();
                m0();
            }
        }
        c0();
        setPanelBackgroundColor(getCustomStyleData().h());
        Y();
    }

    public final void a0(boolean z) {
        LinkedList linkedList = this.a0;
        if (!z || !getCustomStyleData().w()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((ValueAnimator) it.next()).cancel();
            }
            return;
        }
        int[] iArrX = getCustomStyleData().x();
        int size = 0;
        int length = iArrX != null ? iArrX.length : 0;
        int[] iArrX2 = getCustomStyleData().x();
        if (iArrX2 != null) {
            ArrayList arrayList = new ArrayList();
            int length2 = iArrX2.length;
            while (size < length2) {
                int i = iArrX2[size];
                if (i == 0) {
                    arrayList.add(Integer.valueOf(i));
                }
                size++;
            }
            size = arrayList.size();
        }
        if (length < 2 || size == length) {
            return;
        }
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            ((ValueAnimator) it2.next()).start();
        }
    }

    @Override // defpackage.vo2
    public final void b() {
        if (this.V == null) {
            return;
        }
        Boolean boolF = getCustomStyleData().F();
        boolF.getClass();
        setSliderJumpToTouch(boolF.booleanValue());
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        setPanelPosition(customStyleData.f0(context));
        setSliderLengthDp(getCustomStyleData().G());
        setWrapperThicknessDp(getCustomStyleData().c0());
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            Q((WrapperCustom) mi1Var);
        }
        U();
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        setPanelPositionSide(customStyleData2.f0(context2));
        Context context3 = getContext();
        context3.getClass();
        setSpacingPx(d55.o(context3, Integer.valueOf(getCustomStyleData().b0())));
        Context context4 = getContext();
        context4.getClass();
        setCornerRadiusPx(d55.p(context4, Integer.valueOf(getCustomStyleData().i())));
        setSliderCornerRadiusDp(getCustomStyleData().C());
        k0();
        j0();
        e0();
        g0();
    }

    public final void b0() {
        int iArgb;
        if (getCustomStyleData().U()) {
            v50 v50Var = this.b0;
            if (v50Var == null) {
                um1.w("accentColorData");
                throw null;
            }
            iArgb = v50Var.b;
        } else {
            int i = x60.c(this.c0) > 0.4d ? -16777216 : -1;
            iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.85f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.85f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
        }
        getPanelShortcuts().setItemIconColor(iArgb);
        ArrowAnim arrowAnim = this.e0;
        if (arrowAnim == null) {
            um1.w("expandBtn");
            throw null;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArgb);
        colorStateListValueOf.getClass();
        arrowAnim.setArrowColor(colorStateListValueOf);
    }

    public final void c0() {
        int iB;
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        tt3 tt3VarA = customStyleData.a(context);
        int[] iArrL = getCustomStyleData().l();
        int iOrdinal = tt3VarA.ordinal();
        if (iOrdinal == 0) {
            iB = getCustomStyleData().B();
        } else {
            if (iOrdinal != 1) {
                ki4.a();
                return;
            }
            iArrL.getClass();
            iB = 0;
            if (iArrL.length != 0) {
                iB = iArrL[0];
            }
        }
        iArrL.getClass();
        ArrayList arrayList = new ArrayList(bm.o0(iArrL));
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        setAccentColorData(new v50(tt3VarA, iB, new ec1(arrayList, customStyleData2.b(context2), getCustomStyleData().g())));
    }

    public final void d0() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int iOrdinal = customStyleData.k1(context).ordinal();
        if (iOrdinal == 0) {
            t83.D(getPanelCard(), 0, 0.0f);
        } else if (iOrdinal == 1) {
            t83.D(getPanelCard(), getCustomStyleData().h(), getPanelElevation());
        } else {
            ki4.a();
        }
    }

    public final void e0() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        boolean z = customStyleData.k1(context) == ii0.a;
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        boolean zD0 = customStyleData2.d0(context2);
        getPanelCard().setClipToOutline(this.h0 || !z);
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            wrapperCustom.setClipToOutline(wrapperCustom.getHasOutlineOnWrapper() || (z && zD0));
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void f(FrameLayout frameLayout, tn2 tn2Var, on2 on2Var) {
        xd3 xd3Var;
        int visiblePanelWidth;
        float visiblePanelWidth2;
        int visiblePanelWidth3;
        float measuredHeight;
        float translationX;
        wd3 wd3Var;
        float f;
        int iOrdinal = getPanelPosition().ordinal();
        if (iOrdinal != 0) {
            xd3Var = xd3.a;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    xd3Var = xd3.c;
                } else if (iOrdinal != 3) {
                    RuntimeException runtimeException = new RuntimeException("Unexpected panel position");
                    Log.e("VolumeStyles", "", runtimeException);
                    FirebaseCrashlytics.getInstance().recordException(runtimeException);
                } else {
                    xd3Var = xd3.d;
                }
            }
        } else {
            xd3Var = xd3.b;
        }
        int iOrdinal2 = getCustomStyleData().g0().ordinal();
        if (iOrdinal2 == 0) {
            visiblePanelWidth = getVisiblePanelWidth();
            visiblePanelWidth2 = visiblePanelWidth;
        } else {
            if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        ki4.a();
                        return;
                    }
                }
                visiblePanelWidth = getVisiblePanelWidth();
                visiblePanelWidth2 = visiblePanelWidth;
            }
            if (this.e) {
                visiblePanelWidth = getMeasuredWidth();
                visiblePanelWidth2 = visiblePanelWidth;
            } else {
                visiblePanelWidth2 = getVisiblePanelWidth() + (getMeasuredWidth() * 0.3f);
            }
        }
        int iOrdinal3 = getCustomStyleData().g0().ordinal();
        if (iOrdinal3 == 0) {
            visiblePanelWidth3 = getVisiblePanelWidth();
            measuredHeight = visiblePanelWidth3;
        } else {
            if (iOrdinal3 != 1) {
                if (iOrdinal3 != 2) {
                    if (iOrdinal3 != 3) {
                        ki4.a();
                        return;
                    }
                }
                visiblePanelWidth3 = getVisiblePanelWidth();
                measuredHeight = visiblePanelWidth3;
            }
            if (this.e) {
                visiblePanelWidth3 = getMeasuredHeight();
                measuredHeight = visiblePanelWidth3;
            } else {
                measuredHeight = (getMeasuredHeight() * 0.3f) + getVisiblePanelWidth();
            }
        }
        int iOrdinal4 = tn2Var.ordinal();
        if (iOrdinal4 == 0) {
            int iOrdinal5 = getPanelPosition().ordinal();
            if (iOrdinal5 == 0) {
                translationX = getTranslationX();
                visiblePanelWidth2 = -visiblePanelWidth2;
            } else if (iOrdinal5 == 1) {
                translationX = getTranslationX();
            } else if (iOrdinal5 == 2) {
                translationX = getTranslationY();
                visiblePanelWidth2 = -measuredHeight;
            } else if (iOrdinal5 != 3) {
                RuntimeException runtimeException2 = new RuntimeException("Unexpected panel position");
                Log.e("VolumeStyles", "", runtimeException2);
                FirebaseCrashlytics.getInstance().recordException(runtimeException2);
                translationX = getTranslationX();
            } else {
                translationX = getTranslationY();
                visiblePanelWidth2 = translationX;
                wd3Var = wd3.b;
                f = measuredHeight;
            }
            measuredHeight = visiblePanelWidth2;
            visiblePanelWidth2 = translationX;
            wd3Var = wd3.b;
            f = measuredHeight;
        } else {
            if (iOrdinal4 != 1) {
                RuntimeException runtimeException3 = new RuntimeException("Unexpected anim state");
                Log.e("VolumeStyles", "", runtimeException3);
                FirebaseCrashlytics.getInstance().recordException(runtimeException3);
                return;
            }
            int iOrdinal6 = getPanelPosition().ordinal();
            if (iOrdinal6 == 0) {
                visiblePanelWidth2 = -visiblePanelWidth2;
            } else if (iOrdinal6 != 1) {
                if (iOrdinal6 == 2) {
                    visiblePanelWidth2 = -measuredHeight;
                } else if (iOrdinal6 != 3) {
                    RuntimeException runtimeException4 = new RuntimeException("Unexpected panel position");
                    Log.e("VolumeStyles", "", runtimeException4);
                    FirebaseCrashlytics.getInstance().recordException(runtimeException4);
                } else {
                    visiblePanelWidth2 = measuredHeight;
                }
            }
            f = 0.0f;
            wd3Var = wd3.a;
        }
        vd3 vd3Var = new vd3(visiblePanelWidth2, f, xd3Var, wd3Var);
        getScreenAnimator().c(this, vd3Var);
        frameLayout.post(new ya0(this, vd3Var, on2Var, 8));
    }

    public final void f0(boolean z) {
        int iOrdinal = getPanelPosition().ordinal();
        if (iOrdinal == 0) {
            CardView cardView = this.d0;
            if (cardView == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
            layoutParams.getClass();
            ((LinearLayout.LayoutParams) layoutParams).gravity = 3;
        } else if (iOrdinal == 1) {
            CardView cardView2 = this.d0;
            if (cardView2 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = cardView2.getLayoutParams();
            layoutParams2.getClass();
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 5;
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            CardView cardView3 = this.d0;
            if (cardView3 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = cardView3.getLayoutParams();
            layoutParams3.getClass();
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 17;
        }
        if (z) {
            S(false);
        }
    }

    @Override // defpackage.vo2
    public final void g() throws IOException {
        if (this.V == null) {
            Context context = getContext();
            context.getClass();
            ji0 ji0VarJ = vk5.j(context);
            Context context2 = getContext();
            context2.getClass();
            try {
                ji0VarJ = vl5.C(context2);
            } catch (FileNotFoundException unused) {
                bd1 bd1Var = new bd1();
                bd1Var.e.add(new LenientTypeAdapterFactory());
                String strI = bd1Var.a().i(ji0VarJ);
                FileOutputStream fileOutputStreamOpenFileOutput = context2.openFileOutput("current_custom_style", 0);
                try {
                    byte[] bytes = strI.getBytes(e20.a);
                    bytes.getClass();
                    fileOutputStreamOpenFileOutput.write(bytes);
                    fileOutputStreamOpenFileOutput.close();
                } finally {
                }
            }
            W(ji0VarJ, false);
        }
        super.g();
    }

    public final void g0() {
        be3 be3Var;
        getScreenAnimator().a(this);
        int iOrdinal = getCustomStyleData().g0().ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            int i2 = 2;
            if (iOrdinal == 1) {
                be3Var = new be3(i2);
            } else if (iOrdinal != 2) {
                int i3 = 3;
                if (iOrdinal != 3) {
                    ki4.a();
                    return;
                }
                be3Var = new be3(i3);
            } else {
                be3Var = new be3(0);
            }
        } else {
            be3Var = new be3(i);
        }
        setScreenAnimator(be3Var);
    }

    public final rm2 getAnimatorsEnabledCallback() {
        return this.j0;
    }

    public final ji0 getCustomStyleData() {
        ji0 ji0Var = this.V;
        if (ji0Var != null) {
            return ji0Var;
        }
        um1.w("customStyleData");
        throw null;
    }

    public int getMaxPanelWidth() {
        return this.f0;
    }

    public final MyCardView getPanelCard() {
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            return myCardView;
        }
        um1.w("panelCard");
        throw null;
    }

    @Override // defpackage.vo2
    public el3 getShortcutCreatedListener() {
        return this.k0;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return i() ? getSliderArea().getHeight() : getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return i() ? get_wrapperThickness() : getPanelCard().getWidth();
    }

    @Override // defpackage.vo2
    public WindowManager.LayoutParams getWindowParams() {
        int maxPanelWidth;
        MyAccessibilityService myAccessibilityService;
        boolean zI = i();
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        boolean z = customStyleData.k1(context) == ii0.b;
        int i = -2;
        if (zI) {
            maxPanelWidth = z ? getWidthForWrapperCardedPanels() : -2;
        } else {
            maxPanelWidth = getMaxPanelWidth();
            eo2 panelManager = getPanelManager();
            if (((panelManager == null || (myAccessibilityService = panelManager.b) == null) ? 0 : myAccessibilityService.w.a) <= maxPanelWidth) {
                maxPanelWidth = -1;
            }
            if (getPanelPosition() != sn2.c) {
                i = -1;
            }
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(maxPanelWidth, i, 2032, android.R.dimen.leanback_setup_alpha_activity_in_bkg_end, -3);
        int iOrdinal = getPanelPosition().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            layoutParams.x = 0;
            eo2 panelManager2 = getPanelManager();
            panelManager2.getClass();
            layoutParams.y = panelManager2.d();
            eo2 panelManager3 = getPanelManager();
            panelManager3.getClass();
            panelManager3.k.d(layoutParams.y);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            layoutParams.x = 0;
            layoutParams.y = 0;
        }
        int iOrdinal2 = getPanelPosition().ordinal();
        layoutParams.gravity = iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? iOrdinal2 != 3 ? 17 : 81 : 49 : 53 : 51;
        return layoutParams;
    }

    public final void h0(WrapperCustom wrapperCustom) {
        wrapperCustom.getSliderModifierScale().b = getCustomStyleData().H();
        cn3 sliderModifierThickness = wrapperCustom.getSliderModifierThickness();
        Context context = getContext();
        context.getClass();
        sliderModifierThickness.c = getCustomStyleData().I() * d55.p(context, Integer.valueOf(getCustomStyleData().J()));
        e0();
    }

    public final void i0() {
        Context context = getContext();
        context.getClass();
        float fP = d55.p(context, Integer.valueOf(getCustomStyleData().J()));
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            wrapperCustom.setSliderThicknessPx(fP);
            h0(wrapperCustom);
        }
    }

    public final void j0() {
        tm3 tm3Var;
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int iOrdinal = customStyleData.j1(context).ordinal();
        if (iOrdinal == 0) {
            i0();
            tm3Var = tm3.b;
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                ki4.a();
                return;
            }
            tm3Var = tm3.a;
        }
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            wrapperCustom.g();
            wrapperCustom.getSlider().setThicknessType(tm3Var);
            wrapperCustom.r();
        }
        Context context2 = getContext();
        context2.getClass();
        setCornerRadiusPx(d55.p(context2, Integer.valueOf(getCustomStyleData().i())));
        Y();
    }

    public final void k0() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            wrapperCustom.getSliderThumb().f(getCustomStyleData().T());
            wrapperCustom.getSliderThumb().d(getCustomStyleData().R());
            wrapperCustom.getSliderThumb().e(getCustomStyleData().S());
            vz3 sliderThumb = wrapperCustom.getSliderThumb();
            sliderThumb.f.setColor(getCustomStyleData().Q());
            sliderThumb.b().invalidate();
            wrapperCustom.getThumbModifierScale().a = getCustomStyleData().P();
        }
    }

    public final void l0() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            int i = wrapperCustom.getCachedState().c;
            o44 type = wrapperCustom.getType();
            type.getClass();
            O(wrapperCustom, i, type);
        }
    }

    public final void m0() {
        for (mi1 mi1Var : getWrappers()) {
            if (i()) {
                mi1Var.setWrapperWidth(get_wrapperThickness());
                mi1Var.setSliderHeight(getSliderLengthScaled());
            } else {
                mi1Var.setWrapperWidth(-1);
                mi1Var.setSliderHeight(get_wrapperThickness());
            }
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        super.n(i, i2, o44Var);
        Iterator<mi1> it = getWrappers().iterator();
        it.getClass();
        while (it.hasNext()) {
            mi1 next = it.next();
            next.getClass();
            mi1 mi1Var = next;
            if (mi1Var.getType() == o44Var) {
                WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
                bh4 bh4Var = wrapperCustom.J;
                bh4Var.a = i;
                bh4Var.b = i2;
                ah0 ah0Var = wrapperCustom.r;
                if (ah0Var != null) {
                    ah0.g(ah0Var, String.valueOf(i), String.valueOf(wrapperCustom.J.b), 4);
                    return;
                }
                return;
            }
        }
    }

    public final void n0() {
        Context context = getContext();
        context.getClass();
        int iP = (int) (d55.p(context, Integer.valueOf(getCustomStyleData().b0())) / 2.0f);
        for (mi1 mi1Var : getWrappers()) {
            ViewGroup.LayoutParams layoutParams = mi1Var.getView().getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ji0 customStyleData = getCustomStyleData();
            Context context2 = getContext();
            context2.getClass();
            int i = (customStyleData.k1(context2) == ii0.b || getPanelPosition() == sn2.c || getPanelPosition() == sn2.d) ? iP : 0;
            marginLayoutParams.leftMargin = iP;
            marginLayoutParams.rightMargin = iP;
            marginLayoutParams.topMargin = i;
            marginLayoutParams.bottomMargin = i;
            mi1Var.getView().requestLayout();
        }
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.panel_card);
        viewFindViewById.getClass();
        setPanelCard((MyCardView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.expand_btn_card);
        viewFindViewById2.getClass();
        this.d0 = (CardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.expand_btn);
        viewFindViewById3.getClass();
        this.e0 = (ArrowAnim) viewFindViewById3;
        CardView cardView = this.d0;
        if (cardView == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        cardView.setOnClickListener(new om2(this, 0));
        LayoutTransition layoutTransition = getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.enableTransitionType(4);
        }
        LayoutTransition layoutTransition2 = getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
        LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        int i = 0;
        int i2 = 0;
        for (Object obj : getWrappers()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            if (i2 != 0) {
                mi1Var.h(z);
            }
            i2 = i3;
        }
        if (getPanelPosition() == sn2.c) {
            vn vnVar = new vn();
            vnVar.K(new um2(z, this, i));
            g24.a(getSliderArea(), vnVar);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        this.b0 = v50Var;
        b0();
    }

    public final void setAnimatorsEnabledCallback(rm2 rm2Var) {
        this.j0 = rm2Var;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        CardView cardView = this.d0;
        if (cardView == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        cardView.setRadius(f);
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int iOrdinal = customStyleData.k1(context).ordinal();
        if (iOrdinal == 0) {
            getPanelCard().setRadius(0.0f);
        } else {
            if (iOrdinal != 1) {
                ki4.a();
                return;
            }
            getPanelCard().setRadius(f);
        }
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).b(f);
        }
    }

    public final void setCustomStyleData(ji0 ji0Var) {
        ji0Var.getClass();
        this.V = ji0Var;
    }

    public final void setIsSettingUpForPreview(boolean z) {
        this.i0 = z;
        if (z) {
            setExpanded(true);
        }
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        int i2 = this.g0;
        int i3 = i < i2 ? i2 : i;
        if (sm2.a[getPanelPosition().ordinal()] == 1) {
            ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i3;
            ViewGroup.LayoutParams layoutParams2 = getPanelShortcuts().getLayoutParams();
            layoutParams2.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        } else {
            ViewGroup.LayoutParams layoutParams3 = getPanelShortcuts().getLayoutParams();
            layoutParams3.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
            ViewGroup.LayoutParams layoutParams4 = getPanelShortcuts().getLayoutParams();
            layoutParams4.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = i3;
        }
        getPanelShortcuts().requestLayout();
        int i4 = i * 2;
        if (i4 >= i2) {
            i2 = i4;
        }
        int iOrdinal = getPanelPosition().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            CardView cardView = this.d0;
            if (cardView == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams5 = cardView.getLayoutParams();
            layoutParams5.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = i2;
            CardView cardView2 = this.d0;
            if (cardView2 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams6 = cardView2.getLayoutParams();
            layoutParams6.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 0;
        } else if (iOrdinal == 3) {
            CardView cardView3 = this.d0;
            if (cardView3 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams7 = cardView3.getLayoutParams();
            layoutParams7.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin = 0;
            CardView cardView4 = this.d0;
            if (cardView4 == null) {
                um1.w("expandBtnCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams8 = cardView4.getLayoutParams();
            layoutParams8.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin = i2;
        }
        CardView cardView5 = this.d0;
        if (cardView5 == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams9 = cardView5.getLayoutParams();
        layoutParams9.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = i;
        CardView cardView6 = this.d0;
        if (cardView6 == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams10 = cardView6.getLayoutParams();
        layoutParams10.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams10).rightMargin = i;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        this.c0 = i;
        CardView cardView = this.d0;
        if (cardView == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        t83.D(cardView, i, getPanelElevation());
        getPanelShortcuts().setItemBackgroundColor(i);
        d0();
        b0();
    }

    public final void setPanelCard(MyCardView myCardView) {
        myCardView.getClass();
        this.U = myCardView;
    }

    public final void setPanelOutlineAnimDuration(int i) {
        long j = i;
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).setDuration(j);
        }
    }

    public final void setPanelOutlineThicknessDp(int i) {
        Context context = getContext();
        context.getClass();
        float fP = d55.p(context, Integer.valueOf(i));
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).d(fP);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        int i;
        int i2;
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        M();
        boolean zI = i();
        getPanelShortcuts().setFixedHeight(zI);
        getPanelShortcuts().setAutoFit(!zI);
        int i3 = 0;
        if (!zI) {
            getPanelShortcuts().w0(false);
        }
        int iOrdinal = sn2Var.ordinal();
        int i4 = 3;
        if (iOrdinal != 0) {
            i = 5;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    X(getPanelShortcuts(), false, false);
                    i2 = 48;
                } else if (iOrdinal != 3) {
                    RuntimeException runtimeException = new RuntimeException("Unexpected panel position");
                    Log.e("VolumeStyles", "", runtimeException);
                    FirebaseCrashlytics.getInstance().recordException(runtimeException);
                    X(getPanelShortcuts(), true, false);
                } else {
                    X(getPanelShortcuts(), true, false);
                    i2 = 80;
                }
                i = i2;
                i4 = 1;
            } else {
                X(getPanelShortcuts(), true, false);
            }
            i4 = 5;
        } else {
            X(getPanelShortcuts(), true, false);
            i = 3;
        }
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i4;
        int i5 = i() ? -2 : -1;
        setGravity(i);
        ViewGroup.LayoutParams layoutParams2 = getPanelCard().getLayoutParams();
        layoutParams2.getClass();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
        layoutParams3.width = i5;
        layoutParams3.gravity = i;
        ViewGroup.LayoutParams layoutParams4 = getSliderArea().getLayoutParams();
        layoutParams4.getClass();
        ((FrameLayout.LayoutParams) layoutParams4).width = i5;
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperCustom wrapperCustom = (WrapperCustom) mi1Var;
            int i6 = WrapperCustom.M;
            sn2 sn2Var2 = wrapperCustom.C;
            if (sn2Var2 == null || sn2Var2 != sn2Var) {
                wrapperCustom.C = sn2Var;
                wrapperCustom.m();
            }
            wrapperCustom.post(new qm2(wrapperCustom, i3));
            wrapperCustom.setTranslationX(0.0f);
            wrapperCustom.setTranslationY(0.0f);
        }
        m0();
        Context context = getContext();
        context.getClass();
        setSpacingPx(d55.o(context, Integer.valueOf(getCustomStyleData().b0())));
        f0(true);
    }

    public final void setSliderCornerRadiusDp(int i) {
        Context context = getContext();
        context.getClass();
        float fP = d55.p(context, Integer.valueOf(i));
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperCustom) mi1Var).getSlider().setCornerRadius(fP);
        }
    }

    public final void setSliderDirection(pm3 pm3Var) {
        pm3Var.getClass();
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperCustom) mi1Var).setSliderDirection(pm3Var);
        }
    }

    @Override // defpackage.vo2
    public void setSliderLengthDp(int i) {
        if (i()) {
            super.setSliderLengthDp(i);
        } else {
            super.setSliderLengthDp(0);
        }
        m0();
    }

    @Override // defpackage.dp2
    public void setWrapperSpacing(int i) {
        n0();
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        m0();
        CardView cardView = this.d0;
        if (cardView == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        cardView.getLayoutParams().width = get_wrapperThickness();
        CardView cardView2 = this.d0;
        if (cardView2 == null) {
            um1.w("expandBtnCard");
            throw null;
        }
        cardView2.getLayoutParams().height = get_wrapperThickness();
        CardView cardView3 = this.d0;
        if (cardView3 != null) {
            cardView3.requestLayout();
        } else {
            um1.w("expandBtnCard");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        a0(z);
    }

    @Override // defpackage.vo2
    public final void x() {
        getLayoutTransition().disableTransitionType(4);
    }

    @Override // defpackage.vo2
    public final void y() {
        getLayoutTransition().enableTransitionType(4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelCustom(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelCustom(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelCustom(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
