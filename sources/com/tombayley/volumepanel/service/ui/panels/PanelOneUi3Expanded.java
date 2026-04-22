package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ScreenshotService;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import defpackage.as4;
import defpackage.bi1;
import defpackage.d55;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.el3;
import defpackage.eo2;
import defpackage.f62;
import defpackage.gj2;
import defpackage.hh;
import defpackage.hn3;
import defpackage.io2;
import defpackage.jo2;
import defpackage.lv2;
import defpackage.mi1;
import defpackage.mm0;
import defpackage.ni;
import defpackage.nm4;
import defpackage.o44;
import defpackage.on2;
import defpackage.pl0;
import defpackage.r33;
import defpackage.s33;
import defpackage.s42;
import defpackage.s82;
import defpackage.sn2;
import defpackage.so2;
import defpackage.t83;
import defpackage.tn2;
import defpackage.u11;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.x60;
import defpackage.z51;
import defpackage.zo2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelOneUi3Expanded extends dp2 {
    public static final /* synthetic */ int o0 = 0;
    public final ut3 T;
    public final int U;
    public MyCardView V;
    public AppCompatImageView W;
    public ConstraintLayout a0;
    public AppCompatTextView b0;
    public CustomShortcutView c0;
    public CustomShortcutView d0;
    public final int e0;
    public final int f0;
    public boolean g0;
    public int h0;
    public final jo2 i0;
    public int j0;
    public final LinkedList k0;
    public v50 l0;
    public final io2 m0;
    public final s42 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelOneUi3Expanded(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.E;
        this.U = d55.o(context, 10);
        this.e0 = d55.o(context, 24);
        this.f0 = d55.o(context, 4);
        this.g0 = nm4.o(context, R.bool.default_one_ui_3_blur_panel, s82.m(context, 0), context.getString(R.string.key_one_ui_3_blur_panel));
        this.h0 = s82.m(context, 0).getInt(context.getString(R.string.key_one_ui_3_blur_amount), context.getResources().getInteger(R.integer.default_one_ui_3_blur_amount));
        this.i0 = new jo2(context);
        this.k0 = new LinkedList();
        this.m0 = new io2(0, this);
        this.n0 = new s42(7, this);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (o44 o44Var : getTypes()) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_one_ui_3, (ViewGroup) null);
            viewInflate.getClass();
            WrapperOneUi3 wrapperOneUi3 = (WrapperOneUi3) viewInflate;
            wrapperOneUi3.getExpandBtn().setVisibility(8);
            wrapperOneUi3.setType(o44Var);
            wrapperOneUi3.setPanelActions(getPanelActions());
            getWrappers().add(wrapperOneUi3);
            wrapperOneUi3.setExternalSliderListener(new jo2(this, o44Var, wrapperOneUi3, 0));
            getSliderArea().addView(wrapperOneUi3);
        }
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView == null) {
            um1.w("leftShortcut");
            throw null;
        }
        customShortcutView.setShortcutClickListener(getCustomShortcutClickListener());
        CustomShortcutView customShortcutView2 = this.d0;
        if (customShortcutView2 == null) {
            um1.w("rightShortcut");
            throw null;
        }
        customShortcutView2.setShortcutClickListener(getCustomShortcutClickListener());
        Q();
        k();
        super.C();
        post(new f62(12, this));
    }

    @Override // defpackage.vo2
    public final void D() {
        MyCardView myCardView = this.V;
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
        Q();
    }

    @Override // defpackage.dp2
    public final void J(boolean z, boolean z2) {
    }

    public final void P() {
        AppCompatTextView appCompatTextView = this.b0;
        if (appCompatTextView == null) {
            um1.w("volumeTitle");
            throw null;
        }
        appCompatTextView.setAlpha(0.0f);
        AppCompatTextView appCompatTextView2 = this.b0;
        if (appCompatTextView2 == null) {
            um1.w("volumeTitle");
            throw null;
        }
        Context context = getContext();
        context.getClass();
        appCompatTextView2.setTranslationY(d55.p(context, 10));
        AppCompatTextView appCompatTextView3 = this.b0;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(getContext().getString(R.string.volume));
        } else {
            um1.w("volumeTitle");
            throw null;
        }
    }

    public final void Q() {
        int i = 0;
        for (Object obj : getWrappers()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
            i = i2;
        }
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        jo2 jo2Var = this.i0;
        jo2Var.getClass();
        try {
            ((Context) jo2Var.c).unregisterReceiver((ni) jo2Var.d);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void f(FrameLayout frameLayout, tn2 tn2Var, on2 on2Var) {
        ValueAnimator positionAnimator = getPositionAnimator();
        if (positionAnimator != null) {
            positionAnimator.removeAllUpdateListeners();
        }
        ValueAnimator positionAnimator2 = getPositionAnimator();
        if (positionAnimator2 != null) {
            positionAnimator2.removeAllListeners();
        }
        ValueAnimator positionAnimator3 = getPositionAnimator();
        if (positionAnimator3 != null) {
            positionAnimator3.cancel();
        }
        setPositionAnimator(null);
        s33 s33Var = new s33();
        s33Var.a = 1.0f;
        r33 r33Var = new r33();
        int iOrdinal = tn2Var.ordinal();
        if (iOrdinal == 0) {
            setAlpha(1.0f);
            s33Var.a = 0.0f;
            r33Var.a = true;
        } else if (iOrdinal == 1) {
            setAlpha(0.0f);
            setScaleX(1.0f);
            setScaleY(1.0f);
            s33Var.a = 1.0f;
        }
        frameLayout.post(new mm0(this, s33Var, on2Var, r33Var, 5));
    }

    @Override // defpackage.vo2
    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView == null) {
            um1.w("leftShortcut");
            throw null;
        }
        CustomShortcutView customShortcutView2 = this.d0;
        if (customShortcutView2 != null) {
            return ei4.e(customShortcutView, customShortcutView2);
        }
        um1.w("rightShortcut");
        throw null;
    }

    public final int getBlurAmount() {
        return this.h0;
    }

    public final boolean getBlurEnabled() {
        return this.g0;
    }

    @Override // defpackage.vo2
    public so2 getItemTouchListener() {
        return new z51(13);
    }

    @Override // defpackage.vo2
    public float getPanelShortcutElevation() {
        return 0.0f;
    }

    @Override // defpackage.vo2
    public el3 getShortcutCreatedListener() {
        return this.n0;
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

    @Override // defpackage.vo2
    public final void l(tn2 tn2Var) {
        int iOrdinal = tn2Var.ordinal();
        if (iOrdinal == 0) {
            P();
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        P();
        AppCompatTextView appCompatTextView = this.b0;
        if (appCompatTextView != null) {
            appCompatTextView.animate().alpha(1.0f).translationY(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator(2.0f)).start();
        } else {
            um1.w("volumeTitle");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void m(boolean z) {
        super.m(z);
        if (z) {
            if (this.g0) {
                gj2 gj2Var = new gj2((Object) this);
                jo2 jo2Var = this.i0;
                jo2Var.getClass();
                jo2Var.b = gj2Var;
                ScreenshotService screenshotService = ScreenshotService.b;
                Context context = (Context) jo2Var.c;
                Intent intent = new Intent(context, (Class<?>) ScreenshotService.class);
                if (Build.VERSION.SDK_INT >= 26) {
                    hh.t(context, intent);
                    return;
                } else {
                    context.startService(intent);
                    return;
                }
            }
            return;
        }
        AppCompatImageView appCompatImageView = this.W;
        if (appCompatImageView == null) {
            um1.w("cardBackgroundImage");
            throw null;
        }
        appCompatImageView.setAlpha(0.0f);
        AppCompatImageView appCompatImageView2 = this.W;
        if (appCompatImageView2 == null) {
            um1.w("cardBackgroundImage");
            throw null;
        }
        appCompatImageView2.getLayoutParams().width = 0;
        AppCompatImageView appCompatImageView3 = this.W;
        if (appCompatImageView3 == null) {
            um1.w("cardBackgroundImage");
            throw null;
        }
        appCompatImageView3.getLayoutParams().height = 0;
        AppCompatImageView appCompatImageView4 = this.W;
        if (appCompatImageView4 == null) {
            um1.w("cardBackgroundImage");
            throw null;
        }
        appCompatImageView4.requestLayout();
        MyCardView myCardView = this.V;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        myCardView.getLayoutParams().width = -2;
        MyCardView myCardView2 = this.V;
        if (myCardView2 == null) {
            um1.w("panelCard");
            throw null;
        }
        myCardView2.getLayoutParams().height = -2;
        MyCardView myCardView3 = this.V;
        if (myCardView3 == null) {
            um1.w("panelCard");
            throw null;
        }
        myCardView3.requestLayout();
        eo2 panelManager = getPanelManager();
        bi1 bi1VarG = panelManager != null ? panelManager.g() : null;
        if (bi1VarG instanceof zo2) {
            ((zo2) bi1VarG).o(false);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        super.n(i, i2, o44Var);
        AppCompatTextView appCompatTextView = this.b0;
        if (appCompatTextView == null) {
            um1.w("volumeTitle");
            throw null;
        }
        Context context = getContext();
        context.getClass();
        appCompatTextView.setText(as4.x(o44Var, context));
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        getPanelShortcuts().setNumShortcutsListener(this.m0);
        View viewFindViewById = findViewById(R.id.panel_card);
        viewFindViewById.getClass();
        this.V = (MyCardView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.background_image);
        viewFindViewById2.getClass();
        this.W = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.card_constraint);
        viewFindViewById3.getClass();
        this.a0 = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.volume_text);
        viewFindViewById4.getClass();
        this.b0 = (AppCompatTextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.left_button);
        viewFindViewById5.getClass();
        this.c0 = (CustomShortcutView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.right_button);
        viewFindViewById6.getClass();
        this.d0 = (CustomShortcutView) viewFindViewById6;
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setCustomShortcutLeft(sharedPreferences.getInt(context.getString(R.string.key_one_ui_3_panel_shortcut_left), context.getResources().getInteger(R.integer.default_one_ui_3_panel_shortcut_left)));
        Context context2 = getContext();
        context2.getClass();
        setCustomShortcutRight(s82.m(context2, 0).getInt(context2.getString(R.string.key_one_ui_3_panel_shortcut_right), context2.getResources().getInteger(R.integer.default_one_ui_3_panel_shortcut_right)));
        P();
        int i = this.U;
        setPadding(i, i, i, i);
        LayoutTransition layoutTransition = getSliderArea().getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
    }

    @Override // defpackage.vo2
    public final void q(boolean z) {
        if (this.n) {
            getPanelShortcuts().w0(false);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        boolean z3 = this.e != z;
        t(z, z2);
        if (z3 && this.u) {
            eo2 panelManager = getPanelManager();
            zo2 zo2Var = (zo2) (panelManager != null ? panelManager.g() : null);
            if (zo2Var == null) {
                return;
            }
            zo2Var.o(true);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.l0 = v50Var;
        super.setAccentColorData(v50Var);
        getPanelShortcuts().setItemIconColor(u11.p(v50Var.b));
        getPanelShortcuts().setItemBackgroundColor(v50Var.b);
        Iterator it = this.k0.iterator();
        while (it.hasNext()) {
            ((hn3) it.next()).b(v50Var);
        }
    }

    public final void setBlurAmount(int i) {
        this.h0 = i;
    }

    public final void setBlurEnabled(boolean z) {
        this.g0 = z;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        MyCardView myCardView = this.V;
        if (myCardView != null) {
            myCardView.setRadius(f * 1.5f);
        } else {
            um1.w("panelCard");
            throw null;
        }
    }

    public final void setCustomShortcutLeft(int i) {
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView == null) {
            um1.w("leftShortcut");
            throw null;
        }
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_one_ui_3_panel_shortcut_left);
        string.getClass();
        customShortcutView.a(i, style, string);
    }

    public final void setCustomShortcutRight(int i) {
        CustomShortcutView customShortcutView = this.d0;
        if (customShortcutView == null) {
            um1.w("rightShortcut");
            throw null;
        }
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_one_ui_3_panel_shortcut_right);
        string.getClass();
        customShortcutView.a(i, style, string);
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        super.setOtherPanelsSpacing(i);
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        this.j0 = i;
        MyCardView myCardView = this.V;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        myCardView.setCardBackgroundColor(i);
        int iB = x60.c(i) > 0.2d ? x60.b(i, 0.85f, -16777216) : x60.b(i, 0.85f, -1);
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB) / 255.0f, Color.green(iB) / 255.0f, Color.blue(iB) / 255.0f) : Color.argb(255, Color.red(iB), Color.green(iB), Color.blue(iB));
        AppCompatTextView appCompatTextView = this.b0;
        if (appCompatTextView == null) {
            um1.w("volumeTitle");
            throw null;
        }
        appCompatTextView.setTextColor(iArgb);
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView == null) {
            um1.w("leftShortcut");
            throw null;
        }
        customShortcutView.setImageTintList(ColorStateList.valueOf(iArgb));
        CustomShortcutView customShortcutView2 = this.d0;
        if (customShortcutView2 != null) {
            customShortcutView2.setImageTintList(ColorStateList.valueOf(iArgb));
        } else {
            um1.w("rightShortcut");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        Q();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        Iterator it = this.k0.iterator();
        while (it.hasNext()) {
            ((hn3) it.next()).d(z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOneUi3Expanded(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOneUi3Expanded(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelOneUi3Expanded(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
