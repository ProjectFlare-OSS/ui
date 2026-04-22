package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOxygenOs;
import defpackage.as4;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.jo2;
import defpackage.k85;
import defpackage.ko2;
import defpackage.lv2;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.q4;
import defpackage.sn2;
import defpackage.so1;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.x60;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelOxygenOs extends dp2 {
    public static final /* synthetic */ int f0 = 0;
    public final ut3 T;
    public MyCardView U;
    public CardView V;
    public FrameLayout W;
    public AppCompatImageView a0;
    public CustomShortcutView b0;
    public CardView c0;
    public CustomShortcutView d0;
    public TextView e0;

    public /* synthetic */ PanelOxygenOs(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static void P(AppCompatImageView appCompatImageView, int i, boolean z) {
        if (z) {
            appCompatImageView.animate().setDuration(150L).scaleX(0.7f).scaleY(0.7f).alpha(0.0f).withEndAction(new so1(i, 4, appCompatImageView));
        } else {
            appCompatImageView.setImageResource(i);
        }
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        if (this.e && getPanelPosition() == sn2.a) {
            AppCompatImageView appCompatImageView = this.a0;
            if (appCompatImageView == null) {
                um1.w("expandBtn");
                throw null;
            }
            P(appCompatImageView, R.drawable.oxygenos_arrow_left, z);
        } else if (this.e && getPanelPosition() == sn2.b) {
            AppCompatImageView appCompatImageView2 = this.a0;
            if (appCompatImageView2 == null) {
                um1.w("expandBtn");
                throw null;
            }
            P(appCompatImageView2, R.drawable.oxygenos_arrow_right, z);
        } else {
            AppCompatImageView appCompatImageView3 = this.a0;
            if (appCompatImageView3 == null) {
                um1.w("expandBtn");
                throw null;
            }
            P(appCompatImageView3, R.drawable.oxygenos_volume_setting_expand, z);
        }
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView != null) {
            customShortcutView.setVisibility((!this.e || getWrappers().size() <= 0) ? 8 : 0);
        } else {
            um1.w("customShortcut");
            throw null;
        }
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_oxygen_os, (ViewGroup) null);
            viewInflate.getClass();
            WrapperOxygenOs wrapperOxygenOs = (WrapperOxygenOs) viewInflate;
            wrapperOxygenOs.setType(o44Var);
            wrapperOxygenOs.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                FrameLayout frameLayout = this.W;
                if (frameLayout == null) {
                    um1.w("toolsArea");
                    throw null;
                }
                frameLayout.setVisibility(0);
                AppCompatImageView appCompatImageView = this.a0;
                if (appCompatImageView == null) {
                    um1.w("expandBtn");
                    throw null;
                }
                appCompatImageView.setOnClickListener(new ko2(this, 1));
            }
            getWrappers().add(wrapperOxygenOs);
            wrapperOxygenOs.setSliderListener(new jo2(this, o44Var, wrapperOxygenOs, 1));
            getSliderArea().addView(wrapperOxygenOs);
            i = i2;
        }
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView.setShortcutClickListener(getCustomShortcutClickListener());
        CustomShortcutView customShortcutView2 = this.d0;
        if (customShortcutView2 == null) {
            um1.w("customShortcutTop");
            throw null;
        }
        customShortcutView2.setShortcutClickListener(getCustomShortcutClickListener());
        Q();
        B(false);
        k();
        super.C();
        post(new f62(13, this));
    }

    @Override // defpackage.vo2
    public final void D() {
        MyCardView myCardView = this.U;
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

    public final void Q() {
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
        AppCompatImageView appCompatImageView = this.a0;
        if (appCompatImageView == null) {
            um1.w("expandBtn");
            throw null;
        }
        appCompatImageView.getLayoutParams().width = get_wrapperThickness();
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView.getLayoutParams().width = get_wrapperThickness();
        TextView textView = this.e0;
        if (textView == null) {
            um1.w("topShortcutText");
            throw null;
        }
        textView.getLayoutParams().width = get_wrapperThickness();
        AppCompatImageView appCompatImageView2 = this.a0;
        if (appCompatImageView2 == null) {
            um1.w("expandBtn");
            throw null;
        }
        appCompatImageView2.requestLayout();
        CustomShortcutView customShortcutView2 = this.b0;
        if (customShortcutView2 == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView2.requestLayout();
        TextView textView2 = this.e0;
        if (textView2 == null) {
            um1.w("topShortcutText");
            throw null;
        }
        textView2.requestLayout();
    }

    @Override // defpackage.vo2
    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        CustomShortcutView customShortcutView2 = this.d0;
        if (customShortcutView2 != null) {
            return ei4.e(customShortcutView, customShortcutView2);
        }
        um1.w("customShortcutTop");
        throw null;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.T;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            return myCardView.getHeight();
        }
        um1.w("panelCard");
        throw null;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            return myCardView.getWidth();
        }
        um1.w("panelCard");
        throw null;
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.expand_btn);
        viewFindViewById.getClass();
        this.a0 = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.top_shortcut_card);
        viewFindViewById2.getClass();
        CardView cardView = (CardView) viewFindViewById2;
        this.c0 = cardView;
        cardView.setOnClickListener(new ko2(this, 0));
        View viewFindViewById3 = findViewById(R.id.top_shortcut_text);
        viewFindViewById3.getClass();
        this.e0 = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.top_shortcut_image);
        viewFindViewById4.getClass();
        this.d0 = (CustomShortcutView) viewFindViewById4;
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setCustomShortcutTop(sharedPreferences.getInt(context.getString(R.string.key_oxygen_os_panel_shortcut_top), context.getResources().getInteger(R.integer.default_oxygen_os_panel_shortcut_top)));
        View viewFindViewById5 = findViewById(R.id.custom_shortcut);
        viewFindViewById5.getClass();
        this.b0 = (CustomShortcutView) viewFindViewById5;
        Context context2 = getContext();
        context2.getClass();
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences(lv2.b(context2), 0);
        sharedPreferences2.getClass();
        setCustomShortcut(sharedPreferences2.getInt(context2.getString(R.string.key_oxygen_os_panel_shortcut), context2.getResources().getInteger(R.integer.default_oxygen_os_panel_shortcut)));
        View viewFindViewById6 = findViewById(R.id.panel_card);
        viewFindViewById6.getClass();
        this.U = (MyCardView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.sliders_card);
        viewFindViewById7.getClass();
        this.V = (CardView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tools_area);
        viewFindViewById8.getClass();
        this.W = (FrameLayout) viewFindViewById8;
        getSliderArea().getLayoutTransition().disableTransitionType(2);
        ((ViewGroup) findViewById(R.id.sliders_linear_layout)).getLayoutTransition().enableTransitionType(4);
        CardView cardView2 = this.c0;
        if (cardView2 == null) {
            um1.w("topShortcutCard");
            throw null;
        }
        cardView2.getLayoutTransition().enableTransitionType(4);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        LayoutTransition layoutTransition = myCardView.getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
        LayoutTransition layoutTransition2 = ((ViewGroup) findViewById(R.id.panel_card_content)).getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
        LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        CardView cardView3 = this.V;
        if (cardView3 == null) {
            um1.w("slidersCard");
            throw null;
        }
        LayoutTransition layoutTransition4 = cardView3.getLayoutTransition();
        layoutTransition4.getClass();
        t83.C(layoutTransition4);
        LayoutTransition layoutTransition5 = ((ViewGroup) findViewById(R.id.sliders_linear_layout)).getLayoutTransition();
        layoutTransition5.getClass();
        t83.C(layoutTransition5);
        CardView cardView4 = this.c0;
        if (cardView4 == null) {
            um1.w("topShortcutCard");
            throw null;
        }
        LayoutTransition layoutTransition6 = cardView4.getLayoutTransition();
        layoutTransition6.getClass();
        t83.C(layoutTransition6);
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            um1.w("toolsArea");
            throw null;
        }
        LayoutTransition layoutTransition7 = frameLayout.getLayoutTransition();
        layoutTransition7.getClass();
        t83.C(layoutTransition7);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        CustomShortcutView customShortcutView = this.d0;
        if (customShortcutView != null) {
            customShortcutView.setImageTintList(ColorStateList.valueOf(v50Var.b));
        } else {
            um1.w("customShortcutTop");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        myCardView.setRadius(f);
        CardView cardView = this.V;
        if (cardView != null) {
            cardView.setRadius(f);
        } else {
            um1.w("slidersCard");
            throw null;
        }
    }

    public final void setCustomShortcut(int i) {
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_oxygen_os_panel_shortcut);
        string.getClass();
        customShortcutView.a(i, style, string);
    }

    public final void setCustomShortcutTop(int i) {
        CustomShortcutView customShortcutView = this.d0;
        if (customShortcutView == null) {
            um1.w("customShortcutTop");
            throw null;
        }
        ut3 style = getStyle();
        String string = getContext().getString(R.string.key_oxygen_os_panel_shortcut_top);
        string.getClass();
        customShortcutView.a(i, style, string);
        int i2 = 0;
        ArrayList arrayListK = as4.k(ut3.f, false);
        int size = arrayListK.size();
        while (i2 < size) {
            Object obj = arrayListK.get(i2);
            i2++;
            q4 q4Var = (q4) obj;
            if (q4Var.a == i) {
                TextView textView = this.e0;
                if (textView != null) {
                    textView.setText(getContext().getString(q4Var.b));
                    return;
                } else {
                    um1.w("topShortcutText");
                    throw null;
                }
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i * 2;
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            um1.w("toolsArea");
            throw null;
        }
        if (frameLayout == null) {
            um1.w("toolsArea");
            throw null;
        }
        int paddingTop = frameLayout.getPaddingTop();
        FrameLayout frameLayout2 = this.W;
        if (frameLayout2 != null) {
            frameLayout.setPadding(i, paddingTop, i, frameLayout2.getPaddingBottom());
        } else {
            um1.w("toolsArea");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        t83.D(myCardView, k85.F(i, 0.05f), getPanelElevation());
        CardView cardView = this.V;
        if (cardView == null) {
            um1.w("slidersCard");
            throw null;
        }
        cardView.setCardBackgroundColor(i);
        int iQ = k85.q(k85.l(i), 0.7f);
        AppCompatImageView appCompatImageView = this.a0;
        if (appCompatImageView == null) {
            um1.w("expandBtn");
            throw null;
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(iQ));
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView.setImageTintList(ColorStateList.valueOf(iQ));
        getPanelShortcuts().setItemIconColor(iQ);
        Iterator<T> it = getWrappers().iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setPanelBackgroundColor(iQ);
        }
        CardView cardView2 = this.c0;
        if (cardView2 == null) {
            um1.w("topShortcutCard");
            throw null;
        }
        cardView2.setCardBackgroundColor(x60.c(i) > 0.2d ? x60.b(i, 0.1f, -16777216) : x60.b(i, 0.1f, -1));
        TextView textView = this.e0;
        if (textView != null) {
            textView.setTextColor(x60.c(i) > 0.2d ? x60.b(i, 0.3f, -16777216) : x60.b(i, 0.3f, -1));
        } else {
            um1.w("topShortcutText");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 0) {
            AppCompatImageView appCompatImageView = this.a0;
            if (appCompatImageView == null) {
                um1.w("expandBtn");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            layoutParams.getClass();
            ((FrameLayout.LayoutParams) layoutParams).gravity = 3;
            CustomShortcutView customShortcutView = this.b0;
            if (customShortcutView == null) {
                um1.w("customShortcut");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = customShortcutView.getLayoutParams();
            layoutParams2.getClass();
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 5;
        } else if (iOrdinal == 1) {
            AppCompatImageView appCompatImageView2 = this.a0;
            if (appCompatImageView2 == null) {
                um1.w("expandBtn");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = appCompatImageView2.getLayoutParams();
            layoutParams3.getClass();
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 5;
            CustomShortcutView customShortcutView2 = this.b0;
            if (customShortcutView2 == null) {
                um1.w("customShortcut");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams4 = customShortcutView2.getLayoutParams();
            layoutParams4.getClass();
            ((FrameLayout.LayoutParams) layoutParams4).gravity = 3;
        }
        int iOrdinal2 = sn2Var.ordinal();
        int i = (iOrdinal2 == 0 || iOrdinal2 != 1) ? 3 : 5;
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams5 = myCardView.getLayoutParams();
        layoutParams5.getClass();
        ((LinearLayout.LayoutParams) layoutParams5).gravity = i;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        Q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOxygenOs(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelOxygenOs(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelOxygenOs(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
