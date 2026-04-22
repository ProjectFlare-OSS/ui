package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperVivo;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.ep2;
import defpackage.jo2;
import defpackage.ki4;
import defpackage.mi1;
import defpackage.o44;
import defpackage.pl0;
import defpackage.sn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vv;
import defpackage.x60;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelVivo extends dp2 {
    public static final /* synthetic */ int b0 = 0;
    public final ut3 T;
    public MyCardView U;
    public LinearLayout V;
    public ViewGroup W;
    public ArrowAnim a0;

    public /* synthetic */ PanelVivo(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
        ArrowAnim arrowAnim = this.a0;
        if (arrowAnim != null) {
            A(arrowAnim);
        } else {
            um1.w("expandBtn");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ViewGroup viewGroup = this.W;
        if (viewGroup == null) {
            um1.w("expandBtnArea");
            throw null;
        }
        viewGroup.setOnClickListener(new vv(22, this));
        int i = 0;
        int i2 = 0;
        for (Object obj : getTypes()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_vivo, (ViewGroup) null);
            viewInflate.getClass();
            WrapperVivo wrapperVivo = (WrapperVivo) viewInflate;
            wrapperVivo.setType(o44Var);
            wrapperVivo.setPanelActions(getPanelActions());
            getWrappers().add(wrapperVivo);
            wrapperVivo.setSliderListener(new jo2(this, o44Var, wrapperVivo, 5));
            getSliderArea().addView(wrapperVivo);
            i2 = i3;
        }
        P();
        B(false);
        k();
        super.C();
        post(new ep2(this, i));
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
        for (mi1 mi1Var : getWrappers()) {
            mi1Var.setWrapperWidth(get_wrapperThickness());
            mi1Var.setSliderHeight(getSliderLengthScaled());
        }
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

    @Override // defpackage.vo2
    public int getWidthForWrapperCardedPanels() {
        int size = getTypes().size();
        int itemSpacing = ((size + 2) * getItemSpacing() * 2) + (get_wrapperThickness() * size);
        ViewGroup viewGroup = this.W;
        if (viewGroup != null) {
            return viewGroup.getMeasuredWidth() + itemSpacing;
        }
        um1.w("expandBtnArea");
        throw null;
    }

    @Override // defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.expand_btn);
        viewFindViewById.getClass();
        this.a0 = (ArrowAnim) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.expand_btn_area);
        viewFindViewById2.getClass();
        this.W = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.panel_card);
        viewFindViewById3.getClass();
        this.U = (MyCardView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.panel_card_content);
        viewFindViewById4.getClass();
        this.V = (LinearLayout) viewFindViewById4;
        LayoutTransition layoutTransition = getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.enableTransitionType(4);
        }
        LinearLayout linearLayout = this.V;
        if (linearLayout == null) {
            um1.w("panelCardContent");
            throw null;
        }
        linearLayout.getLayoutTransition().enableTransitionType(4);
        LayoutTransition layoutTransition2 = getLayoutTransition();
        if (layoutTransition2 != null) {
            t83.C(layoutTransition2);
        }
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        LayoutTransition layoutTransition3 = myCardView.getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        LinearLayout linearLayout2 = this.V;
        if (linearLayout2 == null) {
            um1.w("panelCardContent");
            throw null;
        }
        LayoutTransition layoutTransition4 = linearLayout2.getLayoutTransition();
        layoutTransition4.getClass();
        t83.C(layoutTransition4);
        LayoutTransition layoutTransition5 = getSliderArea().getLayoutTransition();
        layoutTransition5.getClass();
        t83.C(layoutTransition5);
        post(new ep2(this, 1));
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        MyCardView myCardView = this.U;
        if (myCardView != null) {
            myCardView.setRadius(f);
        } else {
            um1.w("panelCard");
            throw null;
        }
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i * 2;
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
        t83.D(myCardView, i, getPanelElevation());
        int i2 = x60.c(i) > 0.4d ? -16777216 : -1;
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.7f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.7f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
        ArrowAnim arrowAnim = this.a0;
        if (arrowAnim == null) {
            um1.w("expandBtn");
            throw null;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArgb);
        colorStateListValueOf.getClass();
        arrowAnim.setArrowColor(colorStateListValueOf);
        getPanelShortcuts().setItemIconColor(iArgb);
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
        int i = 3;
        if (iOrdinal == 0) {
            LinearLayout linearLayout = this.V;
            if (linearLayout == null) {
                um1.w("panelCardContent");
                throw null;
            }
            ViewGroup viewGroup = this.W;
            if (viewGroup == null) {
                um1.w("expandBtnArea");
                throw null;
            }
            if (linearLayout.indexOfChild(viewGroup) != 1) {
                ViewGroup viewGroup2 = this.W;
                if (viewGroup2 == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                LinearLayout linearLayout2 = this.V;
                if (linearLayout2 == null) {
                    um1.w("panelCardContent");
                    throw null;
                }
                ViewGroup viewGroup3 = this.W;
                if (viewGroup3 == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                linearLayout2.removeView(viewGroup3);
                LinearLayout linearLayout3 = this.V;
                if (linearLayout3 == null) {
                    um1.w("panelCardContent");
                    throw null;
                }
                ViewGroup viewGroup4 = this.W;
                if (viewGroup4 == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                linearLayout3.addView(viewGroup4, 1, layoutParams);
            }
        } else if (iOrdinal == 1) {
            LinearLayout linearLayout4 = this.V;
            if (linearLayout4 == null) {
                um1.w("panelCardContent");
                throw null;
            }
            ViewGroup viewGroup5 = this.W;
            if (viewGroup5 == null) {
                um1.w("expandBtnArea");
                throw null;
            }
            if (linearLayout4.indexOfChild(viewGroup5) != 0) {
                ViewGroup viewGroup6 = this.W;
                if (viewGroup6 == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams2 = viewGroup6.getLayoutParams();
                LinearLayout linearLayout5 = this.V;
                if (linearLayout5 == null) {
                    um1.w("panelCardContent");
                    throw null;
                }
                ViewGroup viewGroup7 = this.W;
                if (viewGroup7 == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                linearLayout5.removeView(viewGroup7);
                LinearLayout linearLayout6 = this.V;
                if (linearLayout6 == null) {
                    um1.w("panelCardContent");
                    throw null;
                }
                ViewGroup viewGroup8 = this.W;
                if (viewGroup8 == null) {
                    um1.w("expandBtnArea");
                    throw null;
                }
                linearLayout6.addView(viewGroup8, 0, layoutParams2);
            }
        } else if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
            ki4.a();
            return;
        }
        int iOrdinal2 = sn2Var.ordinal();
        if (iOrdinal2 != 0 && iOrdinal2 == 1) {
            i = 5;
        }
        MyCardView myCardView = this.U;
        if (myCardView == null) {
            um1.w("panelCard");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams3 = myCardView.getLayoutParams();
        layoutParams3.getClass();
        ((LinearLayout.LayoutParams) layoutParams3).gravity = i;
    }

    @Override // defpackage.vo2
    public void setWrapperThicknessDp(int i) {
        super.setWrapperThicknessDp(i);
        P();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelVivo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelVivo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.T = ut3.v;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelVivo(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
