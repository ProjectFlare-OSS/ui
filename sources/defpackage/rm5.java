package defpackage;

import android.os.Bundle;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rm5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ do5 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ rm5(do5 do5Var, Bundle bundle, int i) {
        this.a = i;
        this.c = bundle;
        this.b = do5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        int i = this.a;
        Bundle bundle2 = this.c;
        do5 do5Var = this.b;
        switch (i) {
            case 0:
                do5Var.p();
                do5Var.q();
                String string = bundle2.getString("name");
                String string2 = bundle2.getString("origin");
                n95.g(string);
                n95.g(string2);
                n95.j(bundle2.get("value"));
                ji5 ji5Var = (ji5) do5Var.b;
                if (!ji5Var.d()) {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.o.b("Conditional property not set since app measurement is disabled");
                } else {
                    bu5 bu5Var = new bu5(bundle2.getLong("triggered_timestamp"), bundle2.get("value"), string, string2);
                    try {
                        iu5 iu5Var = ji5Var.i;
                        ji5.j(iu5Var);
                        bundle2.getString("app_id");
                        p55 p55VarR = iu5Var.R(bundle2.getString("triggered_event_name"), bundle2.getBundle("triggered_event_params"), string2, 0L, true);
                        ji5.j(iu5Var);
                        bundle2.getString("app_id");
                        p55 p55VarR2 = iu5Var.R(bundle2.getString("timed_out_event_name"), bundle2.getBundle("timed_out_event_params"), string2, 0L, true);
                        bundle2.getString("app_id");
                        ji5Var.o().I(new n35(bundle2.getString("app_id"), string2, bu5Var, bundle2.getLong("creation_timestamp"), false, bundle2.getString("trigger_event_name"), p55VarR2, bundle2.getLong("trigger_timeout"), p55VarR, bundle2.getLong("time_to_live"), iu5Var.R(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), string2, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            default:
                c65 c65Var = do5Var.x;
                ji5 ji5Var2 = (ji5) do5Var.b;
                if (bundle2.isEmpty()) {
                    bundle = bundle2;
                } else {
                    ug5 ug5Var = ji5Var2.e;
                    iu5 iu5Var2 = ji5Var2.i;
                    u35 u35Var = ji5Var2.d;
                    if5 if5Var2 = ji5Var2.f;
                    ji5.j(ug5Var);
                    bundle = new Bundle(ug5Var.z.e());
                    for (String str : bundle2.keySet()) {
                        Object obj = bundle2.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            ji5.j(iu5Var2);
                            if (iu5.x0(obj)) {
                                iu5.F(c65Var, null, 27, null, null, 0);
                            }
                            ji5.l(if5Var2);
                            if5Var2.l.d(str, obj, "Invalid default event parameter type. Name, value");
                        } else if (iu5.N(str)) {
                            ji5.l(if5Var2);
                            if5Var2.l.c(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle.remove(str);
                        } else {
                            ji5.j(iu5Var2);
                            u35Var.getClass();
                            if (iu5Var2.y0("param", str, 500, obj)) {
                                iu5Var2.E(bundle, str, obj);
                            }
                        }
                    }
                    ji5.j(iu5Var2);
                    iu5 iu5Var3 = ((ji5) u35Var.b).i;
                    ji5.j(iu5Var3);
                    int i2 = iu5Var3.U(201500000) ? 100 : 25;
                    if (bundle.size() > i2) {
                        int i3 = 0;
                        for (String str2 : new TreeSet(bundle.keySet())) {
                            i3++;
                            if (i3 > i2) {
                                bundle.remove(str2);
                            }
                        }
                        ji5.j(iu5Var2);
                        iu5.F(c65Var, null, 26, null, null, 0);
                        ji5.l(if5Var2);
                        if5Var2.l.b("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                }
                ug5 ug5Var2 = ji5Var2.e;
                ji5.j(ug5Var2);
                ug5Var2.z.l(bundle);
                if (!bundle2.isEmpty() || ji5Var2.d.z(null, nd5.W0)) {
                    ji5Var2.o().u(bundle);
                }
                break;
        }
    }
}
