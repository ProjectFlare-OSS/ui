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
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWindows10;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.jo2;
import defpackage.k85;
import defpackage.lv2;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.sn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vv;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelWindows10 extends dp2 {
    public static final /* synthetic */ int c0 = 0;
    public final ut3 T;
    public MyCardView U;
    public CardView V;
    public FrameLayout W;
    public ArrowAnim a0;
    public CustomShortcutView b0;

    public /* synthetic */ PanelWindows10(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        A(this.a0);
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_windows_10, (ViewGroup) null);
            viewInflate.getClass();
            WrapperWindows10 wrapperWindows10 = (WrapperWindows10) viewInflate;
            wrapperWindows10.setType(o44Var);
            wrapperWindows10.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                FrameLayout frameLayout = this.W;
                if (frameLayout == null) {
                    um1.w("toolsArea");
                    throw null;
                }
                frameLayout.setVisibility(0);
                ArrowAnim arrowAnim = this.a0;
                if (arrowAnim != null) {
                    arrowAnim.setOnClickListener(new vv(23, this));
                }
            }
            getWrappers().add(wrapperWindows10);
            wrapperWindows10.setSliderListener(new jo2(this, o44Var, wrapperWindows10, 7));
            getSliderArea().addView(wrapperWindows10);
            i = i2;
        }
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView.setShortcutClickListener(getCustomShortcutClickListener());
        P();
        B(false);
        k();
        super.C();
        post(new f62(18, this));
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
        P();
    }

    public final void P() {
        ViewGroup.LayoutParams layoutParams;
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
        ArrowAnim arrowAnim = this.a0;
        if (arrowAnim != null && (layoutParams = arrowAnim.getLayoutParams()) != null) {
            layoutParams.width = get_wrapperThickness();
        }
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView.getLayoutParams().width = get_wrapperThickness();
        ArrowAnim arrowAnim2 = this.a0;
        if (arrowAnim2 != null) {
            arrowAnim2.requestLayout();
        }
        CustomShortcutView customShortcutView2 = this.b0;
        if (customShortcutView2 == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView2.requestLayout();
    }

    @Override // defpackage.vo2
    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        CustomShortcutView customShortcutView = this.b0;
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
        this.a0 = (ArrowAnim) findViewById(R.id.expand_btn);
        View viewFindViewById = findViewById(R.id.custom_shortcut);
        viewFindViewById.getClass();
        this.b0 = (CustomShortcutView) viewFindViewById;
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        setCustomShortcut(sharedPreferences.getInt(context.getString(R.string.key_windows_10_panel_shortcut), context.getResources().getInteger(R.integer.default_windows_10_panel_shortcut)));
        View viewFindViewById2 = findViewById(R.id.panel_card);
        viewFindViewById2.getClass();
        this.U = (MyCardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.sliders_card);
        viewFindViewById3.getClass();
        this.V = (CardView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tools_area);
        viewFindViewById4.getClass();
        this.W = (FrameLayout) viewFindViewById4;
        LayoutTransition layoutTransition = getSliderArea().getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            um1.w("toolsArea");
            throw null;
        }
        LayoutTransition layoutTransition2 = frameLayout.getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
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
        String string = getContext().getString(R.string.key_windows_10_panel_shortcut);
        string.getClass();
        customShortcutView.a(i, style, string);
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
        ArrowAnim arrowAnim = this.a0;
        if (arrowAnim != null) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iQ);
            colorStateListValueOf.getClass();
            arrowAnim.setArrowColor(colorStateListValueOf);
        }
        CustomShortcutView customShortcutView = this.b0;
        if (customShortcutView == null) {
            um1.w("customShortcut");
            throw null;
        }
        customShortcutView.setImageTintList(ColorStateList.valueOf(iQ));
        getPanelShortcuts().setItemIconColor(iQ);
        Iterator<T> it = getWrappers().iterator();
        while (it.hasNext()) {
            ((mi1) it.next()).setPanelBackgroundColor(i);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 0) {
            ArrowAnim arrowAnim = this.a0;
            ViewGroup.LayoutParams layoutParams = arrowAnim != null ? arrowAnim.getLayoutParams() : null;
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
            ArrowAnim arrowAnim2 = this.a0;
            ViewGroup.LayoutParams layoutParams3 = arrowAnim2 != null ? arrowAnim2.getLayoutParams() : null;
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
        P();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelWindows10(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelWindows10(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelWindows10(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
