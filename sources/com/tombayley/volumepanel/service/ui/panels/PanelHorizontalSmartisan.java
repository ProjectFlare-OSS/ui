package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.switchbutton.SwitchButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalSmartisan;
import defpackage.ei4;
import defpackage.h7;
import defpackage.k85;
import defpackage.l92;
import defpackage.mi1;
import defpackage.nm2;
import defpackage.o44;
import defpackage.pl0;
import defpackage.rv3;
import defpackage.sn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.vv;
import defpackage.x60;
import defpackage.zm2;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelHorizontalSmartisan extends zm2 {
    public static final /* synthetic */ int k0 = 0;
    public final ut3 a0;
    public AppCompatTextView b0;
    public SwitchButton c0;
    public ViewGroup d0;
    public View e0;
    public final l92 f0;
    public boolean g0;
    public final Handler h0;
    public final nm2 i0;
    public final h7 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalSmartisan(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a0 = ut3.w;
        l92 l92Var = l92.d;
        this.f0 = l92Var;
        this.h0 = new Handler(Looper.getMainLooper());
        nm2 nm2Var = new nm2(1, this);
        this.i0 = nm2Var;
        this.j0 = new h7(15, this, context);
        if (l92Var != null) {
            l92Var.h(nm2Var, false);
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_horizontal_smartisan, (ViewGroup) null);
            viewInflate.getClass();
            WrapperHorizontalSmartisan wrapperHorizontalSmartisan = (WrapperHorizontalSmartisan) viewInflate;
            wrapperHorizontalSmartisan.setType(o44Var);
            wrapperHorizontalSmartisan.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                ArrowAnim expandBtn = getExpandBtn();
                expandBtn.getClass();
                expandBtn.setVisibility(0);
                ArrowAnim expandBtn2 = getExpandBtn();
                expandBtn2.getClass();
                expandBtn2.setOnClickListener(new vv(17, this));
            }
            getWrappers().add(wrapperHorizontalSmartisan);
            wrapperHorizontalSmartisan.setSliderListener(new l92(this, o44Var, wrapperHorizontalSmartisan));
            getSliderArea().addView(wrapperHorizontalSmartisan);
            i = i2;
        }
        R();
        B(false);
        k();
        super.C();
    }

    @Override // defpackage.dp2
    public final void O(mi1 mi1Var, int i, o44 o44Var) {
        o44Var.getClass();
    }

    @Override // defpackage.zm2
    public final void P() {
    }

    public final void S(View view, int i) {
        ViewGroup panelCardContent = getPanelCardContent();
        panelCardContent.getClass();
        if (panelCardContent.indexOfChild(view) != i) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup panelCardContent2 = getPanelCardContent();
            panelCardContent2.getClass();
            panelCardContent2.removeView(view);
            ViewGroup panelCardContent3 = getPanelCardContent();
            panelCardContent3.getClass();
            panelCardContent3.addView(view, i, layoutParams);
        }
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        this.h0.removeCallbacksAndMessages(null);
        l92 l92Var = this.f0;
        if (l92Var != null) {
            nm2 nm2Var = this.i0;
            nm2Var.getClass();
            ((CopyOnWriteArrayList) l92Var.b).remove(nm2Var);
        }
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.a0;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.mute_text);
        viewFindViewById.getClass();
        this.b0 = (AppCompatTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.mute_switch);
        viewFindViewById2.getClass();
        this.c0 = (SwitchButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.header);
        viewFindViewById3.getClass();
        this.d0 = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.divider);
        viewFindViewById4.getClass();
        this.e0 = viewFindViewById4;
        LayoutTransition layoutTransition = getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
        LayoutTransition layoutTransition2 = getPanelCard().getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
        LayoutTransition layoutTransition3 = getSliderArea().getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        SwitchButton switchButton = this.c0;
        if (switchButton == null) {
            um1.w("muteSwitch");
            throw null;
        }
        boolean z = false;
        l92 l92Var = this.f0;
        if (l92Var != null && ((AudioManager) l92Var.c).getRingerMode() == 0) {
            z = true;
        }
        switchButton.setChecked(z);
        SwitchButton switchButton2 = this.c0;
        if (switchButton2 != null) {
            switchButton2.setOnCheckedChangeListener(this.j0);
        } else {
            um1.w("muteSwitch");
            throw null;
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        SwitchButton switchButton = this.c0;
        if (switchButton == null) {
            um1.w("muteSwitch");
            throw null;
        }
        switchButton.o = v50Var.b;
        if (switchButton != null) {
            switchButton.invalidate();
        } else {
            um1.w("muteSwitch");
            throw null;
        }
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        AppCompatTextView appCompatTextView = this.b0;
        if (appCompatTextView == null) {
            um1.w("muteTextView");
            throw null;
        }
        appCompatTextView.setTextColor(k85.q(k85.l(i), 0.74f));
        SwitchButton switchButton = this.c0;
        if (switchButton == null) {
            um1.w("muteSwitch");
            throw null;
        }
        switchButton.s = i;
        switchButton.t = i;
        switchButton.m = x60.b(i, 0.3f, -16777216);
        SwitchButton switchButton2 = this.c0;
        if (switchButton2 == null) {
            um1.w("muteSwitch");
            throw null;
        }
        switchButton2.l = k85.F(i, 0.2f);
        SwitchButton switchButton3 = this.c0;
        if (switchButton3 == null) {
            um1.w("muteSwitch");
            throw null;
        }
        switchButton3.k = i;
        boolean z = switchButton3.E;
        rv3 rv3Var = switchButton3.y;
        if (z) {
            switchButton3.setCheckedViewState(rv3Var);
        } else {
            switchButton3.setUncheckViewState(rv3Var);
        }
        SwitchButton switchButton4 = this.c0;
        if (switchButton4 != null) {
            switchButton4.invalidate();
        } else {
            um1.w("muteSwitch");
            throw null;
        }
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 2) {
            ViewGroup viewGroup = this.d0;
            if (viewGroup == null) {
                um1.w("header");
                throw null;
            }
            S(viewGroup, 0);
            View view = this.e0;
            if (view != null) {
                S(view, 1);
                return;
            } else {
                um1.w("divider");
                throw null;
            }
        }
        if (iOrdinal != 3) {
            return;
        }
        ViewGroup viewGroup2 = this.d0;
        if (viewGroup2 == null) {
            um1.w("header");
            throw null;
        }
        S(viewGroup2, 2);
        View view2 = this.e0;
        if (view2 != null) {
            S(view2, 1);
        } else {
            um1.w("divider");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalSmartisan(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalSmartisan(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelHorizontalSmartisan(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
