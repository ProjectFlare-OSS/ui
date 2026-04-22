package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rn5 extends v35 {
    public final x24 b;

    public rn5(x24 x24Var) {
        this.b = x24Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.v35, defpackage.c45
    public final c45 o(String str, k24 k24Var, ArrayList arrayList) {
        int iHashCode = str.hashCode();
        x24 x24Var = this.b;
        switch (iHashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    q74.h0("getEventName", 0, arrayList);
                    return new m45(((p25) x24Var.c).a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    q74.h0("getTimestamp", 0, arrayList);
                    return new m35(Double.valueOf(((p25) x24Var.c).b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    q74.h0("getParamValue", 1, arrayList);
                    String strH = ((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(0)).h();
                    HashMap map = ((p25) x24Var.c).c;
                    return wx4.W(map.containsKey(strH) ? map.get(strH) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    q74.h0("getParams", 0, arrayList);
                    HashMap map2 = ((p25) x24Var.c).c;
                    v35 v35Var = new v35();
                    for (String str2 : map2.keySet()) {
                        v35Var.d(str2, wx4.W(map2.get(str2)));
                    }
                    return v35Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    q74.h0("setParamValue", 2, arrayList);
                    String strH2 = ((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(0)).h();
                    c45 c45VarU = ((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(1));
                    p25 p25Var = (p25) x24Var.c;
                    Object objP0 = q74.p0(c45VarU);
                    HashMap map3 = p25Var.c;
                    if (objP0 == null) {
                        map3.remove(strH2);
                        return c45VarU;
                    }
                    map3.put(strH2, p25.b(map3.get(strH2), objP0, strH2));
                    return c45VarU;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    q74.h0("setEventName", 1, arrayList);
                    c45 c45VarU2 = ((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(0));
                    if (c45.po.equals(c45VarU2) || c45.qo.equals(c45VarU2)) {
                        xw.l("Illegal event name");
                        return null;
                    }
                    ((p25) x24Var.c).a = c45VarU2.h();
                    return new m45(c45VarU2.h());
                }
                break;
        }
        return super.o(str, k24Var, arrayList);
    }
}
