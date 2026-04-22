package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.gson.a;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ws3 extends ta4 {
    public final jc4 b;
    public final aw3 c;
    public final aw3 d;
    public final yl3 e;
    public final yl3 f;
    public final yl3 g;
    public final yl3 h;
    public co0 i;
    public co0 j;
    public s42 k;
    public final s73 l;
    public ub1 m;
    public long n;
    public q73 o;
    public jo2 p;
    public boolean q;
    public boolean r;
    public int s;
    public ji0 t;
    public Map u;

    public ws3(jc4 jc4Var) {
        jc4Var.getClass();
        this.b = jc4Var;
        this.c = new aw3(new r5(17));
        this.d = new aw3(new r5(18));
        this.e = new yl3(1);
        this.f = new yl3("ca-app-pub-3982333830511491/5983026328");
        this.g = new yl3("ca-app-pub-3982333830511491/9272083383");
        this.h = new yl3("ca-app-pub-3982333830511491/5791454636");
        this.l = (s73) y25.r().j();
        this.o = new q73(0);
        this.s = 1;
    }

    @Override // defpackage.ta4
    public final void b() {
        c();
    }

    public final void c() {
        this.e.f();
        this.f.f();
        this.g.f();
        this.h.f();
        co0 co0Var = this.i;
        if (co0Var == null) {
            um1.w("styleFeedApplyRewardedAdController");
            throw null;
        }
        ((Handler) co0Var.g).removeCallbacksAndMessages(null);
        co0Var.b = false;
        co0Var.h = null;
        co0 co0Var2 = this.j;
        if (co0Var2 == null) {
            um1.w("styleCreatorRewardedAdController");
            throw null;
        }
        ((Handler) co0Var2.g).removeCallbacksAndMessages(null);
        co0Var2.b = false;
        co0Var2.h = null;
    }

    public final ji0 d() {
        ji0 ji0Var = this.t;
        if (ji0Var != null) {
            return ji0Var;
        }
        um1.w("defaultStyle");
        throw null;
    }

    public final wb2 e() {
        return (wb2) this.d.getValue();
    }

    public final wb2 f() {
        return (wb2) this.c.getValue();
    }

    public final String g() {
        String str;
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) f().d();
        return (googleSignInAccount == null || (str = googleSignInAccount.g) == null) ? "" : str;
    }

    public final boolean h() {
        return this.b.b.a;
    }

    public final wb2 i() {
        return dk0.g(this.b.b());
    }

    public final void j(Context context) {
        String str;
        k();
        if (this.q) {
            return;
        }
        this.q = true;
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) f().d();
        if (googleSignInAccount == null || (str = googleSignInAccount.g) == null) {
            str = "";
        }
        vy<List<ys3>> vyVarA = this.l.a(this.o.c(), str, this.o.b(), (String[]) this.o.a().toArray(new String[0]), this.s);
        this.r = false;
        vyVarA.b(new ps3(3, this, context));
    }

    public final void k() {
        if (System.currentTimeMillis() - this.n > 60) {
            l();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws3.l():void");
    }

    public final void m(Context context) {
        String strI = new a().i(this.o);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putString("style_feed_sort_filter_settings", strI).apply();
    }

    public final void n(StyleCreatorActivity styleCreatorActivity, ns3 ns3Var) {
        cy5 cy5Var;
        ub1 ub1Var = this.m;
        if (ub1Var == null) {
            um1.w("googleSignInClient");
            throw null;
        }
        ey5 ey5VarF = ub1Var.f();
        h7 h7Var = new h7(19, this, ns3Var);
        ey5VarF.getClass();
        bg5 bg5Var = new bg5(ix3.a, h7Var);
        ey5VarF.b.e(bg5Var);
        zv1 zv1VarB = uv1.b(styleCreatorActivity);
        synchronized (zv1VarB) {
            try {
                cy5Var = (cy5) zv1VarB.e(cy5.class, "TaskOnStopCallback");
                if (cy5Var == null) {
                    cy5Var = new cy5(zv1VarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = cy5Var.b;
        synchronized (arrayList) {
            arrayList.add(new WeakReference(bg5Var));
        }
        ey5VarF.r();
    }
}
