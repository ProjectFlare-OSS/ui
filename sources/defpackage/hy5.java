package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hy5 {
    public final String a;
    public final boolean b;
    public final xi5 c;
    public final BitSet d;
    public final BitSet e;
    public final xl f;
    public final xl g;
    public final /* synthetic */ x25 h;

    public hy5(x25 x25Var, String str, xi5 xi5Var, BitSet bitSet, BitSet bitSet2, xl xlVar, xl xlVar2) {
        this.h = x25Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = xlVar;
        this.g = new xl(0);
        for (Integer num : (ul) xlVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) xlVar2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = xi5Var;
    }

    public final void a(q25 q25Var) {
        int iP;
        switch (q25Var.g) {
            case 0:
                iP = ((mc5) q25Var.i).p();
                break;
            default:
                iP = ((ad5) q25Var.i).p();
                break;
        }
        boolean z = true;
        if (q25Var.c != null) {
            this.e.set(iP, true);
        }
        Boolean bool = q25Var.d;
        if (bool != null) {
            this.d.set(iP, bool.booleanValue());
        }
        if (q25Var.e != null) {
            Integer numValueOf = Integer.valueOf(iP);
            xl xlVar = this.f;
            Long l = (Long) xlVar.get(numValueOf);
            long jLongValue = q25Var.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                xlVar.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (q25Var.f != null) {
            Integer numValueOf2 = Integer.valueOf(iP);
            xl xlVar2 = this.g;
            List arrayList = (List) xlVar2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                xlVar2.put(numValueOf2, arrayList);
            }
            boolean zU = false;
            switch (q25Var.g) {
                case 0:
                    z = false;
                    break;
            }
            if (z) {
                arrayList.clear();
            }
            nu5.a();
            ji5 ji5Var = (ji5) this.h.b;
            u35 u35Var = ji5Var.d;
            ld5 ld5Var = nd5.F0;
            String str = this.a;
            if (u35Var.z(str, ld5Var)) {
                switch (q25Var.g) {
                    case 0:
                        zU = ((mc5) q25Var.i).u();
                        break;
                }
                if (zU) {
                    arrayList.clear();
                }
            }
            nu5.a();
            boolean z2 = ji5Var.d.z(str, ld5Var);
            Long l2 = q25Var.f;
            if (!z2) {
                arrayList.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(l2.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public final qg5 b(int i) {
        ArrayList arrayList;
        List list;
        ng5 ng5VarV = qg5.v();
        ng5VarV.c();
        ((qg5) ng5VarV.b).w(i);
        ng5VarV.c();
        ((qg5) ng5VarV.b).z(this.b);
        xi5 xi5Var = this.c;
        if (xi5Var != null) {
            ng5VarV.c();
            ((qg5) ng5VarV.b).y(xi5Var);
        }
        vi5 vi5VarW = xi5.w();
        ArrayList arrayListX = xf5.X(this.d);
        vi5VarW.c();
        ((xi5) vi5VarW.b).A(arrayListX);
        ArrayList arrayListX2 = xf5.X(this.e);
        vi5VarW.c();
        ((xi5) vi5VarW.b).y(arrayListX2);
        xl xlVar = this.f;
        if (xlVar == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(xlVar.c);
            for (Integer num : (ul) xlVar.keySet()) {
                int iIntValue = num.intValue();
                Long l = (Long) xlVar.get(num);
                if (l != null) {
                    ih5 ih5VarS = lh5.s();
                    ih5VarS.c();
                    ((lh5) ih5VarS.b).t(iIntValue);
                    long jLongValue = l.longValue();
                    ih5VarS.c();
                    ((lh5) ih5VarS.b).u(jLongValue);
                    arrayList2.add((lh5) ih5VarS.f());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            vi5VarW.c();
            ((xi5) vi5VarW.b).C(arrayList);
        }
        xl xlVar2 = this.g;
        if (xlVar2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(xlVar2.c);
            for (Integer num2 : (ul) xlVar2.keySet()) {
                zi5 zi5VarT = bj5.t();
                int iIntValue2 = num2.intValue();
                zi5VarT.c();
                ((bj5) zi5VarT.b).u(iIntValue2);
                List list2 = (List) xlVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    zi5VarT.c();
                    ((bj5) zi5VarT.b).v(list2);
                }
                arrayList3.add((bj5) zi5VarT.f());
            }
            list = arrayList3;
        }
        vi5VarW.c();
        ((xi5) vi5VarW.b).E(list);
        ng5VarV.c();
        ((qg5) ng5VarV.b).x((xi5) vi5VarW.f());
        return (qg5) ng5VarV.f();
    }

    public hy5(x25 x25Var, String str) {
        this.h = x25Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new xl(0);
        this.g = new xl(0);
    }
}
