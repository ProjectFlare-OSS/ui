package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a45 extends p35 {
    public final ArrayList c;
    public final ArrayList d;
    public final k24 e;

    public a45(String str, ArrayList arrayList, List list, k24 k24Var) {
        super(str);
        this.c = new ArrayList();
        this.e = k24Var;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.c.add(((c45) obj).h());
            }
        }
        this.d = new ArrayList(list);
    }

    @Override // defpackage.p35
    public final c45 f(k24 k24Var, List list) {
        o45 o45Var;
        k24 k24VarM = this.e.m();
        ps3 ps3Var = (ps3) k24VarM.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            o45Var = c45.po;
            if (i2 >= size) {
                break;
            }
            if (i2 < list.size()) {
                k24VarM.p((String) arrayList.get(i2), ((ps3) k24Var.c).u(k24Var, (c45) list.get(i2)));
            } else {
                k24VarM.p((String) arrayList.get(i2), o45Var);
            }
            i2++;
        }
        ArrayList arrayList2 = this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            c45 c45Var = (c45) obj;
            c45 c45VarU = ps3Var.u(k24VarM, c45Var);
            if (c45VarU instanceof f45) {
                c45VarU = ps3Var.u(k24VarM, c45Var);
            }
            if (c45VarU instanceof i35) {
                return ((i35) c45VarU).a;
            }
        }
        return o45Var;
    }

    @Override // defpackage.p35, defpackage.c45
    public final c45 q() {
        return new a45(this);
    }

    public a45(a45 a45Var) {
        super(a45Var.a);
        ArrayList arrayList = new ArrayList(a45Var.c.size());
        this.c = arrayList;
        arrayList.addAll(a45Var.c);
        ArrayList arrayList2 = new ArrayList(a45Var.d.size());
        this.d = arrayList2;
        arrayList2.addAll(a45Var.d);
        this.e = a45Var.e;
    }
}
