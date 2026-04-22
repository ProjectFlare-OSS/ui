package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.panels.extensions.ServiceTabLayout;
import com.tombayley.volumepanel.service.ui.panels.extensions.ServiceTabLayoutTab;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wo2 extends vo2 {
    public ServiceTabLayout P;
    public ji1 Q;
    public MyCardView R;
    public int S;
    public o44 T;
    public final LinkedHashMap U;

    public wo2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.S = -16777216;
        this.T = o44.a;
        this.U = new LinkedHashMap();
    }

    @Override // defpackage.vo2
    public final void C() {
        this.s.clear();
        k();
        this.T = getTypes().get(0);
        getKnob().setSliderListener(new vm2(4, this));
        ViewGroup viewGroup = getTabLayout().c;
        if (viewGroup == null) {
            um1.w("tabArea");
            throw null;
        }
        viewGroup.removeAllViews();
        for (o44 o44Var : getTypes()) {
            ServiceTabLayout tabLayout = getTabLayout();
            LayoutInflater layoutInflater = tabLayout.a;
            layoutInflater.getClass();
            View viewInflate = layoutInflater.inflate(R.layout.service_tab_layout_tab, (ViewGroup) null);
            viewInflate.getClass();
            ServiceTabLayoutTab serviceTabLayoutTab = (ServiceTabLayoutTab) viewInflate;
            ViewGroup viewGroup2 = tabLayout.c;
            if (viewGroup2 == null) {
                um1.w("tabArea");
                throw null;
            }
            viewGroup2.addView(serviceTabLayoutTab);
            ViewGroup viewGroup3 = tabLayout.c;
            if (viewGroup3 == null) {
                um1.w("tabArea");
                throw null;
            }
            if (viewGroup3.getChildCount() == 1) {
                tabLayout.d = serviceTabLayoutTab;
            }
            serviceTabLayoutTab.setOnClickListener(new o4(16, tabLayout, serviceTabLayoutTab));
            tabLayout.setPrimaryColor(tabLayout.e);
            tabLayout.setSecondaryColor(tabLayout.f);
            ut3 ut3Var = xt3.a;
            serviceTabLayoutTab.setIcon(xt3.k(getStyle(), o44Var, 100));
        }
        getPanelShortcuts().setMaxSpanCount(4);
    }

    @Override // defpackage.vo2
    public final void D() {
        getPanelCard().setTouchListener(getInterceptTouchListener());
    }

    public final void H(int i, o44 o44Var, int i2, boolean z) {
        ut3 ut3Var = xt3.a;
        int iK = xt3.k(getStyle(), o44Var, i2);
        if (j(iK, o44Var) || z) {
            ViewGroup viewGroup = getTabLayout().c;
            if (viewGroup == null) {
                um1.w("tabArea");
                throw null;
            }
            ServiceTabLayoutTab serviceTabLayoutTab = (ServiceTabLayoutTab) viewGroup.getChildAt(i);
            if (serviceTabLayoutTab != null) {
                serviceTabLayoutTab.setIcon(iK);
            }
            getKnob().setIcon(iK);
        }
    }

    public final ji1 getKnob() {
        ji1 ji1Var = this.Q;
        if (ji1Var != null) {
            return ji1Var;
        }
        um1.w("knob");
        throw null;
    }

    public final MyCardView getPanelCard() {
        MyCardView myCardView = this.R;
        if (myCardView != null) {
            return myCardView;
        }
        um1.w("panelCard");
        throw null;
    }

    @Override // defpackage.vo2
    public int getShortcutSize() {
        Context context = getContext();
        return nm4.f(context, 46, context);
    }

    public final ServiceTabLayout getTabLayout() {
        ServiceTabLayout serviceTabLayout = this.P;
        if (serviceTabLayout != null) {
            return serviceTabLayout;
        }
        um1.w("tabLayout");
        throw null;
    }

    @Override // defpackage.vo2
    public int getVisiblePanelHeight() {
        return getPanelCard().getHeight();
    }

    @Override // defpackage.vo2
    public int getVisiblePanelWidth() {
        return getPanelCard().getWidth();
    }

    @Override // defpackage.vo2
    public final void l(tn2 tn2Var) {
        if (tn2Var == tn2.a) {
            this.T = getTypes().get(0);
            getTabLayout().setSelectedTab(0);
        }
    }

    @Override // defpackage.vo2
    public final void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        int i3 = (int) ((i / i2) * 100.0f);
        this.U.put(o44Var, Integer.valueOf(i3));
        if (o44Var != this.T) {
            return;
        }
        H(getTypes().indexOf(o44Var), o44Var, i3, false);
        if (getKnob().getSliderProgress() < 0.0f || ((int) Math.ceil((r7 * r6) / 100.0f)) != i) {
            getKnob().setSliderProgressSilent(i3);
        }
    }

    @Override // defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        if (getTypes().size() > 0) {
            this.T = getTypes().get(0);
        }
        KeyEvent.Callback callbackFindViewById = findViewById(R.id.knob);
        callbackFindViewById.getClass();
        setKnob((ji1) callbackFindViewById);
        View viewFindViewById = findViewById(R.id.tabs);
        viewFindViewById.getClass();
        setTabLayout((ServiceTabLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.panel_card);
        viewFindViewById2.getClass();
        setPanelCard((MyCardView) viewFindViewById2);
        getTabLayout().setTabClickListener(new io2(1, this));
        super.onFinishInflate();
    }

    @Override // defpackage.vo2
    public final void q(boolean z) {
        getPanelShortcuts().w0(false);
    }

    @Override // defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        getKnob().setAccentColorData(v50Var);
        this.S = v50Var.b;
        getPanelShortcuts().setItemIconColor(this.S);
        getTabLayout().setPrimaryColor(this.S);
    }

    @Override // defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        getPanelCard().setRadius(f);
    }

    public final void setKnob(ji1 ji1Var) {
        ji1Var.getClass();
        this.Q = ji1Var;
    }

    @Override // defpackage.vo2
    public void setOtherPanelsSpacing(int i) {
    }

    @Override // defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        getPanelShortcuts().setItemBackgroundColor(i);
        t83.D(getPanelCard(), i, getPanelElevation());
        getTabLayout().setSecondaryColor(x60.c(i) > 0.2d ? x60.b(i, 0.25f, -16777216) : x60.b(i, 0.25f, -1));
        getKnob().setPanelBackgroundColor(i);
    }

    public final void setPanelCard(MyCardView myCardView) {
        myCardView.getClass();
        this.R = myCardView;
    }

    @Override // defpackage.vo2
    public void setPanelPositionSide(sn2 sn2Var) {
        sn2Var.getClass();
        super.setPanelPositionSide(sn2Var);
        int iOrdinal = sn2Var.ordinal();
        int i = 3;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                i = 5;
            } else if (iOrdinal == 2) {
                i = 48;
            } else if (iOrdinal == 3) {
                i = 80;
            } else {
                if (iOrdinal != 4) {
                    ki4.a();
                    return;
                }
                i = 17;
            }
        }
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
        ViewGroup.LayoutParams layoutParams2 = getPanelCard().getLayoutParams();
        layoutParams2.getClass();
        ((LinearLayout.LayoutParams) layoutParams2).gravity = i;
    }

    @Override // defpackage.vo2
    public void setSpacingPx(int i) {
        super.setSpacingPx(i);
    }

    public final void setTabLayout(ServiceTabLayout serviceTabLayout) {
        serviceTabLayout.getClass();
        this.P = serviceTabLayout;
    }
}
