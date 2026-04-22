package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fx1 implements er1 {
    public final er1 a;
    public final ex1 b;

    public fx1(er1 er1Var) {
        zr3 zr3Var = zr3.a;
        this.a = er1Var;
        this.b = new ex1(zr3.b, er1Var.d());
    }

    @Override // defpackage.er1
    public Object a(v6 v6Var) {
        v6Var.getClass();
        v6Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() * 2;
        v6 v6VarB = v6Var.b(d());
        while (true) {
            int iF = v6VarB.f(d());
            if (iF == -1) {
                v6VarB.s(d());
                return linkedHashMap;
            }
            int i = iF + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            zr3 zr3Var = zr3.a;
            ex1 ex1Var = this.b;
            Object objM = v6VarB.m(ex1Var, i, zr3Var, null);
            int iF2 = v6VarB.f(ex1Var);
            if (iF2 == i + 1) {
                boolean zContainsKey = linkedHashMap2.containsKey(objM);
                er1 er1Var = this.a;
                linkedHashMap2.put(objM, (!zContainsKey || (er1Var.d().e() instanceof xw2)) ? v6VarB.m(ex1Var, iF2, er1Var, null) : v6VarB.m(ex1Var, iF2, er1Var, y32.J(objM, linkedHashMap2)));
            } else {
                xw.o(pk4.j(i, iF2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        ex1 ex1Var = this.b;
        ex1Var.getClass();
        m00 m00VarB = m00Var.b(ex1Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            m00VarB.j(ex1Var, i, zr3.a, key);
            i += 2;
            m00VarB.j(ex1Var, i2, this.a, value);
        }
        m00VarB.m(ex1Var);
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return this.b;
    }
}
