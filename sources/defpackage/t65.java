package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t65 {
    public static final uj1 a = uj1.s("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final o43 b;
    public static final o43 c;
    public static final o43 d;
    public static final o43 e;
    public static final o43 f;

    static {
        nj1 nj1Var = qj1.b;
        Object[] objArr = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        k85.d(7, objArr);
        b = qj1.p(7, objArr);
        Object[] objArr2 = {"auto", "app", "am"};
        k85.d(3, objArr2);
        c = qj1.p(3, objArr2);
        d = qj1.s("_r", "_dbg");
        t tVar = new t();
        z34.i(4, "initialCapacity");
        tVar.c = new Object[4];
        tVar.b = 0;
        tVar.d(cf1.j);
        tVar.d(cf1.k);
        tVar.a = true;
        e = qj1.p(tVar.b, (Object[]) tVar.c);
        f = qj1.s("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean a(String str, Bundle bundle) {
        if (!b.contains(str)) {
            if (bundle == null) {
                return true;
            }
            o43 o43Var = d;
            int i = o43Var.d;
            int i2 = 0;
            while (i2 < i) {
                boolean zContainsKey = bundle.containsKey((String) o43Var.get(i2));
                i2++;
                if (zContainsKey) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!c.contains(str) && bundle != null) {
            o43 o43Var = d;
            int i = o43Var.d;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 101200) {
                        if (iHashCode != 101230) {
                            if (iHashCode == 3142703 && str.equals("fiam")) {
                                bundle.putString("_cis", "fiam_integration");
                                return true;
                            }
                        } else if (str.equals("fdl")) {
                            bundle.putString("_cis", "fdl_integration");
                            return true;
                        }
                    } else if (str.equals("fcm")) {
                        bundle.putString("_cis", "fcm_integration");
                        return true;
                    }
                } else {
                    boolean zContainsKey = bundle.containsKey((String) o43Var.get(i2));
                    i2++;
                    if (zContainsKey) {
                        break;
                    }
                }
            }
        }
        return false;
    }
}
