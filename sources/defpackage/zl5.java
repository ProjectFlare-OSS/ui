package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zl5 extends p35 {
    public final /* synthetic */ int c = 3;
    public final Object d;

    public zl5(v15 v15Var) {
        super("internal.logger");
        this.d = v15Var;
        this.b.put("log", new ex5(this, false, true));
        this.b.put("silent", new mq5("silent", 1));
        ((p35) this.b.get("silent")).d("log", new ex5(this, true, true));
        this.b.put("unmonitored", new mq5("unmonitored", 2));
        ((p35) this.b.get("unmonitored")).d("log", new ex5(this, false, false));
    }

    @Override // defpackage.p35
    public final c45 f(k24 k24Var, List list) {
        TreeMap treeMap;
        int i = this.c;
        String str = this.a;
        o45 o45Var = c45.po;
        Object obj = this.d;
        String str2 = null;
        switch (i) {
            case 0:
                q74.h0(str, 3, list);
                String strH = ((ps3) k24Var.c).u(k24Var, (c45) list.get(0)).h();
                c45 c45Var = (c45) list.get(1);
                ps3 ps3Var = (ps3) k24Var.c;
                long jO0 = (long) q74.o0(ps3Var.u(k24Var, c45Var).p().doubleValue());
                c45 c45VarU = ps3Var.u(k24Var, (c45) list.get(2));
                HashMap mapQ0 = c45VarU instanceof v35 ? q74.q0((v35) c45VarU) : new HashMap();
                x24 x24Var = (x24) obj;
                x24Var.getClass();
                HashMap map = new HashMap();
                for (String str3 : mapQ0.keySet()) {
                    HashMap map2 = ((p25) x24Var.b).c;
                    map.put(str3, p25.b(map2.containsKey(str3) ? map2.get(str3) : null, mapQ0.get(str3), str3));
                }
                ((ArrayList) x24Var.d).add(new p25(strH, jO0, map));
                return o45Var;
            case 1:
                q74.h0("getValue", 2, list);
                c45 c45VarU2 = ((ps3) k24Var.c).u(k24Var, (c45) list.get(0));
                c45 c45VarU3 = ((ps3) k24Var.c).u(k24Var, (c45) list.get(1));
                String strH2 = c45VarU2.h();
                ps3 ps3Var2 = (ps3) obj;
                Map map3 = (Map) ((ph5) ps3Var2.b).e.get((String) ps3Var2.c);
                if (map3 != null && map3.containsKey(strH2)) {
                    str2 = (String) map3.get(strH2);
                }
                return str2 != null ? new m45(str2) : c45VarU3;
            case 2:
                return o45Var;
            case 3:
                try {
                    return wx4.W(((jh5) obj).call());
                } catch (Exception unused) {
                    return o45Var;
                }
            default:
                q74.h0(str, 3, list);
                ((ps3) k24Var.c).u(k24Var, (c45) list.get(0)).h();
                c45 c45Var2 = (c45) list.get(1);
                ps3 ps3Var3 = (ps3) k24Var.c;
                c45 c45VarU4 = ps3Var3.u(k24Var, c45Var2);
                if (c45VarU4 instanceof a45) {
                    c45 c45VarU5 = ps3Var3.u(k24Var, (c45) list.get(2));
                    if (c45VarU5 instanceof v35) {
                        v35 v35Var = (v35) c45VarU5;
                        HashMap map4 = v35Var.a;
                        if (map4.containsKey("type")) {
                            String strH3 = v35Var.b("type").h();
                            int iN0 = map4.containsKey("priority") ? q74.n0(v35Var.b("priority").p().doubleValue()) : 1000;
                            ol5 ol5Var = (ol5) obj;
                            a45 a45Var = (a45) c45VarU4;
                            ol5Var.getClass();
                            if ("create".equals(strH3)) {
                                treeMap = (TreeMap) ol5Var.b;
                            } else if ("edit".equals(strH3)) {
                                treeMap = (TreeMap) ol5Var.a;
                            } else {
                                xw.p("Unknown callback type: ".concat(String.valueOf(strH3)));
                            }
                            if (treeMap.containsKey(Integer.valueOf(iN0))) {
                                iN0 = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(iN0), a45Var);
                            return o45Var;
                        }
                        xw.l("Undefined rule type");
                    } else {
                        xw.l("Invalid callback params");
                    }
                } else {
                    xw.l("Invalid callback type");
                }
                return null;
        }
    }

    public zl5(x24 x24Var) {
        super("internal.eventLogger");
        this.d = x24Var;
    }

    public zl5(jh5 jh5Var) {
        super("internal.appMetadata");
        this.d = jh5Var;
    }

    public zl5(ol5 ol5Var) {
        super("internal.registerCallback");
        this.d = ol5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl5(mq5 mq5Var, ps3 ps3Var) {
        super("getValue");
        this.d = ps3Var;
    }
}
