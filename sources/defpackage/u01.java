package defpackage;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u01 {
    public final az2 a;
    public Integer b = null;

    public u01(az2 az2Var) {
        this.a = az2Var;
    }

    public static boolean a(ArrayList arrayList, x2 x2Var) {
        String str = x2Var.a;
        String str2 = x2Var.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x2 x2Var2 = (x2) obj;
            if (x2Var2.a.equals(str) && x2Var2.b.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList b() {
        nb nbVar = (nb) ((mb) this.a.get());
        nbVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : nbVar.a.getConditionalUserProperties("frc", "")) {
            uj1 uj1Var = t65.a;
            n95.j(bundle);
            lb lbVar = new lb();
            String str = (String) k85.I(bundle, "origin", String.class, null);
            n95.j(str);
            lbVar.a = str;
            String str2 = (String) k85.I(bundle, "name", String.class, null);
            n95.j(str2);
            lbVar.b = str2;
            lbVar.c = k85.I(bundle, "value", Object.class, null);
            lbVar.d = (String) k85.I(bundle, "trigger_event_name", String.class, null);
            lbVar.e = ((Long) k85.I(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            lbVar.f = (String) k85.I(bundle, "timed_out_event_name", String.class, null);
            lbVar.g = (Bundle) k85.I(bundle, "timed_out_event_params", Bundle.class, null);
            lbVar.h = (String) k85.I(bundle, "triggered_event_name", String.class, null);
            lbVar.i = (Bundle) k85.I(bundle, "triggered_event_params", Bundle.class, null);
            lbVar.j = ((Long) k85.I(bundle, "time_to_live", Long.class, 0L)).longValue();
            lbVar.k = (String) k85.I(bundle, "expired_event_name", String.class, null);
            lbVar.l = (Bundle) k85.I(bundle, "expired_event_params", Bundle.class, null);
            lbVar.n = ((Boolean) k85.I(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            lbVar.m = ((Long) k85.I(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            lbVar.o = ((Long) k85.I(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(lbVar);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.util.ArrayList r23) throws defpackage.w2 {
        /*
            Method dump skipped, instruction units count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u01.c(java.util.ArrayList):void");
    }
}
