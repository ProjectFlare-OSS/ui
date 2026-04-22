package com.tombayley.volumepanel.service.ui.panels;

import android.animation.ArgbEvaluator;
import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperColorOs6;
import defpackage.bk1;
import defpackage.d55;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.eo2;
import defpackage.f62;
import defpackage.g24;
import defpackage.jg0;
import defpackage.k24;
import defpackage.ki4;
import defpackage.l92;
import defpackage.la;
import defpackage.lm2;
import defpackage.lv2;
import defpackage.mi1;
import defpackage.mm2;
import defpackage.nm2;
import defpackage.o44;
import defpackage.pl0;
import defpackage.sn2;
import defpackage.t83;
import defpackage.tn2;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vk5;
import defpackage.vn;
import defpackage.vv;
import defpackage.x60;
import defpackage.xp;
import defpackage.xt;
import defpackage.xt3;
import defpackage.zp;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelColorOs6 extends dp2 {
    public static final /* synthetic */ int o0 = 0;
    public final ut3 T;
    public MyCardView U;
    public LinearLayout V;
    public CardView W;
    public k24 a0;
    public int b0;
    public v50 c0;
    public final zp d0;
    public final int e0;
    public float f0;
    public int g0;
    public int h0;
    public final int i0;
    public xt j0;
    public boolean k0;
    public final nm2 l0;
    public final l92 m0;
    public AppCompatImageView n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelColorOs6(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.p;
        this.d0 = zp.i;
        this.e0 = context.getColor(R.color.color_os_6_background_dim_color);
        this.i0 = d55.o(context, 24);
        this.l0 = new nm2(0, this);
        this.m0 = l92.d;
    }

    private final int getCurrentSliderBackgroundColor() {
        if (getWrappers().size() == 0) {
            return this.b0;
        }
        mi1 mi1Var = getWrappers().get(0);
        mi1Var.getClass();
        return ((WrapperColorOs6) mi1Var).getProgressBackgroundColor();
    }

    private final float getMaxRadius() {
        return get_wrapperThickness() * 0.5f;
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_color_os_6, (ViewGroup) null);
            viewInflate.getClass();
            WrapperColorOs6 wrapperColorOs6 = (WrapperColorOs6) viewInflate;
            if (!this.n && Build.VERSION.SDK_INT == 24) {
                setLayerType(1, null);
            }
            wrapperColorOs6.setType(o44Var);
            wrapperColorOs6.setPanelActions(getPanelActions());
            getWrappers().add(wrapperColorOs6);
            wrapperColorOs6.setExternalSliderListener(new bk1(this, o44Var, wrapperColorOs6, 16));
            getSliderArea().addView(wrapperColorOs6);
            I(i, wrapperColorOs6);
            i = i2;
        }
        k24 k24Var = this.a0;
        if (k24Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        ((CustomShortcutView) k24Var.e).setShortcutClickListener(getCustomShortcutClickListener());
        V();
        k();
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        myCardView.setVisibility((getShowTools() && getShowExpandBtn()) ? 0 : 8);
        super.C();
        S();
        post(new f62(5, this));
    }

    @Override // defpackage.vo2
    public final void D() {
        getSliderArea().setTouchListener(getInterceptTouchListener());
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            if (myCardView != null) {
                myCardView.setTouchListener(getInterceptTouchListener());
            } else {
                um1.w("toolsAreaCard");
                throw null;
            }
        }
    }

    @Override // defpackage.vo2
    public final void F() {
        super.F();
        N();
        V();
    }

    @Override // defpackage.dp2
    public final void K() {
    }

    public final void P() {
        int iB;
        v50 v50Var = this.c0;
        int i = 0;
        int i2 = v50Var != null ? v50Var.b : 0;
        S();
        int currentSliderBackgroundColor = getCurrentSliderBackgroundColor();
        if (this.e) {
            int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.05f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb(12, Color.red(i2), Color.green(i2), Color.blue(i2));
            iB = x60.c(iArgb) > 0.2d ? x60.b(iArgb, 0.4f, -16777216) : x60.b(iArgb, 0.4f, -1);
        } else {
            iB = 0;
        }
        if (currentSliderBackgroundColor != iB) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(currentSliderBackgroundColor), Integer.valueOf(iB));
            valueAnimatorOfObject.setDuration(300L);
            valueAnimatorOfObject.addUpdateListener(new lm2(this, i));
            valueAnimatorOfObject.start();
        }
    }

    public final void Q(float f) {
        if (this.f0 > f) {
            this.f0 = f;
        }
        CardView cardView = this.W;
        if (cardView == null) {
            um1.w("sliderAreaCard");
            throw null;
        }
        cardView.setRadius(this.f0);
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            myCardView.setRadius(this.f0);
        } else {
            um1.w("toolsAreaCard");
            throw null;
        }
    }

    public final void R() {
        if (this.e) {
            ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
            layoutParams.getClass();
            ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
            LinearLayout linearLayout = this.V;
            if (linearLayout == null) {
                um1.w("panelAreaHolder");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            layoutParams2.getClass();
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 1;
            MyCardView myCardView = this.U;
            if (myCardView == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = myCardView.getLayoutParams();
            layoutParams3.getClass();
            ((LinearLayout.LayoutParams) layoutParams3).gravity = 1;
            CardView cardView = this.W;
            if (cardView == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            int i = this.i0;
            cardView.c(i, i, i, i);
        } else {
            CardView cardView2 = this.W;
            if (cardView2 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            cardView2.c(0, 0, 0, 0);
            int i2 = getPanelPosition() == sn2.a ? 3 : 5;
            ViewGroup.LayoutParams layoutParams4 = getPanelShortcuts().getLayoutParams();
            layoutParams4.getClass();
            ((LinearLayout.LayoutParams) layoutParams4).gravity = i2;
            LinearLayout linearLayout2 = this.V;
            if (linearLayout2 == null) {
                um1.w("panelAreaHolder");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
            layoutParams5.getClass();
            ((LinearLayout.LayoutParams) layoutParams5).gravity = i2;
            MyCardView myCardView2 = this.U;
            if (myCardView2 == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams6 = myCardView2.getLayoutParams();
            layoutParams6.getClass();
            ((LinearLayout.LayoutParams) layoutParams6).gravity = i2;
        }
        U((int) (getItemSpacing() / 2.0f));
    }

    public final void S() {
        int iB;
        v50 v50Var = this.c0;
        int i = v50Var != null ? v50Var.b : 0;
        CardView cardView = this.W;
        if (cardView == null) {
            um1.w("sliderAreaCard");
            throw null;
        }
        int defaultColor = cardView.getCardBackgroundColor().getDefaultColor();
        if (this.e) {
            int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.91f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb(232, Color.red(i), Color.green(i), Color.blue(i));
            iB = x60.c(iArgb) > 0.2d ? x60.b(iArgb, 0.06f, -16777216) : x60.b(iArgb, 0.06f, -1);
        } else {
            iB = this.b0;
        }
        if (defaultColor != iB) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(defaultColor), Integer.valueOf(iB));
            valueAnimatorOfObject.setDuration(300L);
            valueAnimatorOfObject.addUpdateListener(new lm2(this, 1));
            valueAnimatorOfObject.start();
        }
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            WrapperColorOs6 wrapperColorOs6 = (WrapperColorOs6) mi1Var;
            wrapperColorOs6.h0 = iB;
            wrapperColorOs6.m();
        }
    }

    public final void T() {
        v50 v50Var = this.c0;
        int i = v50Var != null ? v50Var.b : 0;
        k24 k24Var = this.a0;
        if (k24Var != null) {
            ((CustomShortcutView) k24Var.e).setImageTintList(ColorStateList.valueOf(x60.c(i) > 0.4d ? -16777216 : -1));
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    public final void U(int i) {
        if (!this.e) {
            i = 0;
        }
        int size = getWrappers().size();
        boolean z = getPanelPosition() == sn2.a;
        int i2 = 0;
        for (Object obj : getWrappers()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ei4.A();
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = ((mi1) obj).getView().getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            if (z) {
                if (i2 != 0) {
                    marginLayoutParams.leftMargin = i;
                }
                if (i2 != size - 1) {
                    marginLayoutParams.rightMargin = i;
                }
            } else {
                if (i2 != 0) {
                    marginLayoutParams.rightMargin = i;
                }
                if (i2 != size - 1) {
                    marginLayoutParams.leftMargin = i;
                }
            }
            i2 = i3;
        }
    }

    public final void V() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
    }

    @Override // defpackage.vo2
    public final void c() {
        if (this.k0) {
            xt xtVar = this.j0;
            xtVar.getClass();
            xtVar.a(1);
        }
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        l92 l92Var = this.m0;
        if (l92Var != null) {
            nm2 nm2Var = this.l0;
            nm2Var.getClass();
            ((CopyOnWriteArrayList) l92Var.b).remove(nm2Var);
        }
        xt xtVar = this.j0;
        if (xtVar != null) {
            xtVar.b = false;
            vk5.A((View) xtVar.d, (WindowManager) xtVar.c);
        }
    }

    @Override // defpackage.vo2
    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        k24 k24Var = this.a0;
        if (k24Var != null) {
            return ei4.e((CustomShortcutView) k24Var.e);
        }
        um1.w("toolsBinding");
        throw null;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    public final boolean getTapOutsideToCollapse() {
        return this.k0;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return getSliderArea().getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return get_wrapperThickness();
    }

    @Override // defpackage.vo2
    public final void l(tn2 tn2Var) {
        if (tn2Var == tn2.a || tn2Var == tn2.d) {
            R();
        }
    }

    @Override // defpackage.vo2
    public final void o() {
        boolean z = this.e;
        if (z && !this.k0) {
            eo2 panelManager = getPanelManager();
            if (panelManager != null) {
                panelManager.e(null);
                return;
            }
            return;
        }
        if (z) {
            s(false, true);
            return;
        }
        eo2 panelManager2 = getPanelManager();
        if (panelManager2 != null) {
            panelManager2.e(null);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.volume_panel_color_os_tools, (ViewGroup) null, false);
        int i = R.id.expand_btn;
        AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate, R.id.expand_btn);
        if (appCompatImageView != null) {
            i = R.id.expand_btn_container;
            FrameLayout frameLayout = (FrameLayout) jg0.l(viewInflate, R.id.expand_btn_container);
            if (frameLayout != null) {
                i = R.id.tool_custom_shortcut;
                CustomShortcutView customShortcutView = (CustomShortcutView) jg0.l(viewInflate, R.id.tool_custom_shortcut);
                if (customShortcutView != null) {
                    this.a0 = new k24((LinearLayout) viewInflate, appCompatImageView, frameLayout, customShortcutView, 3);
                    View viewFindViewById = findViewById(R.id.panel_area_holder);
                    viewFindViewById.getClass();
                    this.V = (LinearLayout) viewFindViewById;
                    View viewFindViewById2 = findViewById(R.id.slider_area_card);
                    viewFindViewById2.getClass();
                    this.W = (CardView) viewFindViewById2;
                    View viewFindViewById3 = findViewById(R.id.tools_area_card);
                    viewFindViewById3.getClass();
                    this.U = (MyCardView) viewFindViewById3;
                    k24 k24Var = this.a0;
                    if (k24Var == null) {
                        um1.w("toolsBinding");
                        throw null;
                    }
                    this.n0 = (AppCompatImageView) k24Var.c;
                    ((FrameLayout) k24Var.d).setOnClickListener(new vv(10, this));
                    MyCardView myCardView = this.U;
                    if (myCardView == null) {
                        um1.w("toolsAreaCard");
                        throw null;
                    }
                    k24 k24Var2 = this.a0;
                    if (k24Var2 == null) {
                        um1.w("toolsBinding");
                        throw null;
                    }
                    myCardView.addView((LinearLayout) k24Var2.b);
                    l92 l92Var = this.m0;
                    if (l92Var != null) {
                        l92Var.h(this.l0, true);
                    }
                    Context context = getContext();
                    context.getClass();
                    SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
                    sharedPreferences.getClass();
                    setCustomShortcut(sharedPreferences.getInt(context.getString(R.string.key_color_os_6_panel_shortcut), context.getResources().getInteger(R.integer.default_color_os_6_panel_shortcut)));
                    getPanelShortcuts().setAnimationDuration(100L);
                    getLayoutTransition().enableTransitionType(4);
                    getSliderArea().getLayoutTransition().enableTransitionType(4);
                    k24 k24Var3 = this.a0;
                    if (k24Var3 == null) {
                        um1.w("toolsBinding");
                        throw null;
                    }
                    ((FrameLayout) k24Var3.d).getLayoutTransition().enableTransitionType(4);
                    k24 k24Var4 = this.a0;
                    if (k24Var4 == null) {
                        um1.w("toolsBinding");
                        throw null;
                    }
                    LayoutTransition layoutTransition = ((LinearLayout) k24Var4.b).getLayoutTransition();
                    layoutTransition.enableTransitionType(4);
                    layoutTransition.enableTransitionType(0);
                    layoutTransition.enableTransitionType(1);
                    LayoutTransition layoutTransition2 = getLayoutTransition();
                    layoutTransition2.getClass();
                    t83.C(layoutTransition2);
                    LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
                    layoutTransition3.getClass();
                    t83.C(layoutTransition3);
                    k24 k24Var5 = this.a0;
                    if (k24Var5 == null) {
                        um1.w("toolsBinding");
                        throw null;
                    }
                    LayoutTransition layoutTransition4 = ((FrameLayout) k24Var5.d).getLayoutTransition();
                    layoutTransition4.getClass();
                    t83.C(layoutTransition4);
                    k24 k24Var6 = this.a0;
                    if (k24Var6 == null) {
                        um1.w("toolsBinding");
                        throw null;
                    }
                    LayoutTransition layoutTransition5 = ((LinearLayout) k24Var6.b).getLayoutTransition();
                    layoutTransition5.getClass();
                    t83.C(layoutTransition5);
                    return;
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.vo2
    public final void r() {
        this.n = true;
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setTapOutsideToCollapse(sharedPreferences.getBoolean(context.getString(R.string.key_coloros6_tap_outside_to_collapse), context.getResources().getBoolean(R.bool.default_coloros6_tap_outside_to_collapse)));
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        eo2 panelManager = getPanelManager();
        int i = 0;
        boolean z3 = panelManager != null && panelManager.g().b();
        sn2 panelPosition = getPanelPosition();
        sn2 sn2Var = sn2.a;
        if (panelPosition == sn2Var) {
            if (this.e) {
                eo2 panelManager2 = getPanelManager();
                if (panelManager2 != null) {
                    panelManager2.l(-1);
                }
            } else {
                eo2 panelManager3 = getPanelManager();
                if (panelManager3 != null) {
                    panelManager3.l(getMeasuredWidth());
                }
            }
        }
        k24 k24Var = this.a0;
        zp zpVar = this.d0;
        if (z) {
            if (k24Var == null) {
                um1.w("toolsBinding");
                throw null;
            }
            ((CustomShortcutView) k24Var.e).setVisibility(8);
            if (z3 && zpVar != null) {
                zpVar.d.post(new la(zpVar, this.e0, 1, null));
            }
        } else {
            if (k24Var == null) {
                um1.w("toolsBinding");
                throw null;
            }
            ((CustomShortcutView) k24Var.e).setVisibility(0);
            if (zpVar != null) {
                zpVar.d.post(new xp(zpVar, 1));
            }
        }
        P();
        S();
        R();
        Q(get_wrapperThickness() * 0.5f);
        setSpacingPx(getItemSpacing());
        if (getPanelPosition() == sn2Var) {
            vn vnVar = new vn();
            vnVar.K(new mm2(this, i));
            g24.a(getSliderArea(), vnVar);
        }
        boolean z4 = this.k0;
        if (z4 && this.n && z && z3) {
            xt xtVar = this.j0;
            xtVar.getClass();
            xtVar.a(-1);
        } else if (z4 && this.n) {
            xt xtVar2 = this.j0;
            xtVar2.getClass();
            xtVar2.a(1);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        this.c0 = v50Var;
        P();
        T();
        int i = x60.c(v50Var.b) > 0.4d ? -16777216 : -1;
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.7f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb(178, Color.red(i), Color.green(i), Color.blue(i));
        getPanelShortcuts().setItemBackgroundColor(v50Var.b);
        getPanelShortcuts().setItemIconColor(iArgb);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        t83.D(myCardView, v50Var.b, getPanelElevation());
        AppCompatImageView appCompatImageView = this.n0;
        appCompatImageView.getClass();
        appCompatImageView.setImageTintList(ColorStateList.valueOf(iArgb));
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        this.f0 = f;
        Q(getMaxRadius());
    }

    public final void setCustomShortcut(int i) {
        k24 k24Var = this.a0;
        if (k24Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        CustomShortcutView customShortcutView = (CustomShortcutView) k24Var.e;
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_color_os_6_panel_shortcut);
        string.getClass();
        customShortcutView.a(i, style, string);
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        super.setOtherPanelsSpacing(i);
        this.g0 = i;
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = myCardView.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.g0 + this.h0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        this.b0 = i;
        S();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int i = sn2Var == sn2.b ? 5 : 3;
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = myCardView.getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
        MyCardView myCardView2 = this.U;
        if (myCardView2 == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = myCardView2.getLayoutParams();
        layoutParams2.getClass();
        ((LinearLayout.LayoutParams) layoutParams2).gravity = i;
        R();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setSpacingPx(int i) {
        super.setSpacingPx(i);
        int i2 = (int) (i / 2.0f);
        LinearLayout linearLayout = this.V;
        if (linearLayout == null) {
            um1.w("panelAreaHolder");
            throw null;
        }
        linearLayout.setPadding(i2, 0, i2, 0);
        LinearLayout linearLayout2 = this.V;
        if (linearLayout2 == null) {
            um1.w("panelAreaHolder");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i2;
        U(i2);
    }

    public final void setTapOutsideToCollapse(boolean z) {
        this.k0 = z;
        if (!z || !this.n) {
            xt xtVar = this.j0;
            if (xtVar != null) {
                xtVar.b = false;
                vk5.A((View) xtVar.d, (WindowManager) xtVar.c);
                return;
            }
            return;
        }
        Context context = getContext();
        context.getClass();
        eo2 panelManager = getPanelManager();
        panelManager.getClass();
        xt xtVar2 = new xt(context, panelManager.c);
        xtVar2.a = new l92(10, this, xtVar2);
        this.j0 = xtVar2;
    }

    @Override // defpackage.dp2
    public void setWrapperSpacing(int i) {
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        V();
    }

    @Override // defpackage.vo2
    public final void v() {
        Q(get_wrapperThickness() * 0.5f);
        ut3 ut3Var = xt3.a;
        Context context = getContext();
        context.getClass();
        this.h0 = xt3.i(getStyle(), context);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = myCardView.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.g0 + this.h0;
    }

    @Override // defpackage.vo2
    public final void x() {
        getLayoutTransition().disableTransitionType(4);
        getSliderArea().getLayoutTransition().disableTransitionType(4);
    }

    @Override // defpackage.vo2
    public final void y() {
        getLayoutTransition().enableTransitionType(4);
        getSliderArea().getLayoutTransition().enableTransitionType(4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelColorOs6(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelColorOs6(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelColorOs6(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
