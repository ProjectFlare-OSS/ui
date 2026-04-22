package ads_mobile_sdk;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.a74;
import defpackage.dq2;
import defpackage.ei4;
import defpackage.eq2;
import defpackage.y73;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class je2 extends l1 {
    public String k;
    public final ke2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je2(e33 e33Var, defpackage.rr rrVar, rh2 rh2Var, long j, int i, h1 h1Var, qs qsVar, co2 co2Var, String str, t32 t32Var) {
        super(e33Var, rrVar, rh2Var, j, i, h1Var, qsVar, co2Var, str, t32Var);
        e33Var.getClass();
        rrVar.getClass();
        rh2Var.getClass();
        h1Var.getClass();
        qsVar.getClass();
        co2Var.getClass();
        str.getClass();
        t32Var.getClass();
        this.l = new ke2();
    }

    public final defpackage.h6 a(Bundle bundle, Map map) {
        bundle.getClass();
        map.getClass();
        String str = this.k;
        if (str == null) {
            defpackage.um1.w("innerAdUnitId");
            throw null;
        }
        defpackage.rr rrVar = this.b;
        rrVar.getClass();
        return new defpackage.h6(str, rrVar.b, rrVar.c, rrVar.d, bundle, rrVar.f, rrVar.g, map, rrVar.i);
    }

    @Override // defpackage.ko4
    public final boolean b() {
        String strS;
        defpackage.fq1 fq1Var = this.f.c;
        if (fq1Var == null) {
            strS = "";
        } else {
            try {
                strS = fq1Var.A("pubid").s();
                strS.getClass();
            } catch (Exception unused) {
                strS = "";
            }
        }
        return strS.length() > 0;
    }

    public final Bundle e() {
        Bundle bundle;
        defpackage.rr rrVar = this.b;
        rrVar.getClass();
        Bundle bundle2 = defpackage.cf1.class.equals(defpackage.cf1.class) ? rrVar.e : (Bundle) rrVar.h.get(defpackage.cf1.class.getName());
        Bundle bundleB = xc1.b(this.f.c);
        bundleB.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle = bundle2 != null ? bundle2.deepCopy() : null;
            if (bundle == null) {
                bundle = new Bundle();
            }
        } else {
            bundle = new Bundle(bundle2);
        }
        if (bundle.getBoolean("_newBundle")) {
            bundle = new Bundle(bundle);
        }
        bundle.putInt("gw", 1);
        bundle.putString("mad_hac", bundleB.getString("mad_hac"));
        if (!TextUtils.isEmpty(bundleB.getString("adJson"))) {
            bundle.putString("_ad", bundleB.getString("adJson"));
        }
        bundle.putBoolean("_noRefresh", true);
        return bundle;
    }

    public final void f() {
        ke2 ke2Var = this.l;
        String str = this.k;
        if (str == null) {
            defpackage.um1.w("innerAdUnitId");
            throw null;
        }
        h1 h1Var = this.f;
        String str2 = h1Var.h;
        List list = h1Var.v;
        ArrayList arrayList = new ArrayList(defpackage.m50.E(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            string.getClass();
            arrayList.add(string);
        }
        List list2 = this.f.G;
        ArrayList arrayList2 = new ArrayList(defpackage.m50.E(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String string2 = ((Uri) it2.next()).toString();
            string2.getClass();
            arrayList2.add(string2);
        }
        List list3 = this.f.P;
        ArrayList arrayList3 = new ArrayList(defpackage.m50.E(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            String string3 = ((Uri) it3.next()).toString();
            string3.getClass();
            arrayList3.add(string3);
        }
        List list4 = this.f.C;
        ArrayList arrayList4 = new ArrayList(defpackage.m50.E(list4, 10));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            String string4 = ((Uri) it4.next()).toString();
            string4.getClass();
            arrayList4.add(string4);
        }
        List list5 = this.f.h0;
        ArrayList arrayList5 = new ArrayList(defpackage.m50.E(list5, 10));
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            String string5 = ((Uri) it5.next()).toString();
            string5.getClass();
            arrayList5.add(string5);
        }
        List list6 = this.f.d0;
        ArrayList arrayList6 = new ArrayList(defpackage.m50.E(list6, 10));
        Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            String string6 = ((Uri) it6.next()).toString();
            string6.getClass();
            arrayList6.add(string6);
        }
        List list7 = this.f.g0;
        ArrayList arrayList7 = new ArrayList(defpackage.m50.E(list7, 10));
        Iterator it7 = list7.iterator();
        while (it7.hasNext()) {
            String string7 = ((Uri) it7.next()).toString();
            string7.getClass();
            arrayList7.add(string7);
        }
        h1 h1Var2 = this.f;
        dq2 dq2Var = new dq2(str, str2, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, h1Var2.K, h1Var2.X, h1Var2.m0);
        y73 y73Var = this.f.i0;
        if (y73Var != null) {
            dq2Var.m = ei4.r(a74.f(new defpackage.gm2("rb_amount", Integer.valueOf(y73Var.getAmount())), new defpackage.gm2("rb_type", y73Var.getType())));
        }
        ke2Var.a = dq2Var;
        ke2 ke2Var2 = this.l;
        List list8 = this.g.m;
        ArrayList arrayList8 = new ArrayList(defpackage.m50.E(list8, 10));
        Iterator it8 = list8.iterator();
        while (it8.hasNext()) {
            String string8 = ((Uri) it8.next()).toString();
            string8.getClass();
            arrayList8.add(string8);
        }
        long j = this.g.n;
        int i = defpackage.es0.d;
        long j2 = defpackage.es0.j(j, defpackage.gs0.SECONDS);
        qs qsVar = this.g;
        ke2Var2.b = new eq2(arrayList8, j2, qsVar.h, qsVar.q);
    }
}
