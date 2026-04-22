package com.tombayley.volumepanel.service.ui.panels;

import android.animation.ArgbEvaluator;
import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperMIUI;
import defpackage.bk1;
import defpackage.d55;
import defpackage.dp2;
import defpackage.ec1;
import defpackage.ei4;
import defpackage.eo2;
import defpackage.g24;
import defpackage.gc4;
import defpackage.hn3;
import defpackage.in2;
import defpackage.jg0;
import defpackage.k85;
import defpackage.ki4;
import defpackage.kn2;
import defpackage.l92;
import defpackage.ln2;
import defpackage.lv2;
import defpackage.mi1;
import defpackage.mn2;
import defpackage.nm2;
import defpackage.nm4;
import defpackage.nn2;
import defpackage.o44;
import defpackage.pl0;
import defpackage.s42;
import defpackage.s82;
import defpackage.sn2;
import defpackage.t83;
import defpackage.tb;
import defpackage.tn2;
import defpackage.tt3;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vk5;
import defpackage.vn;
import defpackage.x60;
import defpackage.xg0;
import defpackage.xt;
import defpackage.xt3;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelMIUI extends dp2 {
    public static final /* synthetic */ int t0 = 0;
    public final ut3 T;
    public MyCardView U;
    public LinearLayout V;
    public CardView W;
    public gc4 a0;
    public int b0;
    public v50 c0;
    public boolean d0;
    public boolean e0;
    public final int f0;
    public final int g0;
    public int h0;
    public int i0;
    public final hn3 j0;
    public boolean k0;
    public xt l0;
    public final int m0;
    public kn2 n0;
    public final MediaPlayer o0;
    public final mn2 p0;
    public final nm2 q0;
    public final l92 r0;
    public final xg0 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelMIUI(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.d;
        this.f0 = (int) context.getResources().getDimension(R.dimen.miui_border_size);
        this.g0 = d55.o(context, 4);
        this.j0 = new hn3();
        this.k0 = nm4.o(context, R.bool.default_miui_use_original_style, s82.m(context, 0), context.getString(R.string.key_miui_use_original_style));
        this.m0 = d55.o(context, 20);
        this.n0 = kn2.a;
        this.o0 = MediaPlayer.create(context, R.raw.miui_countdown);
        this.p0 = new mn2(0, this);
        this.q0 = new nm2(3, this);
        this.r0 = l92.d;
        this.s0 = xg0.d;
    }

    public static void P(CardView cardView, float f, boolean z) {
        if (!z) {
            cardView.setRadius(f);
            return;
        }
        float radius = cardView.getRadius();
        if (radius == f) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(radius, f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new tb(9, cardView));
        valueAnimatorOfFloat.start();
    }

    private final float getMaxRadius() {
        float f = get_wrapperThickness() * 0.5f;
        return get_cornerRadius() > f ? f : get_cornerRadius();
    }

    private final int getSharedBtnColor() {
        gc4 gc4Var = this.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        Drawable background = gc4Var.g.getBackground();
        if (background instanceof ColorDrawable) {
            return ((ColorDrawable) background).getColor();
        }
        return 0;
    }

    private final void setWrapperElevation(float f) {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.getClass();
            ((WrapperMIUI) mi1Var).setSliderElevation(f);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = 0;
        int i2 = 0;
        for (Object obj : getTypes()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_miui, (ViewGroup) null);
            viewInflate.getClass();
            WrapperMIUI wrapperMIUI = (WrapperMIUI) viewInflate;
            if (!this.n && Build.VERSION.SDK_INT == 24) {
                setLayerType(1, null);
            }
            wrapperMIUI.setType(o44Var);
            wrapperMIUI.setPanelActions(getPanelActions());
            getWrappers().add(wrapperMIUI);
            wrapperMIUI.setExternalSliderListener(new bk1(this, o44Var, wrapperMIUI, 27));
            getSliderArea().addView(wrapperMIUI);
            I(i2, wrapperMIUI);
            i2 = i3;
        }
        X();
        k();
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        myCardView.setVisibility((getShowTools() && getShowExpandBtn()) ? 0 : 8);
        super.C();
        post(new in2(this, i));
    }

    @Override // defpackage.vo2
    public final void D() {
        if (!this.n) {
            getSliderArea().setTouchListener(getInterceptTouchListener());
        }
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
        X();
    }

    @Override // defpackage.vo2
    public final void G() {
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setUseOriginalStyle(sharedPreferences.getBoolean(context.getString(R.string.key_miui_use_original_style), context.getResources().getBoolean(R.bool.default_miui_use_original_style)));
    }

    @Override // defpackage.dp2
    public final void K() {
    }

    public final void Q(int i, int i2) {
        if (getSharedBtnColor() == i2) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(300L);
        valueAnimatorOfObject.addUpdateListener(new tb(10, this));
        valueAnimatorOfObject.start();
    }

    public final void R() {
        v50 v50Var = this.c0;
        int iL = k85.l(v50Var != null ? v50Var.b : 0);
        int iQ = k85.q(k85.l(this.b0), 0.6f);
        if (this.d0) {
            gc4 gc4Var = this.a0;
            if (gc4Var == null) {
                um1.w("toolsBinding");
                throw null;
            }
            V(gc4Var.g);
        } else {
            boolean z = this.e;
            gc4 gc4Var2 = this.a0;
            if (z) {
                if (gc4Var2 == null) {
                    um1.w("toolsBinding");
                    throw null;
                }
                gc4Var2.g.setBackgroundColor(0);
            } else {
                if (gc4Var2 == null) {
                    um1.w("toolsBinding");
                    throw null;
                }
                LinearLayout linearLayout = gc4Var2.g;
                int i = this.b0;
                linearLayout.setBackgroundColor(x60.c(i) > 0.2d ? x60.b(i, 0.08f, -16777216) : x60.b(i, 0.08f, -1));
            }
        }
        int i2 = this.d0 ? iL : iQ;
        gc4 gc4Var3 = this.a0;
        if (gc4Var3 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var3.i.setImageTintList(ColorStateList.valueOf(i2));
        gc4 gc4Var4 = this.a0;
        if (gc4Var4 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var4.j.setTextColor(i2);
        boolean z2 = this.e0;
        gc4 gc4Var5 = this.a0;
        if (z2) {
            if (gc4Var5 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            V(gc4Var5.k);
        } else {
            if (gc4Var5 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var5.k.setBackgroundColor(0);
            iL = iQ;
        }
        gc4 gc4Var6 = this.a0;
        if (gc4Var6 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var6.m.setImageTintList(ColorStateList.valueOf(iL));
        gc4 gc4Var7 = this.a0;
        if (gc4Var7 != null) {
            gc4Var7.n.setTextColor(iL);
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    public final void S() {
        float maxRadius = getMaxRadius();
        float f = this.e ? maxRadius / 2.0f : maxRadius;
        CardView cardView = this.W;
        if (cardView == null) {
            um1.w("sliderAreaCard");
            throw null;
        }
        cardView.setRadius(f);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        myCardView.setRadius(f);
        gc4 gc4Var = this.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var.h.setRadius(maxRadius);
        gc4 gc4Var2 = this.a0;
        if (gc4Var2 != null) {
            gc4Var2.l.setRadius(maxRadius);
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    public final void T() {
        int i = getPanelPosition() == sn2.a ? 3 : 5;
        if (!this.k0) {
            ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
            layoutParams.getClass();
            ((LinearLayout.LayoutParams) layoutParams).gravity = i;
            LinearLayout linearLayout = this.V;
            if (linearLayout == null) {
                um1.w("panelAreaHolder");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            layoutParams2.getClass();
            ((LinearLayout.LayoutParams) layoutParams2).gravity = i;
            MyCardView myCardView = this.U;
            if (myCardView == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = myCardView.getLayoutParams();
            layoutParams3.getClass();
            ((LinearLayout.LayoutParams) layoutParams3).gravity = i;
            CardView cardView = this.W;
            if (cardView == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            cardView.setCardBackgroundColor(0);
            CardView cardView2 = this.W;
            if (cardView2 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            cardView2.c(0, 0, 0, 0);
            CardView cardView3 = this.W;
            if (cardView3 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            cardView3.setCardElevation(0.0f);
            setWrapperElevation(getPanelElevation());
            CardView cardView4 = this.W;
            if (cardView4 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams4 = cardView4.getLayoutParams();
            layoutParams4.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = 0;
            CardView cardView5 = this.W;
            if (cardView5 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams5 = cardView5.getLayoutParams();
            layoutParams5.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = 0;
            CardView cardView6 = this.W;
            if (cardView6 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            cardView6.c(0, 0, 0, 0);
        } else if (this.e) {
            ViewGroup.LayoutParams layoutParams6 = getPanelShortcuts().getLayoutParams();
            layoutParams6.getClass();
            ((LinearLayout.LayoutParams) layoutParams6).gravity = 1;
            LinearLayout linearLayout2 = this.V;
            if (linearLayout2 == null) {
                um1.w("panelAreaHolder");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams7 = linearLayout2.getLayoutParams();
            layoutParams7.getClass();
            ((LinearLayout.LayoutParams) layoutParams7).gravity = 1;
            MyCardView myCardView2 = this.U;
            if (myCardView2 == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams8 = myCardView2.getLayoutParams();
            layoutParams8.getClass();
            ((LinearLayout.LayoutParams) layoutParams8).gravity = 1;
            CardView cardView7 = this.W;
            if (cardView7 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            t83.D(cardView7, this.b0, getPanelElevation());
            CardView cardView8 = this.W;
            if (cardView8 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            int i2 = this.m0;
            cardView8.c(i2, i2, i2, i2);
            setWrapperElevation(0.0f);
        } else {
            CardView cardView9 = this.W;
            if (cardView9 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            cardView9.c(0, 0, 0, 0);
            setWrapperElevation(getPanelElevation());
            ViewGroup.LayoutParams layoutParams9 = getPanelShortcuts().getLayoutParams();
            layoutParams9.getClass();
            ((LinearLayout.LayoutParams) layoutParams9).gravity = i;
            LinearLayout linearLayout3 = this.V;
            if (linearLayout3 == null) {
                um1.w("panelAreaHolder");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams10 = linearLayout3.getLayoutParams();
            layoutParams10.getClass();
            ((LinearLayout.LayoutParams) layoutParams10).gravity = i;
            MyCardView myCardView3 = this.U;
            if (myCardView3 == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams11 = myCardView3.getLayoutParams();
            layoutParams11.getClass();
            ((LinearLayout.LayoutParams) layoutParams11).gravity = i;
        }
        W((int) (getItemSpacing() / 2.0f));
    }

    public final void U() {
        if (!this.n) {
            gc4 gc4Var = this.a0;
            if (gc4Var == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var.f.setVisibility(8);
            gc4 gc4Var2 = this.a0;
            if (gc4Var2 != null) {
                gc4Var2.e.setVisibility(8);
                return;
            } else {
                um1.w("toolsBinding");
                throw null;
            }
        }
        boolean z = (this.e0 || this.d0) && this.e;
        gc4 gc4Var3 = this.a0;
        if (gc4Var3 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var3.f.setVisibility(z ? 0 : 8);
        gc4 gc4Var4 = this.a0;
        if (gc4Var4 != null) {
            gc4Var4.e.setVisibility(z ? 0 : 8);
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    public final void V(View view) {
        v50 v50Var = this.c0;
        int i = v50Var != null ? v50Var.b : 0;
        tt3 tt3Var = v50Var != null ? v50Var.a : null;
        int i2 = tt3Var == null ? -1 : ln2.a[tt3Var.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                view.setBackgroundColor(i);
                return;
            }
            if (i2 != 2) {
                ki4.a();
                return;
            }
            v50 v50Var2 = this.c0;
            v50Var2.getClass();
            ec1 ec1Var = v50Var2.c;
            hn3 hn3Var = this.j0;
            hn3Var.c(ec1Var);
            view.setBackground(hn3Var);
        }
    }

    public final void W(int i) {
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

    public final void X() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
        int i = get_wrapperThickness() - (this.f0 * 2);
        gc4 gc4Var = this.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var.h.getLayoutParams().height = i;
        gc4 gc4Var2 = this.a0;
        if (gc4Var2 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var2.l.getLayoutParams().height = i;
        setCornerRadiusPx(get_cornerRadius());
    }

    @Override // defpackage.vo2
    public final void c() {
        xt xtVar = this.l0;
        xtVar.getClass();
        xtVar.a(1);
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        xg0 xg0Var = this.s0;
        if (xg0Var != null) {
            mn2 mn2Var = this.p0;
            mn2Var.getClass();
            ((CopyOnWriteArrayList) xg0Var.b).remove(mn2Var);
        }
        l92 l92Var = this.r0;
        if (l92Var != null) {
            nm2 nm2Var = this.q0;
            nm2Var.getClass();
            ((CopyOnWriteArrayList) l92Var.b).remove(nm2Var);
        }
        xt xtVar = this.l0;
        if (xtVar != null) {
            xtVar.b = false;
            vk5.A((View) xtVar.d, (WindowManager) xtVar.c);
        }
        gc4 gc4Var = this.a0;
        if (gc4Var != null) {
            gc4Var.f.d();
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    public final boolean getUseOriginalStyle() {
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
        if (tn2Var == tn2.a) {
            T();
        }
    }

    @Override // defpackage.vo2
    public final void o() {
        if (this.e) {
            s(false, true);
            return;
        }
        eo2 panelManager = getPanelManager();
        if (panelManager != null) {
            panelManager.e(null);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        LayoutTransition layoutTransition;
        super.onFinishInflate();
        final int i = 0;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.volume_panel_miui_tools, (ViewGroup) null, false);
        int i2 = R.id.dnd_timer;
        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, R.id.dnd_timer);
        if (appCompatTextView != null) {
            i2 = R.id.expand_btn;
            AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate, R.id.expand_btn);
            if (appCompatImageView != null) {
                i2 = R.id.expand_btn_container;
                FrameLayout frameLayout = (FrameLayout) jg0.l(viewInflate, R.id.expand_btn_container);
                if (frameLayout != null) {
                    i2 = R.id.expanded_divider;
                    View viewL = jg0.l(viewInflate, R.id.expanded_divider);
                    if (viewL != null) {
                        i2 = R.id.slider_track;
                        MIUISlideTrack mIUISlideTrack = (MIUISlideTrack) jg0.l(viewInflate, R.id.slider_track);
                        if (mIUISlideTrack != null) {
                            i2 = R.id.tool_expanded_dnd;
                            LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, R.id.tool_expanded_dnd);
                            if (linearLayout != null) {
                                i2 = R.id.tool_expanded_dnd_card;
                                CardView cardView = (CardView) jg0.l(viewInflate, R.id.tool_expanded_dnd_card);
                                if (cardView != null) {
                                    i2 = R.id.tool_expanded_dnd_image;
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) jg0.l(viewInflate, R.id.tool_expanded_dnd_image);
                                    if (appCompatImageView2 != null) {
                                        i2 = R.id.tool_expanded_dnd_text;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(viewInflate, R.id.tool_expanded_dnd_text);
                                        if (appCompatTextView2 != null) {
                                            i2 = R.id.tool_expanded_vibrate;
                                            LinearLayout linearLayout2 = (LinearLayout) jg0.l(viewInflate, R.id.tool_expanded_vibrate);
                                            if (linearLayout2 != null) {
                                                i2 = R.id.tool_expanded_vibrate_card;
                                                CardView cardView2 = (CardView) jg0.l(viewInflate, R.id.tool_expanded_vibrate_card);
                                                if (cardView2 != null) {
                                                    i2 = R.id.tool_expanded_vibrate_image;
                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) jg0.l(viewInflate, R.id.tool_expanded_vibrate_image);
                                                    if (appCompatImageView3 != null) {
                                                        i2 = R.id.tool_expanded_vibrate_text;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) jg0.l(viewInflate, R.id.tool_expanded_vibrate_text);
                                                        if (appCompatTextView3 != null) {
                                                            i2 = R.id.tools_linear_layout;
                                                            LinearLayout linearLayout3 = (LinearLayout) jg0.l(viewInflate, R.id.tools_linear_layout);
                                                            if (linearLayout3 != null) {
                                                                i2 = R.id.tools_top_area;
                                                                if (((FrameLayout) jg0.l(viewInflate, R.id.tools_top_area)) != null) {
                                                                    this.a0 = new gc4((LinearLayout) viewInflate, appCompatTextView, appCompatImageView, frameLayout, viewL, mIUISlideTrack, linearLayout, cardView, appCompatImageView2, appCompatTextView2, linearLayout2, cardView2, appCompatImageView3, appCompatTextView3, linearLayout3);
                                                                    ViewGroup.LayoutParams layoutParams = cardView2.getLayoutParams();
                                                                    layoutParams.getClass();
                                                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                                                    int i3 = this.g0;
                                                                    marginLayoutParams.leftMargin = i3;
                                                                    marginLayoutParams.topMargin = i3;
                                                                    marginLayoutParams.rightMargin = i3;
                                                                    marginLayoutParams.bottomMargin = i3;
                                                                    View viewFindViewById = findViewById(R.id.panel_area_holder);
                                                                    viewFindViewById.getClass();
                                                                    this.V = (LinearLayout) viewFindViewById;
                                                                    View viewFindViewById2 = findViewById(R.id.slider_area_card);
                                                                    viewFindViewById2.getClass();
                                                                    this.W = (CardView) viewFindViewById2;
                                                                    View viewFindViewById3 = findViewById(R.id.tools_area_card);
                                                                    viewFindViewById3.getClass();
                                                                    this.U = (MyCardView) viewFindViewById3;
                                                                    gc4 gc4Var = this.a0;
                                                                    if (gc4Var == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    gc4Var.d.setOnClickListener(new View.OnClickListener(this) { // from class: jn2
                                                                        public final /* synthetic */ PanelMIUI b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
                                                                        @Override // android.view.View.OnClickListener
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                            To view partially-correct add '--show-bad-code' argument
                                                                        */
                                                                        public final void onClick(android.view.View r6) {
                                                                            /*
                                                                                Method dump skipped, instruction units count: 220
                                                                                To view this dump add '--comments-level debug' option
                                                                            */
                                                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.jn2.onClick(android.view.View):void");
                                                                        }
                                                                    });
                                                                    MyCardView myCardView = this.U;
                                                                    if (myCardView == null) {
                                                                        um1.w("toolsAreaCard");
                                                                        throw null;
                                                                    }
                                                                    gc4 gc4Var2 = this.a0;
                                                                    if (gc4Var2 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    myCardView.addView(gc4Var2.a);
                                                                    final int i4 = 1;
                                                                    xg0 xg0Var = this.s0;
                                                                    if (xg0Var != null) {
                                                                        mn2 mn2Var = this.p0;
                                                                        mn2Var.getClass();
                                                                        ((CopyOnWriteArrayList) xg0Var.b).add(mn2Var);
                                                                        boolean z = ((NotificationManager) xg0Var.c).getCurrentInterruptionFilter() != 1;
                                                                        PanelMIUI panelMIUI = (PanelMIUI) mn2Var.b;
                                                                        panelMIUI.d0 = z;
                                                                        if (panelMIUI.n) {
                                                                            panelMIUI.U();
                                                                        }
                                                                    }
                                                                    l92 l92Var = this.r0;
                                                                    if (l92Var != null) {
                                                                        l92Var.h(this.q0, true);
                                                                    }
                                                                    gc4 gc4Var3 = this.a0;
                                                                    if (gc4Var3 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    gc4Var3.k.setOnClickListener(new View.OnClickListener(this) { // from class: jn2
                                                                        public final /* synthetic */ PanelMIUI b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
                                                                        @Override // android.view.View.OnClickListener
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                            To view partially-correct add '--show-bad-code' argument
                                                                        */
                                                                        public final void onClick(android.view.View r6) {
                                                                            /*
                                                                                Method dump skipped, instruction units count: 220
                                                                                To view this dump add '--comments-level debug' option
                                                                            */
                                                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.jn2.onClick(android.view.View):void");
                                                                        }
                                                                    });
                                                                    gc4 gc4Var4 = this.a0;
                                                                    if (gc4Var4 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    final int i5 = 2;
                                                                    gc4Var4.g.setOnClickListener(new View.OnClickListener(this) { // from class: jn2
                                                                        public final /* synthetic */ PanelMIUI b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
                                                                        @Override // android.view.View.OnClickListener
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                            To view partially-correct add '--show-bad-code' argument
                                                                        */
                                                                        public final void onClick(android.view.View r6) {
                                                                            /*
                                                                                Method dump skipped, instruction units count: 220
                                                                                To view this dump add '--comments-level debug' option
                                                                            */
                                                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.jn2.onClick(android.view.View):void");
                                                                        }
                                                                    });
                                                                    getPanelShortcuts().setAnimationDuration(100L);
                                                                    ViewGroup viewGroup = (ViewGroup) getParent();
                                                                    if (viewGroup != null && (layoutTransition = viewGroup.getLayoutTransition()) != null) {
                                                                        layoutTransition.enableTransitionType(4);
                                                                    }
                                                                    LayoutTransition layoutTransition2 = getLayoutTransition();
                                                                    if (layoutTransition2 != null) {
                                                                        layoutTransition2.enableTransitionType(4);
                                                                    }
                                                                    LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
                                                                    if (layoutTransition3 != null) {
                                                                        layoutTransition3.enableTransitionType(4);
                                                                    }
                                                                    gc4 gc4Var5 = this.a0;
                                                                    if (gc4Var5 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition4 = gc4Var5.d.getLayoutTransition();
                                                                    if (layoutTransition4 != null) {
                                                                        layoutTransition4.enableTransitionType(4);
                                                                        layoutTransition4.enableTransitionType(0);
                                                                        layoutTransition4.enableTransitionType(1);
                                                                        layoutTransition4.enableTransitionType(3);
                                                                        layoutTransition4.enableTransitionType(2);
                                                                    }
                                                                    gc4 gc4Var6 = this.a0;
                                                                    if (gc4Var6 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition5 = gc4Var6.o.getLayoutTransition();
                                                                    if (layoutTransition5 != null) {
                                                                        layoutTransition5.enableTransitionType(4);
                                                                    }
                                                                    gc4 gc4Var7 = this.a0;
                                                                    if (gc4Var7 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition6 = gc4Var7.a.getLayoutTransition();
                                                                    if (layoutTransition6 != null) {
                                                                        layoutTransition6.enableTransitionType(4);
                                                                    }
                                                                    LayoutTransition layoutTransition7 = getLayoutTransition();
                                                                    if (layoutTransition7 != null) {
                                                                        t83.C(layoutTransition7);
                                                                    }
                                                                    LayoutTransition layoutTransition8 = getSliderArea().getLayoutTransition();
                                                                    if (layoutTransition8 != null) {
                                                                        t83.C(layoutTransition8);
                                                                    }
                                                                    CardView cardView3 = this.W;
                                                                    if (cardView3 == null) {
                                                                        um1.w("sliderAreaCard");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition9 = cardView3.getLayoutTransition();
                                                                    if (layoutTransition9 != null) {
                                                                        t83.C(layoutTransition9);
                                                                    }
                                                                    MyCardView myCardView2 = this.U;
                                                                    if (myCardView2 == null) {
                                                                        um1.w("toolsAreaCard");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition10 = myCardView2.getLayoutTransition();
                                                                    if (layoutTransition10 != null) {
                                                                        t83.C(layoutTransition10);
                                                                    }
                                                                    gc4 gc4Var8 = this.a0;
                                                                    if (gc4Var8 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition11 = gc4Var8.d.getLayoutTransition();
                                                                    if (layoutTransition11 != null) {
                                                                        t83.C(layoutTransition11);
                                                                    }
                                                                    gc4 gc4Var9 = this.a0;
                                                                    if (gc4Var9 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition12 = gc4Var9.o.getLayoutTransition();
                                                                    if (layoutTransition12 != null) {
                                                                        t83.C(layoutTransition12);
                                                                    }
                                                                    gc4 gc4Var10 = this.a0;
                                                                    if (gc4Var10 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition13 = gc4Var10.h.getLayoutTransition();
                                                                    if (layoutTransition13 != null) {
                                                                        t83.C(layoutTransition13);
                                                                    }
                                                                    gc4 gc4Var11 = this.a0;
                                                                    if (gc4Var11 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition14 = gc4Var11.g.getLayoutTransition();
                                                                    if (layoutTransition14 != null) {
                                                                        t83.C(layoutTransition14);
                                                                    }
                                                                    gc4 gc4Var12 = this.a0;
                                                                    if (gc4Var12 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition15 = gc4Var12.l.getLayoutTransition();
                                                                    if (layoutTransition15 != null) {
                                                                        t83.C(layoutTransition15);
                                                                    }
                                                                    gc4 gc4Var13 = this.a0;
                                                                    if (gc4Var13 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition16 = gc4Var13.k.getLayoutTransition();
                                                                    if (layoutTransition16 != null) {
                                                                        t83.C(layoutTransition16);
                                                                    }
                                                                    gc4 gc4Var14 = this.a0;
                                                                    if (gc4Var14 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    LayoutTransition layoutTransition17 = gc4Var14.a.getLayoutTransition();
                                                                    if (layoutTransition17 != null) {
                                                                        t83.C(layoutTransition17);
                                                                    }
                                                                    long[] jArr = {900000, 1800000, 3600000, 7200000, 28800000};
                                                                    gc4 gc4Var15 = this.a0;
                                                                    if (gc4Var15 == null) {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                    MIUISlideTrack mIUISlideTrack2 = gc4Var15.f;
                                                                    mIUISlideTrack2.setThumbDrawable(mIUISlideTrack2.getContext().getDrawable(R.drawable.ic_miui_timer));
                                                                    mIUISlideTrack2.setMainText(mIUISlideTrack2.getContext().getString(R.string.count_down));
                                                                    mIUISlideTrack2.setCountDownValues(jArr);
                                                                    mIUISlideTrack2.setCountDownListener(new s42(5, this));
                                                                    mIUISlideTrack2.setDragListener(new bk1(this, mIUISlideTrack2, jArr, 26));
                                                                    gc4 gc4Var16 = this.a0;
                                                                    if (gc4Var16 != null) {
                                                                        gc4Var16.f.setVisibility(0);
                                                                        return;
                                                                    } else {
                                                                        um1.w("toolsBinding");
                                                                        throw null;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    @Override // defpackage.vo2
    public final void r() {
        this.n = true;
        Context context = getContext();
        context.getClass();
        eo2 panelManager = getPanelManager();
        panelManager.getClass();
        xt xtVar = new xt(context, panelManager.c);
        xtVar.a = new l92(12, this, xtVar);
        this.l0 = xtVar;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        eo2 panelManager;
        if (this.f) {
            return;
        }
        super.s(z, z2);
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
        if (this.e && (panelManager = getPanelManager()) != null) {
            panelManager.k(-1);
        }
        vn vnVar = new vn();
        vnVar.K(new nn2(this, 1));
        float maxRadius = getMaxRadius();
        gc4 gc4Var = this.a0;
        int i = 0;
        if (z) {
            if (gc4Var == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var.l.setVisibility(0);
            gc4 gc4Var2 = this.a0;
            if (gc4Var2 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var2.o.setWeightSum(2.0f);
            gc4 gc4Var3 = this.a0;
            if (gc4Var3 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var3.j.setVisibility(0);
            gc4 gc4Var4 = this.a0;
            if (gc4Var4 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var4.e.setVisibility(0);
            CardView cardView = this.W;
            if (cardView == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            float f = maxRadius / 2.0f;
            P(cardView, f, z2);
            MyCardView myCardView = this.U;
            if (myCardView == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            P(myCardView, f, z2);
            if (!this.d0) {
                Q(getSharedBtnColor(), 0);
            }
            gc4 gc4Var5 = this.a0;
            if (gc4Var5 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = gc4Var5.h.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i2 = this.g0;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.rightMargin = i2;
            marginLayoutParams.bottomMargin = i2;
            U();
            gc4 gc4Var6 = this.a0;
            if (gc4Var6 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var6.b.setVisibility(4);
            gc4 gc4Var7 = this.a0;
            if (gc4Var7 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var7.c.setVisibility(8);
            if (z2) {
                gc4 gc4Var8 = this.a0;
                if (gc4Var8 == null) {
                    um1.w("toolsBinding");
                    throw null;
                }
                g24.a(gc4Var8.d, vnVar);
            }
        } else {
            if (gc4Var == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var.l.setVisibility(8);
            gc4 gc4Var9 = this.a0;
            if (gc4Var9 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var9.o.setWeightSum(1.0f);
            gc4 gc4Var10 = this.a0;
            if (gc4Var10 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var10.j.setVisibility(8);
            gc4 gc4Var11 = this.a0;
            if (gc4Var11 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var11.e.setVisibility(8);
            CardView cardView2 = this.W;
            if (cardView2 == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            P(cardView2, maxRadius, z2);
            MyCardView myCardView2 = this.U;
            if (myCardView2 == null) {
                um1.w("toolsAreaCard");
                throw null;
            }
            P(myCardView2, maxRadius, z2);
            if (!this.d0) {
                int sharedBtnColor = getSharedBtnColor();
                int i3 = this.b0;
                Q(sharedBtnColor, x60.c(i3) > 0.2d ? x60.b(i3, 0.08f, -16777216) : x60.b(i3, 0.08f, -1));
            }
            gc4 gc4Var12 = this.a0;
            if (gc4Var12 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = gc4Var12.h.getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            int i4 = this.f0;
            marginLayoutParams2.leftMargin = i4;
            marginLayoutParams2.topMargin = i4;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i4;
            U();
            gc4 gc4Var13 = this.a0;
            if (gc4Var13 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var13.b.setVisibility(4);
            gc4 gc4Var14 = this.a0;
            if (gc4Var14 == null) {
                um1.w("toolsBinding");
                throw null;
            }
            gc4Var14.c.setVisibility(0);
            if (z2) {
                gc4 gc4Var15 = this.a0;
                if (gc4Var15 == null) {
                    um1.w("toolsBinding");
                    throw null;
                }
                g24.a(gc4Var15.d, vnVar);
            }
        }
        T();
        S();
        setSpacingPx(getItemSpacing());
        if (getPanelPosition() == sn2Var) {
            vn vnVar2 = new vn();
            vnVar2.K(new nn2(this, i));
            g24.a(getSliderArea(), vnVar2);
        }
        eo2 panelManager4 = getPanelManager();
        if (panelManager4 != null && panelManager4.g().b()) {
            i = 1;
        }
        boolean z3 = this.n;
        if (z3 && z && i != 0) {
            xt xtVar = this.l0;
            xtVar.getClass();
            xtVar.a(-1);
        } else if (z3) {
            xt xtVar2 = this.l0;
            xtVar2.getClass();
            xtVar2.a(1);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        this.c0 = v50Var;
        R();
        gc4 gc4Var = this.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        MIUISlideTrack mIUISlideTrack = gc4Var.f;
        mIUISlideTrack.setProgressColorData(v50Var);
        mIUISlideTrack.setThumbSelectedColor(v50Var.b);
        mIUISlideTrack.setThumbIconSelectedColor(x60.c(v50Var.b) > 0.4d ? -16777216 : -1);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        S();
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        super.setOtherPanelsSpacing(i);
        this.h0 = i;
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = myCardView.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.h0 + this.i0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        int iL = k85.l(i);
        this.b0 = i;
        if (this.k0 && this.e) {
            CardView cardView = this.W;
            if (cardView == null) {
                um1.w("sliderAreaCard");
                throw null;
            }
            t83.D(cardView, i, getPanelElevation());
        }
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        t83.D(myCardView, i, getPanelElevation());
        gc4 gc4Var = this.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var.c.setImageTintList(ColorStateList.valueOf(k85.q(iL, 0.4f)));
        gc4 gc4Var2 = this.a0;
        if (gc4Var2 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var2.e.setBackgroundColor(k85.q(iL, 0.1f));
        getPanelShortcuts().setItemBackgroundColor(i);
        getPanelShortcuts().setItemIconColor(k85.q(iL, 0.8f));
        R();
        gc4 gc4Var3 = this.a0;
        if (gc4Var3 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var3.b.setTextColor(k85.q(iL, 0.8f));
        gc4 gc4Var4 = this.a0;
        if (gc4Var4 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        MIUISlideTrack mIUISlideTrack = gc4Var4.f;
        mIUISlideTrack.setPointColor(k85.q(iL, 0.7f));
        mIUISlideTrack.setMainTextColor(iL);
        mIUISlideTrack.setThumbIconUnselectedColor(iL);
        if (x60.c(i) > 0.5d) {
            mIUISlideTrack.setBackgroundColor(x60.b(i, 0.04f, -16777216));
            mIUISlideTrack.setThumbUnselectedColor(k85.F(i, 0.12f));
        } else {
            mIUISlideTrack.setBackgroundColor(x60.b(i, 0.4f, -16777216));
            mIUISlideTrack.setThumbUnselectedColor(k85.F(i, 0.1f));
        }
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
        T();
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
        W(i2);
    }

    public final void setUseOriginalStyle(boolean z) {
        this.k0 = z;
        T();
        S();
        if (!this.k0) {
            setWrapperElevation(getPanelElevation());
        }
        setClipToOutline(false);
        CardView cardView = this.W;
        if (cardView != null) {
            cardView.setClipToOutline(z);
        } else {
            um1.w("sliderAreaCard");
            throw null;
        }
    }

    @Override // defpackage.dp2
    public void setWrapperSpacing(int i) {
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        X();
    }

    @Override // defpackage.vo2
    public final void u() {
        int iF;
        int panelEdgeMargin = getPanelEdgeMargin();
        int panelEdgeMargin2 = getPanelEdgeMargin();
        if (this.n) {
            Context context = getContext();
            iF = nm4.f(context, 44, context);
        } else {
            iF = 0;
        }
        setPadding(panelEdgeMargin, 0, panelEdgeMargin2, iF);
    }

    @Override // defpackage.vo2
    public final void v() {
        S();
        ut3 ut3Var = xt3.a;
        Context context = getContext();
        context.getClass();
        this.i0 = xt3.i(getStyle(), context);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("toolsAreaCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = myCardView.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.h0 + this.i0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        this.j0.d(z);
        gc4 gc4Var = this.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        MIUISlideTrack mIUISlideTrack = gc4Var.f;
        mIUISlideTrack.N.d(z);
        mIUISlideTrack.O.d(z);
    }

    @Override // defpackage.vo2
    public final void x() {
        LayoutTransition layoutTransition = getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.disableTransitionType(4);
        }
        LayoutTransition layoutTransition2 = getSliderArea().getLayoutTransition();
        if (layoutTransition2 != null) {
            layoutTransition2.disableTransitionType(4);
        }
    }

    @Override // defpackage.vo2
    public final void y() {
        LayoutTransition layoutTransition = getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.enableTransitionType(4);
        }
        LayoutTransition layoutTransition2 = getSliderArea().getLayoutTransition();
        if (layoutTransition2 != null) {
            layoutTransition2.enableTransitionType(4);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelMIUI(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelMIUI(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelMIUI(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
