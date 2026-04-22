package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hp5 extends vd5 {
    public volatile to5 d;
    public volatile to5 e;
    public to5 f;
    public final ConcurrentHashMap g;
    public u95 h;
    public volatile boolean i;
    public volatile to5 j;
    public to5 k;
    public boolean l;
    public final Object m;

    public hp5(ji5 ji5Var) {
        super(ji5Var);
        this.m = new Object();
        this.g = new ConcurrentHashMap();
    }

    @Override // defpackage.vd5
    public final boolean s() {
        return false;
    }

    public final void t(to5 to5Var, boolean z, long j) {
        ji5 ji5Var = (ji5) this.b;
        z85 z85Var = ji5Var.n;
        ji5.i(z85Var);
        ji5Var.k.getClass();
        z85Var.s(SystemClock.elapsedRealtime());
        boolean z2 = to5Var != null && to5Var.d;
        cs5 cs5Var = ji5Var.h;
        ji5.k(cs5Var);
        if (!cs5Var.g.a(z2, z, j) || to5Var == null) {
            return;
        }
        to5Var.d = false;
    }

    public final to5 u(u95 u95Var) {
        n95.j(u95Var);
        Integer numValueOf = Integer.valueOf(u95Var.f);
        ConcurrentHashMap concurrentHashMap = this.g;
        to5 to5Var = (to5) concurrentHashMap.get(numValueOf);
        if (to5Var == null) {
            String strW = w(u95Var.g);
            iu5 iu5Var = ((ji5) this.b).i;
            ji5.j(iu5Var);
            to5 to5Var2 = new to5(null, strW, iu5Var.l0());
            concurrentHashMap.put(numValueOf, to5Var2);
            to5Var = to5Var2;
        }
        return this.j != null ? this.j : to5Var;
    }

    public final to5 v(boolean z) {
        q();
        p();
        to5 to5Var = this.f;
        return (z && to5Var == null) ? this.k : to5Var;
    }

    public final String w(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        ji5 ji5Var = (ji5) this.b;
        int length2 = str2.length();
        ji5Var.d.getClass();
        if (length2 <= 500) {
            return str2;
        }
        ji5Var.d.getClass();
        return str2.substring(0, 500);
    }

    public final void x(u95 u95Var, Bundle bundle) {
        Bundle bundle2;
        if (!((ji5) this.b).d.D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.g.put(Integer.valueOf(u95Var.f), new to5(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void y(String str, to5 to5Var, boolean z) {
        to5 to5Var2;
        to5 to5Var3 = this.d == null ? this.e : this.d;
        if (to5Var.b == null) {
            to5Var2 = new to5(to5Var.a, str != null ? w(str) : null, to5Var.c, to5Var.e, to5Var.f);
        } else {
            to5Var2 = to5Var;
        }
        this.e = this.d;
        this.d = to5Var2;
        ji5 ji5Var = (ji5) this.b;
        ji5Var.k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.y(new wo5(this, to5Var2, to5Var3, jElapsedRealtime, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(defpackage.to5 r18, defpackage.to5 r19, long r20, boolean r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp5.z(to5, to5, long, boolean, android.os.Bundle):void");
    }
}
