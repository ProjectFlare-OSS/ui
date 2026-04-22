package ads_mobile_sdk;

import defpackage.bx0;
import defpackage.ei4;
import defpackage.s82;
import defpackage.tu4;
import defpackage.y44;
import defpackage.yi4;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v21 implements yi4 {
    public final tu4 a;
    public final eh2 b;
    public final ng c;

    public v21(tu4 tu4Var, eh2 eh2Var, ng ngVar) {
        tu4Var.getClass();
        eh2Var.getClass();
        ngVar.getClass();
        this.a = tu4Var;
        this.b = eh2Var;
        this.c = ngVar;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        Object obj;
        Object next;
        String str = (String) map.get("applicationMuted");
        if (str != null) {
            this.c.a(str.equals("1"));
        }
        String str2 = (String) map.get("applicationVolume");
        if (str2 != null) {
            try {
                this.c.a(Float.parseFloat(str2));
            } catch (NumberFormatException e) {
                ((w23) this.a).a(s82.q("Failed to parse application volume: ", str2, "."), e);
            }
        }
        defpackage.d63 d63VarA = this.b.a();
        d63VarA.getClass();
        ArrayList arrayListE = ei4.e("B3EEABB8EE11C2BE770B684D95219ECB");
        defpackage.z53 z53Var = d63VarA.a;
        defpackage.a63 a63Var = d63VarA.c;
        ArrayList arrayList = d63VarA.b;
        arrayListE.clear();
        arrayListE.addAll(arrayList);
        arrayListE.add("B3EEABB8EE11C2BE770B684D95219ECB");
        bx0 bx0Var = defpackage.z53.d;
        bx0Var.getClass();
        defpackage.p1 p1Var = new defpackage.p1(0, bx0Var);
        while (true) {
            obj = null;
            if (!p1Var.hasNext()) {
                next = null;
                break;
            }
            next = p1Var.next();
            if (((defpackage.z53) next).a.equals(map.get("maxAdContentRating"))) {
                break;
            }
        }
        defpackage.z53 z53Var2 = (defpackage.z53) next;
        if (z53Var2 != null) {
            z53Var = z53Var2;
        }
        String str3 = (String) map.get("publisherPrivacyPersonalizationState");
        if (str3 != null) {
            try {
                int i = Integer.parseInt(str3);
                bx0 bx0Var2 = defpackage.a63.d;
                bx0Var2.getClass();
                defpackage.p1 p1Var2 = new defpackage.p1(0, bx0Var2);
                while (true) {
                    if (!p1Var2.hasNext()) {
                        break;
                    }
                    Object next2 = p1Var2.next();
                    if (((defpackage.a63) next2).a == i) {
                        obj = next2;
                        break;
                    }
                }
                defpackage.a63 a63Var2 = (defpackage.a63) obj;
                if (a63Var2 != null) {
                    a63Var = a63Var2;
                }
            } catch (NumberFormatException e2) {
                ((w23) this.a).a(s82.q("Failed to parse publisher privacy personalization state: ", str3, "."), e2);
            }
        }
        this.b.a(new defpackage.d63(z53Var, arrayListE, a63Var));
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_INSPECTOR_SET_APPLICATION_STATE;
    }
}
