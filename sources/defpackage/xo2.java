package defpackage;

import android.view.LayoutInflater;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xo2 implements bi1 {
    public final MyAccessibilityService a;
    public final eo2 b;
    public long c;
    public wk3 d;
    public final WindowManager e;
    public tn2 f = tn2.a;
    public vo2 g;
    public final FrameLayout h;

    public xo2(MyAccessibilityService myAccessibilityService, eo2 eo2Var) {
        this.a = myAccessibilityService;
        this.b = eo2Var;
        this.e = eo2Var.c;
        this.h = g(myAccessibilityService, eo2Var, new gj2(this));
    }

    @Override // defpackage.bi1
    public final long a() {
        return this.c;
    }

    @Override // defpackage.bi1
    public final boolean b() {
        tn2 tn2Var = this.f;
        return tn2Var == tn2.b || tn2Var == tn2.c;
    }

    @Override // defpackage.bi1
    public final vo2 c() {
        return this.g;
    }

    @Override // defpackage.bi1
    public final void d(ut3 ut3Var) throws Exception {
        vo2 vo2Var = this.g;
        FrameLayout frameLayout = this.h;
        if (vo2Var != null) {
            vo2Var.d();
            frameLayout.removeAllViews();
            vk5.A(frameLayout, this.e);
        }
        MyAccessibilityService myAccessibilityService = this.a;
        LinkedList linkedListU = n95.u(myAccessibilityService);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(myAccessibilityService);
        ut3 ut3Var2 = xt3.a;
        eo2 eo2Var = this.b;
        ut3 ut3VarF = eo2Var.f();
        layoutInflaterFrom.getClass();
        vo2 vo2VarF = xt3.F(ut3VarF, layoutInflaterFrom);
        this.g = vo2VarF;
        wk3 wk3Var = this.d;
        if (wk3Var == null) {
            um1.w("customShortcutClickListener");
            throw null;
        }
        k(vo2VarF, eo2Var, linkedListU, wk3Var);
        frameLayout.addView(this.g);
    }

    @Override // defpackage.bi1
    public final void destroy() {
        vo2 vo2Var = this.g;
        vo2Var.getClass();
        vo2Var.d();
        vk5.A(this.h, this.e);
    }

    @Override // defpackage.bi1
    public final void e(q81 q81Var) {
        vo2 vo2Var = this.g;
        if (vo2Var != null) {
            q81Var.invoke(vo2Var);
        }
    }

    @Override // defpackage.bi1
    public final void f(tn2 tn2Var) {
        this.f = tn2Var;
    }

    @Override // defpackage.bi1
    public final void h() {
        if (b()) {
            vo2 vo2Var = this.g;
            vo2Var.getClass();
            vk5.E(this.h, vo2Var.getWindowParams(), this.e);
        }
    }

    @Override // defpackage.bi1
    public final void i(wk3 wk3Var) {
        wk3Var.getClass();
        this.d = wk3Var;
    }

    @Override // defpackage.bi1
    public final void l(long j) {
        this.c = j;
    }

    @Override // defpackage.bi1
    public final FrameLayout m() {
        return this.h;
    }

    @Override // defpackage.bi1
    public final tn2 n() {
        return this.f;
    }
}
