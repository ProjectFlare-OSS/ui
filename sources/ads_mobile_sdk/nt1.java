package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import defpackage.mr4;
import defpackage.ow;
import defpackage.po4;
import defpackage.sp3;
import defpackage.y44;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nt1 implements po4 {
    public final Context a;
    public final String b;
    public final String c;
    public final ng d;
    public final Optional e;
    public final mr4 f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final mt1 i;

    public nt1(Context context, String str, String str2, ng ngVar, Optional optional, mr4 mr4Var) {
        context.getClass();
        str.getClass();
        str2.getClass();
        ngVar.getClass();
        optional.getClass();
        mr4Var.getClass();
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = ngVar;
        this.e = optional;
        this.f = mr4Var;
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new mt1();
    }

    public final Object a(defpackage.ee0 ee0Var) throws Throwable {
        bs0 bs0Var = (bs0) ow.w(this.e);
        y44 y44Var = y44.a;
        if (bs0Var == null) {
            return y44Var;
        }
        defpackage.fq1 fq1VarA = this.i.a(this.a, this.b, this.c, this.d);
        sp3 sp3Var = fp0.a;
        fp0.b("Calling: AFMA_updateActiveView(" + fq1VarA + ");", null);
        Object objB = bs0Var.b(fq1VarA, "AFMA_updateActiveView", ee0Var);
        return objB == defpackage.lf0.a ? objB : y44Var;
    }

    @Override // defpackage.po4
    public final Object b(f93 f93Var, defpackage.ee0 ee0Var) {
        Object objA;
        this.i.a = this.h.get() ? false : f93Var.b;
        mt1 mt1Var = this.i;
        this.f.getClass();
        mt1Var.d = SystemClock.elapsedRealtime();
        this.i.f = f93Var;
        return (this.g.get() && (objA = a(ee0Var)) == defpackage.lf0.a) ? objA : y44.a;
    }
}
