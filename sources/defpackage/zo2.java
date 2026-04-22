package defpackage;

import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo2 implements bi1 {
    public final MyAccessibilityService a;
    public final eo2 b;
    public long c;
    public wk3 d;
    public final WindowManager e;
    public tn2 f;
    public tn2 g;
    public PanelOneUi3 h;
    public PanelOneUi3Expanded i;
    public final FrameLayout j;
    public final FrameLayout k;
    public yo2 l;

    public zo2(MyAccessibilityService myAccessibilityService, eo2 eo2Var) {
        this.a = myAccessibilityService;
        this.b = eo2Var;
        this.e = eo2Var.c;
        tn2 tn2Var = tn2.a;
        this.f = tn2Var;
        this.g = tn2Var;
        this.l = yo2.a;
        this.j = g(myAccessibilityService, eo2Var, new s42(9, this));
        this.k = g(myAccessibilityService, eo2Var, new io2(2, this));
    }

    @Override // defpackage.bi1
    public final long a() {
        return this.c;
    }

    @Override // defpackage.bi1
    public final boolean b() {
        tn2 tn2Var;
        int iOrdinal = this.l.ordinal();
        if (iOrdinal == 0) {
            tn2Var = this.f;
        } else {
            if (iOrdinal != 1) {
                ki4.a();
                return false;
            }
            tn2Var = this.g;
        }
        return tn2Var == tn2.b || tn2Var == tn2.c;
    }

    @Override // defpackage.bi1
    public final vo2 c() {
        int iOrdinal = this.l.ordinal();
        if (iOrdinal == 0) {
            return this.h;
        }
        if (iOrdinal == 1) {
            return this.i;
        }
        ki4.a();
        return null;
    }

    @Override // defpackage.bi1
    public final void d(ut3 ut3Var) {
        PanelOneUi3 panelOneUi3 = this.h;
        WindowManager windowManager = this.e;
        FrameLayout frameLayout = this.j;
        if (panelOneUi3 != null) {
            panelOneUi3.d();
            frameLayout.removeAllViews();
            vk5.A(frameLayout, windowManager);
        }
        PanelOneUi3Expanded panelOneUi3Expanded = this.i;
        FrameLayout frameLayout2 = this.k;
        if (panelOneUi3Expanded != null) {
            panelOneUi3Expanded.d();
            frameLayout2.removeAllViews();
            vk5.A(frameLayout2, windowManager);
        }
        MyAccessibilityService myAccessibilityService = this.a;
        LinkedList linkedListU = n95.u(myAccessibilityService);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(myAccessibilityService);
        ut3 ut3Var2 = xt3.a;
        layoutInflaterFrom.getClass();
        this.h = (PanelOneUi3) xt3.F(ut3.D, layoutInflaterFrom);
        this.i = (PanelOneUi3Expanded) xt3.F(ut3.E, layoutInflaterFrom);
        PanelOneUi3 panelOneUi32 = this.h;
        panelOneUi32.getClass();
        wk3 wk3Var = this.d;
        if (wk3Var == null) {
            um1.w("customShortcutClickListener");
            throw null;
        }
        eo2 eo2Var = this.b;
        k(panelOneUi32, eo2Var, linkedListU, wk3Var);
        PanelOneUi3Expanded panelOneUi3Expanded2 = this.i;
        panelOneUi3Expanded2.getClass();
        wk3 wk3Var2 = this.d;
        if (wk3Var2 == null) {
            um1.w("customShortcutClickListener");
            throw null;
        }
        k(panelOneUi3Expanded2, eo2Var, linkedListU, wk3Var2);
        frameLayout.addView(this.h);
        frameLayout2.addView(this.i);
        PanelOneUi3Expanded panelOneUi3Expanded3 = this.i;
        panelOneUi3Expanded3.getClass();
        ViewGroup.LayoutParams layoutParams = panelOneUi3Expanded3.getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
    }

    @Override // defpackage.bi1
    public final void destroy() {
        PanelOneUi3 panelOneUi3 = this.h;
        panelOneUi3.getClass();
        panelOneUi3.d();
        PanelOneUi3Expanded panelOneUi3Expanded = this.i;
        panelOneUi3Expanded.getClass();
        panelOneUi3Expanded.d();
        FrameLayout frameLayout = this.j;
        WindowManager windowManager = this.e;
        vk5.A(frameLayout, windowManager);
        vk5.A(this.k, windowManager);
    }

    @Override // defpackage.bi1
    public final void e(q81 q81Var) {
        PanelOneUi3 panelOneUi3 = this.h;
        if (panelOneUi3 != null) {
            q81Var.invoke(panelOneUi3);
        }
        PanelOneUi3Expanded panelOneUi3Expanded = this.i;
        if (panelOneUi3Expanded != null) {
            q81Var.invoke(panelOneUi3Expanded);
        }
    }

    @Override // defpackage.bi1
    public final void f(tn2 tn2Var) {
        int iOrdinal = this.l.ordinal();
        if (iOrdinal == 0) {
            this.f = tn2Var;
        } else if (iOrdinal == 1) {
            this.g = tn2Var;
        } else {
            ki4.a();
        }
    }

    @Override // defpackage.bi1
    public final void h() {
        vo2 vo2Var;
        FrameLayout frameLayout;
        if (b()) {
            int iOrdinal = this.l.ordinal();
            if (iOrdinal == 0) {
                vo2Var = this.h;
                vo2Var.getClass();
                frameLayout = this.j;
            } else if (iOrdinal != 1) {
                ki4.a();
                return;
            } else {
                vo2Var = this.i;
                vo2Var.getClass();
                frameLayout = this.k;
            }
            vk5.E(frameLayout, vo2Var.getWindowParams(), this.e);
        }
    }

    @Override // defpackage.bi1
    public final void i(wk3 wk3Var) {
        wk3Var.getClass();
        this.d = wk3Var;
    }

    @Override // defpackage.bi1
    public final void j() {
        PanelOneUi3Expanded panelOneUi3Expanded = this.i;
        if (panelOneUi3Expanded != null) {
            panelOneUi3Expanded.setBlurEnabled(false);
        }
        MyAccessibilityService myAccessibilityService = this.a;
        SharedPreferences sharedPreferences = myAccessibilityService.getSharedPreferences(lv2.b(myAccessibilityService), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean(myAccessibilityService.getString(R.string.key_one_ui_3_blur_panel), false).apply();
    }

    @Override // defpackage.bi1
    public final void l(long j) {
        this.c = j;
    }

    @Override // defpackage.bi1
    public final FrameLayout m() {
        int iOrdinal = this.l.ordinal();
        if (iOrdinal == 0) {
            return this.j;
        }
        if (iOrdinal == 1) {
            return this.k;
        }
        ki4.a();
        return null;
    }

    @Override // defpackage.bi1
    public final tn2 n() {
        int iOrdinal = this.l.ordinal();
        if (iOrdinal == 0) {
            return this.f;
        }
        if (iOrdinal == 1) {
            return this.g;
        }
        ki4.a();
        return null;
    }

    public final void o(boolean z) {
        int iOrdinal = this.l.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                this.l = yo2.a;
                return;
            } else {
                ki4.a();
                return;
            }
        }
        eo2 eo2Var = this.b;
        eo2Var.e(null);
        this.l = yo2.b;
        if (z) {
            eo2Var.i();
        }
    }
}
