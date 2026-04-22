package com.tombayley.volumepanel.service.ui.panels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyLinearLayout;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUiVert;
import defpackage.a74;
import defpackage.bk1;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.fo2;
import defpackage.g24;
import defpackage.go2;
import defpackage.ho2;
import defpackage.lv2;
import defpackage.mi1;
import defpackage.nm4;
import defpackage.o44;
import defpackage.pl0;
import defpackage.sn2;
import defpackage.t83;
import defpackage.tn2;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vn;
import defpackage.vv;
import defpackage.x60;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelOneUi extends dp2 {
    public static final /* synthetic */ int f0 = 0;
    public final ut3 T;
    public FrameLayout U;
    public MyLinearLayout V;
    public FrameLayout W;
    public CardView a0;
    public TextView b0;
    public CustomShortcutView c0;
    public final float d0;
    public boolean e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelOneUi(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.g;
        this.d0 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPanelExpanded$lambda$0(PanelOneUi panelOneUi) {
        if (panelOneUi.e0) {
            return;
        }
        panelOneUi.e0 = true;
        CardView cardView = panelOneUi.a0;
        if (cardView != null) {
            cardView.setVisibility(0);
        } else {
            um1.w("expandedPanelCard");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        WrapperOneUi wrapperOneUi;
        FrameLayout frameLayout = this.U;
        if (frameLayout == null) {
            um1.w("mainSliderArea");
            throw null;
        }
        frameLayout.removeAllViews();
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Context context = getContext();
        int iF = nm4.f(context, 150, context);
        Iterator<T> it = getTypes().iterator();
        int i = 0;
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                CustomShortcutView customShortcutView = this.c0;
                if (customShortcutView == null) {
                    um1.w("customShortcut");
                    throw null;
                }
                customShortcutView.setShortcutClickListener(getCustomShortcutClickListener());
                FrameLayout frameLayout2 = this.W;
                if (frameLayout2 == null) {
                    um1.w("expandedPanelCardContainer");
                    throw null;
                }
                frameLayout2.measure(0, 0);
                FrameLayout frameLayout3 = this.U;
                if (frameLayout3 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
                FrameLayout frameLayout4 = this.W;
                if (frameLayout4 == null) {
                    um1.w("expandedPanelCardContainer");
                    throw null;
                }
                layoutParams.height = frameLayout4.getMeasuredHeight();
                FrameLayout frameLayout5 = this.U;
                if (frameLayout5 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                frameLayout5.requestLayout();
                k();
                R();
                post(new fo2(this, i2));
                super.C();
                getPanelShortcuts().x0(4, true);
                return;
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) next;
            go2 go2Var = go2.b;
            go2 go2Var2 = i == 0 ? go2Var : go2.a;
            if (go2Var2 == go2Var) {
                View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_one_ui_vert, (ViewGroup) null);
                viewInflate.getClass();
                wrapperOneUi = (WrapperOneUiVert) viewInflate;
            } else {
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.volume_wrapper_one_ui_horz, (ViewGroup) null);
                viewInflate2.getClass();
                wrapperOneUi = (WrapperOneUi) viewInflate2;
            }
            if (!this.n && Build.VERSION.SDK_INT == 24) {
                setLayerType(1, null);
            }
            wrapperOneUi.setType(o44Var);
            wrapperOneUi.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                WrapperOneUiVert wrapperOneUiVert = (WrapperOneUiVert) wrapperOneUi;
                wrapperOneUiVert.getExpandBtn().setVisibility(0);
                wrapperOneUiVert.getExpandBtn().setOnClickListener(new vv(18, this));
            }
            getWrappers().add(wrapperOneUi);
            wrapperOneUi.setSliderListener(new bk1(this, o44Var, wrapperOneUi, 28));
            wrapperOneUi.setOrientation(go2Var2);
            if (go2Var2 == go2Var) {
                FrameLayout frameLayout6 = this.U;
                if (frameLayout6 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                frameLayout6.addView(wrapperOneUi);
                WrapperOneUiVert wrapperOneUiVert2 = (WrapperOneUiVert) wrapperOneUi;
                wrapperOneUiVert2.getExpandBtn();
                wrapperOneUi.setWrapperWidth(get_wrapperThickness());
                wrapperOneUiVert2.setSliderHeight(iF);
            } else {
                getSliderArea().addView(wrapperOneUi);
                wrapperOneUi.getLayoutParams().width = -1;
            }
            i = i3;
        }
    }

    @Override // defpackage.vo2
    public final void D() {
        MyLinearLayout myLinearLayout = this.V;
        if (myLinearLayout != null) {
            if (myLinearLayout != null) {
                myLinearLayout.setTouchListener(getInterceptTouchListener());
            } else {
                um1.w("containerArea");
                throw null;
            }
        }
    }

    @Override // defpackage.dp2
    public final void J(boolean z, boolean z2) {
    }

    @Override // defpackage.dp2
    public final void K() {
    }

    public final void Q() {
        float itemSpacing = getItemSpacing() / 2.0f;
        int iOrdinal = getPanelPosition().ordinal();
        if (iOrdinal == 0) {
            FrameLayout frameLayout = this.W;
            if (frameLayout == null) {
                um1.w("expandedPanelCardContainer");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = getItemSpacing();
            MyLinearLayout myLinearLayout = this.V;
            if (myLinearLayout != null) {
                myLinearLayout.setPadding((int) (getItemSpacing() * 0.5f), 0, 0, 0);
                return;
            } else {
                um1.w("containerArea");
                throw null;
            }
        }
        if (iOrdinal != 1) {
            return;
        }
        FrameLayout frameLayout2 = this.W;
        if (frameLayout2 == null) {
            um1.w("expandedPanelCardContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
        layoutParams2.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.leftMargin = getItemSpacing();
        marginLayoutParams2.rightMargin = 0;
        MyLinearLayout myLinearLayout2 = this.V;
        if (myLinearLayout2 != null) {
            myLinearLayout2.setPadding(0, 0, (int) itemSpacing, 0);
        } else {
            um1.w("containerArea");
            throw null;
        }
    }

    public final void R() {
        int i = 0;
        for (Object obj : getWrappers()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            mi1 mi1Var = (mi1) obj;
            if (i == 0) {
                mi1Var.getClass();
                ((WrapperOneUi) mi1Var).setSliderThickness(get_wrapperThickness());
            } else {
                mi1Var.getClass();
                ((WrapperOneUi) mi1Var).setHorzSliderLength(get_sliderLength());
            }
            i = i2;
        }
    }

    @Override // defpackage.vo2
    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView != null) {
            return ei4.e(customShortcutView);
        }
        um1.w("customShortcut");
        throw null;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        MyLinearLayout myLinearLayout = this.V;
        if (myLinearLayout != null) {
            return myLinearLayout.getHeight();
        }
        um1.w("containerArea");
        throw null;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        MyLinearLayout myLinearLayout = this.V;
        if (myLinearLayout != null) {
            return myLinearLayout.getWidth();
        }
        um1.w("containerArea");
        throw null;
    }

    @Override // defpackage.vo2
    public final void l(tn2 tn2Var) {
        if (tn2Var == tn2.a) {
            s(this.e, false);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.container_area);
        viewFindViewById.getClass();
        this.V = (MyLinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.slider_main_area);
        viewFindViewById2.getClass();
        this.U = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.expanded_panel_card_container);
        viewFindViewById3.getClass();
        this.W = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.expanded_panel_card);
        viewFindViewById4.getClass();
        this.a0 = (CardView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.panel_title);
        viewFindViewById5.getClass();
        this.b0 = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.custom_shortcut);
        viewFindViewById6.getClass();
        this.c0 = (CustomShortcutView) viewFindViewById6;
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setCustomShortcut(sharedPreferences.getInt(context.getString(R.string.key_one_ui_panel_shortcut), context.getResources().getInteger(R.integer.default_one_ui_panel_shortcut)));
        MyLinearLayout myLinearLayout = this.V;
        if (myLinearLayout == null) {
            um1.w("containerArea");
            throw null;
        }
        myLinearLayout.getLayoutTransition().disableTransitionType(4);
        getLayoutTransition().enableTransitionType(4);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            um1.w("expandedPanelCardContainer");
            throw null;
        }
        int i = 1;
        for (int size = frameLayout.getLayoutTransition().getTransitionListeners().size() - 1; -1 < size; size--) {
            FrameLayout frameLayout2 = this.W;
            if (frameLayout2 == null) {
                um1.w("expandedPanelCardContainer");
                throw null;
            }
            frameLayout2.getLayoutTransition().getTransitionListeners().remove(size);
        }
        int i2 = 0;
        boolean z3 = getPanelPosition() == sn2.a;
        vn vnVar = new vn();
        if (!z) {
            vnVar.K(new ho2(z3, this, i));
            CardView cardView = this.a0;
            if (!z2) {
                if (cardView == null) {
                    um1.w("expandedPanelCard");
                    throw null;
                }
                cardView.setVisibility(4);
                FrameLayout frameLayout3 = this.W;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                    return;
                } else {
                    um1.w("expandedPanelCardContainer");
                    throw null;
                }
            }
            if (cardView == null) {
                um1.w("expandedPanelCard");
                throw null;
            }
            int visibility = cardView.getVisibility();
            FrameLayout frameLayout4 = this.W;
            if (visibility == 4) {
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(8);
                    return;
                } else {
                    um1.w("expandedPanelCardContainer");
                    throw null;
                }
            }
            if (frameLayout4 == null) {
                um1.w("expandedPanelCardContainer");
                throw null;
            }
            g24.a(frameLayout4, vnVar);
            CardView cardView2 = this.a0;
            if (cardView2 != null) {
                cardView2.setVisibility(4);
                return;
            } else {
                um1.w("expandedPanelCard");
                throw null;
            }
        }
        this.e0 = false;
        vnVar.K(new ho2(z3, this, i2));
        FrameLayout frameLayout5 = this.W;
        if (!z2) {
            if (frameLayout5 == null) {
                um1.w("expandedPanelCardContainer");
                throw null;
            }
            frameLayout5.setVisibility(0);
            CardView cardView3 = this.a0;
            if (cardView3 != null) {
                cardView3.setVisibility(0);
                return;
            } else {
                um1.w("expandedPanelCard");
                throw null;
            }
        }
        if (frameLayout5 == null) {
            um1.w("expandedPanelCardContainer");
            throw null;
        }
        if (frameLayout5.getVisibility() == 0) {
            CardView cardView4 = this.a0;
            if (cardView4 != null) {
                cardView4.setVisibility(0);
                return;
            } else {
                um1.w("expandedPanelCard");
                throw null;
            }
        }
        FrameLayout frameLayout6 = this.W;
        if (frameLayout6 == null) {
            um1.w("expandedPanelCardContainer");
            throw null;
        }
        g24.a(frameLayout6, vnVar);
        long j = (long) (250.0f * this.d0);
        Handler handler = new Handler();
        fo2 fo2Var = new fo2(this, i2);
        Context context = getContext();
        context.getClass();
        float f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            if (!a74.g) {
                a74.g = true;
                try {
                    ValueAnimator.class.getMethod("setDurationScale", Float.TYPE).invoke(null, Float.valueOf(0.5f));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            f = 0.5f;
        }
        long j2 = (long) ((1.0f / f) * j);
        if (j2 > 0 || j < 0) {
            j = j2 > 0 ? j2 : 0L;
        }
        handler.postDelayed(fo2Var, j);
        FrameLayout frameLayout7 = this.W;
        if (frameLayout7 == null) {
            um1.w("expandedPanelCardContainer");
            throw null;
        }
        frameLayout7.setVisibility(0);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        CardView cardView = this.a0;
        if (cardView != null) {
            cardView.setRadius(f);
        } else {
            um1.w("expandedPanelCard");
            throw null;
        }
    }

    public final void setCustomShortcut(int i) {
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_one_ui_panel_shortcut);
        string.getClass();
        customShortcutView.a(i, style, string);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
        CardView cardView = this.a0;
        if (cardView == null) {
            um1.w("expandedPanelCard");
            throw null;
        }
        t83.D(cardView, i, getPanelElevation());
        int i2 = x60.c(i) > 0.4d ? -16777216 : -1;
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.7f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.7f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
        TextView textView = this.b0;
        if (textView == null) {
            um1.w("panelTitle");
            throw null;
        }
        textView.setTextColor(iArgb);
        CustomShortcutView customShortcutView = this.c0;
        if (customShortcutView != null) {
            customShortcutView.setImageTintList(ColorStateList.valueOf(iArgb));
        } else {
            um1.w("customShortcut");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        if (!(Build.VERSION.SDK_INT >= 26)) {
            MyLinearLayout myLinearLayout = this.V;
            if (sn2Var == sn2.a) {
                if (myLinearLayout == null) {
                    um1.w("containerArea");
                    throw null;
                }
                myLinearLayout.getLayoutTransition().enableTransitionType(1);
            } else {
                if (myLinearLayout == null) {
                    um1.w("containerArea");
                    throw null;
                }
                myLinearLayout.getLayoutTransition().disableTransitionType(1);
            }
        }
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 0) {
            MyLinearLayout myLinearLayout2 = this.V;
            if (myLinearLayout2 == null) {
                um1.w("containerArea");
                throw null;
            }
            View childAt = myLinearLayout2.getChildAt(0);
            FrameLayout frameLayout = this.W;
            if (frameLayout == null) {
                um1.w("expandedPanelCardContainer");
                throw null;
            }
            if (!um1.d(childAt, frameLayout)) {
                MyLinearLayout myLinearLayout3 = this.V;
                if (myLinearLayout3 == null) {
                    um1.w("containerArea");
                    throw null;
                }
                FrameLayout frameLayout2 = this.U;
                if (frameLayout2 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                myLinearLayout3.removeView(frameLayout2);
                MyLinearLayout myLinearLayout4 = this.V;
                if (myLinearLayout4 == null) {
                    um1.w("containerArea");
                    throw null;
                }
                FrameLayout frameLayout3 = this.U;
                if (frameLayout3 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                myLinearLayout4.addView(frameLayout3);
            }
            MyLinearLayout myLinearLayout5 = this.V;
            if (myLinearLayout5 == null) {
                um1.w("containerArea");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = myLinearLayout5.getLayoutParams();
            layoutParams.getClass();
            ((LinearLayout.LayoutParams) layoutParams).gravity = 3;
        } else if (iOrdinal == 1) {
            MyLinearLayout myLinearLayout6 = this.V;
            if (myLinearLayout6 == null) {
                um1.w("containerArea");
                throw null;
            }
            View childAt2 = myLinearLayout6.getChildAt(1);
            FrameLayout frameLayout4 = this.W;
            if (frameLayout4 == null) {
                um1.w("expandedPanelCardContainer");
                throw null;
            }
            if (!um1.d(childAt2, frameLayout4)) {
                MyLinearLayout myLinearLayout7 = this.V;
                if (myLinearLayout7 == null) {
                    um1.w("containerArea");
                    throw null;
                }
                FrameLayout frameLayout5 = this.U;
                if (frameLayout5 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                myLinearLayout7.removeView(frameLayout5);
                MyLinearLayout myLinearLayout8 = this.V;
                if (myLinearLayout8 == null) {
                    um1.w("containerArea");
                    throw null;
                }
                FrameLayout frameLayout6 = this.U;
                if (frameLayout6 == null) {
                    um1.w("mainSliderArea");
                    throw null;
                }
                myLinearLayout8.addView(frameLayout6, 0);
            }
            MyLinearLayout myLinearLayout9 = this.V;
            if (myLinearLayout9 == null) {
                um1.w("containerArea");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = myLinearLayout9.getLayoutParams();
            layoutParams2.getClass();
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 5;
        }
        Q();
    }

    @Override // defpackage.vo2
    public void setSliderLengthDp(int i) {
        super.setSliderLengthDp(i);
        R();
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setSpacingPx(int i) {
        super.setSpacingPx(i);
        Q();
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
        getLayoutTransition().disableTransitionType(4);
    }

    @Override // defpackage.vo2
    public final void y() {
        getLayoutTransition().enableTransitionType(4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOneUi(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOneUi(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelOneUi(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
