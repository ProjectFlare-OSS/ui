package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mg1 extends fx3 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg1(String str, Object obj, Object obj2, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.fx3
    public final long a() {
        int i;
        long jA;
        ah1[] ah1VarArr;
        switch (this.e) {
            case 0:
                tg1 tg1Var = (tg1) this.f;
                tg1Var.a.a(tg1Var, (ci3) ((v33) this.g).a);
                return -1L;
            case 1:
                try {
                    ((tg1) this.f).a.b((ah1) this.g);
                    break;
                } catch (IOException e) {
                    us2 us2Var = us2.a;
                    us2 us2Var2 = us2.a;
                    String str = "Http2Connection.Listener failure for " + ((tg1) this.f).c;
                    us2Var2.getClass();
                    us2.i(str, 4, e);
                    try {
                        ((ah1) this.g).c(2, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                og1 og1Var = (og1) this.f;
                ci3 ci3Var = (ci3) this.g;
                v33 v33Var = new v33();
                tg1 tg1Var2 = og1Var.b;
                synchronized (tg1Var2.w) {
                    synchronized (tg1Var2) {
                        try {
                            ci3 ci3Var2 = tg1Var2.q;
                            ci3 ci3Var3 = new ci3();
                            ci3Var2.getClass();
                            i = 0;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & ci3Var2.a) != 0) {
                                    ci3Var3.b(i2, ci3Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & ci3Var.a) != 0) {
                                    ci3Var3.b(i3, ci3Var.b[i3]);
                                }
                            }
                            v33Var.a = ci3Var3;
                            jA = ((long) ci3Var3.a()) - ((long) ci3Var2.a());
                            ah1VarArr = (jA == 0 || tg1Var2.b.isEmpty()) ? null : (ah1[]) tg1Var2.b.values().toArray(new ah1[0]);
                            ci3 ci3Var4 = (ci3) v33Var.a;
                            ci3Var4.getClass();
                            tg1Var2.q = ci3Var4;
                            tg1Var2.j.c(new mg1(tg1Var2.c + " onSettings", tg1Var2, v33Var, i), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        tg1Var2.w.b((ci3) v33Var.a);
                    } catch (IOException e2) {
                        tg1Var2.b(2, 2, e2);
                    }
                    break;
                }
                if (ah1VarArr != null) {
                    int length = ah1VarArr.length;
                    while (i < length) {
                        ah1 ah1Var = ah1VarArr[i];
                        synchronized (ah1Var) {
                            ah1Var.f += jA;
                            if (jA > 0) {
                                ah1Var.notifyAll();
                            }
                        }
                        i++;
                    }
                }
                return -1L;
        }
    }
}
