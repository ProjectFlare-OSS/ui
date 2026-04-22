package com.tombayley.volumepanel.service.ui.panels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.rd.PageIndicatorView2;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import com.tombayley.volumepanel.service.ui.views.IosOverlayContentView;
import com.tombayley.volumepanel.service.ui.views.IosOverlayProgressView;
import defpackage.as4;
import defpackage.d55;
import defpackage.db3;
import defpackage.eo2;
import defpackage.fn2;
import defpackage.gj2;
import defpackage.gn2;
import defpackage.hn2;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.lv2;
import defpackage.nm4;
import defpackage.o44;
import defpackage.on2;
import defpackage.p23;
import defpackage.pl0;
import defpackage.s82;
import defpackage.sn2;
import defpackage.t83;
import defpackage.t90;
import defpackage.tb;
import defpackage.tn2;
import defpackage.to2;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vk5;
import defpackage.vo2;
import defpackage.x24;
import defpackage.xt3;
import defpackage.ya0;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelIosOverlay extends vo2 {
    public static final /* synthetic */ int e0 = 0;
    public final ut3 P;
    public final MyAccessibilityService Q;
    public CardView R;
    public IosOverlayContentView S;
    public x24 T;
    public boolean U;
    public v50 V;
    public int W;
    public final HashMap a0;
    public final int b0;
    public final int c0;
    public final int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelIosOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.P = ut3.t;
        this.Q = MyAccessibilityService.z;
        this.U = nm4.o(context, R.bool.default_ios_overlay_allow_swiping_sliders, s82.m(context, 0), context.getString(R.string.key_ios_overlay_allow_swiping_sliders));
        this.a0 = new HashMap();
        this.b0 = d55.o(context, 48);
        this.c0 = d55.o(context, 12);
        this.d0 = d55.o(context, 12);
    }

    private final ViewGroup.LayoutParams getMatchParentParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    private final WindowManager.LayoutParams getPanelShortcutsParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, 328232, -3);
        layoutParams.x = 0;
        layoutParams.y = this.c0;
        layoutParams.gravity = 81;
        return layoutParams;
    }

    @Override // defpackage.vo2
    public final void C() {
        this.s.clear();
        if (!this.n && getPanelShortcuts().getParent() == null) {
            addView(getPanelShortcuts(), 1);
        }
        this.S = null;
        CardView cardView = this.R;
        if (cardView == null) {
            um1.w("panelCard");
            throw null;
        }
        cardView.removeAllViews();
        if (this.U) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.volume_panel_ios_overlay_pager, (ViewGroup) null, false);
            int i = R.id.page_indicator;
            PageIndicatorView2 pageIndicatorView2 = (PageIndicatorView2) jg0.l(viewInflate, R.id.page_indicator);
            if (pageIndicatorView2 != null) {
                i = R.id.viewPager2;
                ViewPager2 viewPager2 = (ViewPager2) jg0.l(viewInflate, R.id.viewPager2);
                if (viewPager2 != null) {
                    int i2 = 4;
                    this.T = new x24((ConstraintLayout) viewInflate, pageIndicatorView2, viewPager2, i2);
                    ((ArrayList) viewPager2.c.b).add(new t90(i2, this));
                    viewPager2.setAdapter(new fn2(this));
                    x24 x24Var = this.T;
                    x24Var.getClass();
                    PageIndicatorView2 pageIndicatorView22 = (PageIndicatorView2) x24Var.c;
                    pageIndicatorView22.setCount(getTypes().size());
                    pageIndicatorView22.setSelection(0);
                    pageIndicatorView22.setRtlMode(db3.c);
                    CardView cardView2 = this.R;
                    if (cardView2 == null) {
                        um1.w("panelCard");
                        throw null;
                    }
                    x24 x24Var2 = this.T;
                    x24Var2.getClass();
                    cardView2.addView((ConstraintLayout) x24Var2.b, getMatchParentParams());
                }
            }
            ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
            return;
        }
        this.T = null;
        o44 o44Var = getTypes().get(0);
        Context context = getContext();
        context.getClass();
        String strX = as4.x(o44Var, context);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.volume_panel_ios_overlay_content, (ViewGroup) null);
        viewInflate2.getClass();
        IosOverlayContentView iosOverlayContentView = (IosOverlayContentView) viewInflate2;
        iosOverlayContentView.setTitleText(strX);
        H(iosOverlayContentView);
        I(iosOverlayContentView);
        CardView cardView3 = this.R;
        if (cardView3 == null) {
            um1.w("panelCard");
            throw null;
        }
        cardView3.addView(iosOverlayContentView, getMatchParentParams());
        this.S = iosOverlayContentView;
        v50 v50Var = this.V;
        if (v50Var != null) {
            setAccentColorData(v50Var);
        }
        setPanelBackgroundColor(this.W);
        setSpacingPx(getItemSpacing());
        setCornerRadiusPx(get_cornerRadius());
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
        }
        getPanelShortcuts().x0(6, true);
        getPanelShortcuts().setAutoFit(true);
        if (this.n) {
            PanelShortcuts panelShortcuts = getPanelShortcuts();
            int i3 = this.d0;
            panelShortcuts.setPadding(i3, i3, i3, i3);
        }
    }

    @Override // defpackage.vo2
    public final void G() {
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setSwipeToChangeSlider(sharedPreferences.getBoolean(context.getString(R.string.key_ios_overlay_allow_swiping_sliders), context.getResources().getBoolean(R.bool.default_ios_overlay_allow_swiping_sliders)));
    }

    public final void H(IosOverlayContentView iosOverlayContentView) {
        v50 v50Var = this.V;
        if (v50Var != null) {
            int i = v50Var.b;
            if (iosOverlayContentView != null) {
                iosOverlayContentView.setTitleColor(i);
                iosOverlayContentView.setImageColor(i);
                iosOverlayContentView.getProgressView().setBackgroundColor(i);
            }
        }
    }

    public final void I(IosOverlayContentView iosOverlayContentView) {
        if (iosOverlayContentView != null) {
            IosOverlayProgressView progressView = iosOverlayContentView.getProgressView();
            int i = this.W;
            progressView.setAccentColor(Color.argb(255, Color.red(i), Color.green(i), Color.blue(i)));
        }
    }

    public final void J(IosOverlayContentView iosOverlayContentView, int i, int i2, o44 o44Var, boolean z) {
        ut3 ut3Var = xt3.a;
        int iK = xt3.k(getStyle(), o44Var, (int) ((i / i2) * 100.0f));
        if (iosOverlayContentView != null) {
            if (j(iK, o44Var) || z) {
                iosOverlayContentView.setImage(iK);
            }
            iosOverlayContentView.getProgressView().setProgress(i);
            iosOverlayContentView.getProgressView().setMaxProgress(i2);
        }
    }

    @Override // defpackage.vo2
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
        float f = 1.0f;
        setAlpha(tn2Var == tn2.b ? 0.0f : 1.0f);
        frameLayout.post(new ya0(this, on2Var, tn2Var, 10));
        eo2 panelManager = getPanelManager();
        WindowManager windowManager = panelManager != null ? panelManager.c : null;
        if (!this.n || windowManager == null) {
            return;
        }
        int iOrdinal = tn2Var.ordinal();
        if (iOrdinal == 0) {
            f = 0.0f;
        } else {
            if (iOrdinal != 1) {
                return;
            }
            getPanelShortcuts().setAlpha(0.0f);
            vk5.d(getPanelShortcuts(), getPanelShortcutsParams(), windowManager);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getPanelShortcuts().getAlpha(), f);
        valueAnimatorOfFloat.addUpdateListener(new tb(8, this));
        valueAnimatorOfFloat.addListener(new hn2(tn2Var, this, windowManager));
        valueAnimatorOfFloat.start();
    }

    @Override // defpackage.vo2
    public int getShortcutSize() {
        return this.b0;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.P;
    }

    public final boolean getSwipeToChangeSlider() {
        return this.U;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return getWidth();
    }

    @Override // defpackage.vo2
    public WindowManager.LayoutParams getWindowParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, (this.U ? 32 : 16) | 328200, -3);
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.gravity = 17;
        return layoutParams;
    }

    @Override // defpackage.vo2
    public final void m(boolean z) {
        x24 x24Var;
        super.m(z);
        if (!this.U || (x24Var = this.T) == null) {
            return;
        }
        ((ViewPager2) x24Var.d).c(0, false);
    }

    @Override // defpackage.vo2
    public final void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        HashMap map = this.a0;
        if (map.containsKey(o44Var)) {
            Object obj = map.get(o44Var);
            obj.getClass();
            gn2 gn2Var = (gn2) obj;
            gn2Var.a = i;
            gn2Var.b = i2;
        } else {
            gn2 gn2Var2 = new gn2();
            gn2Var2.a = i;
            gn2Var2.b = i2;
            map.put(o44Var, gn2Var2);
        }
        if (getTypes().isEmpty()) {
            return;
        }
        boolean z = this.U;
        if (z) {
            x24 x24Var = this.T;
            J(x24Var != null ? (IosOverlayContentView) ((ViewPager2) x24Var.d).findViewWithTag(o44Var) : null, i, i2, o44Var, false);
        } else {
            if (z || o44Var != getTypes().get(0)) {
                return;
            }
            J(this.S, i, i2, o44Var, false);
        }
    }

    @Override // defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.panel_shortcuts, (ViewGroup) null);
        viewInflate.getClass();
        setPanelShortcuts((PanelShortcuts) viewInflate);
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.panel_card);
        viewFindViewById.getClass();
        this.R = (CardView) viewFindViewById;
    }

    @Override // defpackage.vo2
    public final void q(boolean z) {
    }

    @Override // defpackage.vo2
    public final void s(boolean z, boolean z2) {
    }

    @Override // defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        p23 adapter;
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        this.V = v50Var;
        int i = v50Var.b;
        if (this.U) {
            x24 x24Var = this.T;
            if (x24Var != null) {
                ((PageIndicatorView2) x24Var.c).setSelectedColor(i);
            }
            x24 x24Var2 = this.T;
            if (x24Var2 != null) {
                ((PageIndicatorView2) x24Var2.c).setUnselectedColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.25f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb(63, Color.red(i), Color.green(i), Color.blue(i)));
            }
            x24 x24Var3 = this.T;
            if (x24Var3 != null) {
                ((PageIndicatorView2) x24Var3.c).requestLayout();
            }
            x24 x24Var4 = this.T;
            if (x24Var4 != null && (adapter = ((ViewPager2) x24Var4.d).getAdapter()) != null) {
                adapter.d();
            }
        } else {
            H(this.S);
        }
        getPanelShortcuts().setItemIconColor(i);
    }

    @Override // defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        CardView cardView = this.R;
        if (cardView != null) {
            cardView.setRadius(f);
        } else {
            um1.w("panelCard");
            throw null;
        }
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        getPanelShortcuts().v0((getItemSpacing() * 6) + (this.b0 * 6));
        if (this.n || (marginLayoutParams = (ViewGroup.MarginLayoutParams) getPanelShortcuts().getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.topMargin = i;
        marginLayoutParams.bottomMargin = 0;
    }

    @Override // defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        p23 adapter;
        super.setPanelBackgroundColor(i);
        this.W = i;
        CardView cardView = this.R;
        if (cardView == null) {
            um1.w("panelCard");
            throw null;
        }
        t83.D(cardView, i, getPanelElevation());
        if (this.U) {
            x24 x24Var = this.T;
            if (x24Var != null && (adapter = ((ViewPager2) x24Var.d).getAdapter()) != null) {
                adapter.d();
            }
        } else {
            I(this.S);
        }
        getPanelShortcuts().setItemBackgroundColor(i);
    }

    @Override // defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        setPanelPosition(sn2Var);
        getPanelShortcuts().setPosition(sn2Var);
        to2 layoutChangedListener = getLayoutChangedListener();
        if (layoutChangedListener != null) {
            ((eo2) ((gj2) layoutChangedListener).a).o();
        }
    }

    public final void setSwipeToChangeSlider(boolean z) {
        if (this.U == z) {
            return;
        }
        this.U = z;
        C();
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        getPanelShortcuts().v0((getItemSpacing() * 6) + (this.b0 * 6));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelIosOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelIosOverlay(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelIosOverlay(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
