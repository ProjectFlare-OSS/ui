package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ui5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public ui5(hp5 hp5Var, Bundle bundle, to5 to5Var, to5 to5Var2, long j) {
        this.a = 2;
        this.b = bundle;
        this.c = to5Var;
        this.e = to5Var2;
        this.d = j;
        Objects.requireNonNull(hp5Var);
        this.f = hp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.f;
        switch (i) {
            case 0:
                String str = (String) obj2;
                dk5 dk5Var = (dk5) obj4;
                String str2 = (String) obj3;
                if (str2 != null) {
                    to5 to5Var = new to5((String) obj, str2, this.d);
                    ut5 ut5Var = dk5Var.a;
                    ut5Var.b().p();
                    String str3 = ut5Var.G;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    ut5Var.G = str;
                    ut5Var.F = to5Var;
                } else {
                    ut5 ut5Var2 = dk5Var.a;
                    ut5Var2.b().p();
                    String str4 = ut5Var2.G;
                    if (str4 == null || str4.equals(str)) {
                        ut5Var2.G = str;
                        ut5Var2.F = null;
                    }
                }
                break;
            case 1:
                String str5 = (String) obj2;
                Object obj5 = this.e;
                ((do5) obj4).A(this.d, obj5, (String) obj3, str5);
                break;
            default:
                hp5 hp5Var = (hp5) obj4;
                Bundle bundle = (Bundle) obj3;
                hp5Var.getClass();
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                iu5 iu5Var = ((ji5) hp5Var.b).i;
                ji5.j(iu5Var);
                hp5Var.z((to5) obj2, (to5) obj, this.d, true, iu5Var.x("screen_view", bundle, null, false));
                break;
        }
    }

    public /* synthetic */ ui5(Object obj, String str, String str2, Object obj2, long j, int i) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.e = obj2;
        this.d = j;
        this.f = obj;
    }
}
