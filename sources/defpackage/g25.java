package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g25 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ cc5 d;

    public g25(hp5 hp5Var, to5 to5Var, long j) {
        this.a = 2;
        this.b = to5Var;
        this.c = j;
        Objects.requireNonNull(hp5Var);
        this.d = hp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.c;
        Object obj = this.b;
        cc5 cc5Var = this.d;
        switch (i) {
            case 0:
                z85 z85Var = (z85) cc5Var;
                String str = (String) obj;
                z85Var.p();
                n95.g(str);
                xl xlVar = z85Var.d;
                if (xlVar.isEmpty()) {
                    z85Var.e = j;
                }
                Integer num = (Integer) xlVar.get(str);
                if (num != null) {
                    xlVar.put(str, Integer.valueOf(num.intValue() + 1));
                } else if (xlVar.c < 100) {
                    xlVar.put(str, 1);
                    z85Var.c.put(str, Long.valueOf(j));
                } else {
                    if5 if5Var = ((ji5) z85Var.b).f;
                    ji5.l(if5Var);
                    if5Var.j.b("Too many ads visible");
                }
                break;
            case 1:
                z85 z85Var2 = (z85) cc5Var;
                String str2 = (String) obj;
                z85Var2.p();
                n95.g(str2);
                xl xlVar2 = z85Var2.d;
                Integer num2 = (Integer) xlVar2.get(str2);
                ji5 ji5Var = (ji5) z85Var2.b;
                if (num2 == null) {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.g.c(str2, "Call to endAdUnitExposure for unknown ad unit id");
                } else {
                    hp5 hp5Var = ji5Var.l;
                    if5 if5Var3 = ji5Var.f;
                    ji5.k(hp5Var);
                    to5 to5VarV = hp5Var.v(false);
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue != 0) {
                        xlVar2.put(str2, Integer.valueOf(iIntValue));
                    } else {
                        xlVar2.remove(str2);
                        xl xlVar3 = z85Var2.c;
                        Long l = (Long) xlVar3.get(str2);
                        if (l == null) {
                            ji5.l(if5Var3);
                            if5Var3.g.b("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j - l.longValue();
                            xlVar3.remove(str2);
                            z85Var2.u(str2, jLongValue, to5VarV);
                        }
                        if (xlVar2.isEmpty()) {
                            long j2 = z85Var2.e;
                            if (j2 != 0) {
                                z85Var2.t(j - j2, to5VarV);
                                z85Var2.e = 0L;
                            } else {
                                ji5.l(if5Var3);
                                if5Var3.g.b("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
            default:
                hp5 hp5Var2 = (hp5) cc5Var;
                hp5Var2.t((to5) obj, false, j);
                hp5Var2.f = null;
                yq5 yq5VarO = ((ji5) hp5Var2.b).o();
                yq5VarO.p();
                yq5VarO.q();
                yq5VarO.D(new yp5(yq5VarO, (to5) null));
                break;
        }
    }

    public /* synthetic */ g25(z85 z85Var, String str, long j, int i) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = z85Var;
    }
}
