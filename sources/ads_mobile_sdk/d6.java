package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.e73;
import defpackage.g72;
import defpackage.n6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d6 {
    public String a;
    public qs b;
    public defpackage.fq1 c;
    public n6 d;
    public List e = Collections.synchronizedList(new ArrayList());
    public final Map f = Collections.synchronizedMap(new LinkedHashMap());

    public final void a(h1 h1Var, int i) {
        String str = h1Var.d;
        if (str.length() == 0) {
            return;
        }
        Map map = this.f;
        map.getClass();
        if (map.containsKey(str)) {
            return;
        }
        n6 n6Var = new n6(h1Var.f, 0L, null, xc1.b(h1Var.c), h1Var.h, h1Var.i, h1Var.j, h1Var.k);
        this.e.add(i, n6Var);
        Map map2 = this.f;
        map2.getClass();
        map2.put(str, n6Var);
    }

    public final Bundle b() {
        qs qsVar = this.b;
        if (qsVar == null) {
            defpackage.um1.w("commonConfiguration");
            throw null;
        }
        defpackage.fq1 fq1Var = qsVar.q;
        defpackage.fq1 fq1Var2 = this.c;
        if (fq1Var2 == null) {
            fq1Var2 = new defpackage.fq1();
        }
        defpackage.fq1 fq1VarA = fq1Var.a();
        for (Map.Entry entry : (defpackage.hx1) fq1Var2.a.entrySet()) {
            entry.getClass();
            fq1VarA.t((String) entry.getKey(), (defpackage.xp1) entry.getValue());
        }
        Bundle bundleB = xc1.b(fq1VarA);
        if (bundleB.containsKey("ad_value") && (bundleB.get("ad_value") instanceof Integer)) {
            bundleB.putDouble("ad_value", bundleB.getInt("ad_value"));
        }
        return bundleB;
    }

    public final e73 a() {
        if (this.b == null) {
            return null;
        }
        n6 n6Var = this.d;
        String str = n6Var != null ? n6Var.a : null;
        String str2 = this.a;
        Bundle bundleB = b();
        n6 n6Var2 = this.d;
        List list = this.e;
        list.getClass();
        return new e73(str, str2, bundleB, n6Var2, list);
    }

    public final void a(h1 h1Var, long j, g72 g72Var) {
        String str = h1Var.d;
        n6 n6Var = (n6) this.f.get(str);
        if (n6Var == null) {
            return;
        }
        n6 n6Var2 = new n6(n6Var.a, defpackage.es0.e(j), g72Var, n6Var.d, n6Var.e, n6Var.f, n6Var.g, n6Var.h);
        Map map = this.f;
        map.getClass();
        map.put(str, n6Var2);
        this.e.set(this.e.indexOf(n6Var), n6Var2);
    }
}
