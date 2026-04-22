package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m25 extends p65 {
    public final ji5 a;
    public final do5 b;

    public m25(ji5 ji5Var) {
        n95.j(ji5Var);
        this.a = ji5Var;
        do5 do5Var = ji5Var.m;
        ji5.k(do5Var);
        this.b = do5Var;
    }

    @Override // defpackage.go5
    public final void a(String str, String str2, Bundle bundle) {
        do5 do5Var = this.b;
        ((ji5) do5Var.b).k.getClass();
        do5Var.u(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // defpackage.go5
    public final String b() {
        hp5 hp5Var = ((ji5) this.b.b).l;
        ji5.k(hp5Var);
        to5 to5Var = hp5Var.d;
        if (to5Var != null) {
            return to5Var.a;
        }
        return null;
    }

    @Override // defpackage.go5
    public final String c() {
        hp5 hp5Var = ((ji5) this.b.b).l;
        ji5.k(hp5Var);
        to5 to5Var = hp5Var.d;
        if (to5Var != null) {
            return to5Var.b;
        }
        return null;
    }

    @Override // defpackage.go5
    public final void d(Bundle bundle) {
        do5 do5Var = this.b;
        ((ji5) do5Var.b).k.getClass();
        do5Var.C(bundle, System.currentTimeMillis());
    }

    @Override // defpackage.go5
    public final void e(String str) {
        ji5 ji5Var = this.a;
        z85 z85Var = ji5Var.n;
        ji5.i(z85Var);
        ji5Var.k.getClass();
        z85Var.r(SystemClock.elapsedRealtime(), str);
    }

    @Override // defpackage.go5
    public final void f(String str) {
        ji5 ji5Var = this.a;
        z85 z85Var = ji5Var.n;
        ji5.i(z85Var);
        ji5Var.k.getClass();
        z85Var.q(SystemClock.elapsedRealtime(), str);
    }

    @Override // defpackage.go5
    public final long g() {
        iu5 iu5Var = this.a.i;
        ji5.j(iu5Var);
        return iu5Var.l0();
    }

    @Override // defpackage.go5
    public final void h(String str, String str2, Bundle bundle) {
        do5 do5Var = this.a.m;
        ji5.k(do5Var);
        do5Var.D(str, str2, bundle);
    }

    @Override // defpackage.go5
    public final List i(String str, String str2) {
        do5 do5Var = this.b;
        ji5 ji5Var = (ji5) do5Var.b;
        ci5 ci5Var = ji5Var.g;
        if5 if5Var = ji5Var.f;
        ji5.l(ci5Var);
        if (ci5Var.v()) {
            ji5.l(if5Var);
            if5Var.g.b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (p14.c()) {
            ji5.l(if5Var);
            if5Var.g.b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        ci5 ci5Var2 = ji5Var.g;
        ji5.l(ci5Var2);
        ci5Var2.z(atomicReference, 5000L, "get conditional user properties", new g00(do5Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return iu5.e0(list);
        }
        ji5.l(if5Var);
        if5Var.g.c(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // defpackage.go5
    public final int j(String str) {
        do5 do5Var = this.b;
        do5Var.getClass();
        n95.g(str);
        ((ji5) do5Var.b).getClass();
        return 25;
    }

    @Override // defpackage.go5
    public final String k() {
        return (String) this.b.h.get();
    }

    @Override // defpackage.go5
    public final String l() {
        return this.b.E();
    }

    @Override // defpackage.go5
    public final Map m(String str, String str2, boolean z) {
        do5 do5Var = this.b;
        ji5 ji5Var = (ji5) do5Var.b;
        ci5 ci5Var = ji5Var.g;
        if5 if5Var = ji5Var.f;
        ji5.l(ci5Var);
        if (ci5Var.v()) {
            ji5.l(if5Var);
            if5Var.g.b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (p14.c()) {
            ji5.l(if5Var);
            if5Var.g.b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        ci5 ci5Var2 = ji5Var.g;
        ji5.l(ci5Var2);
        ci5Var2.z(atomicReference, 5000L, "get user properties", new am5(do5Var, atomicReference, str, str2, z));
        List<bu5> list = (List) atomicReference.get();
        if (list == null) {
            ji5.l(if5Var);
            if5Var.g.c(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        xl xlVar = new xl(list.size());
        for (bu5 bu5Var : list) {
            Object objF = bu5Var.f();
            if (objF != null) {
                xlVar.put(bu5Var.g, objF);
            }
        }
        return xlVar;
    }
}
