package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aj5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ dk5 e;

    public /* synthetic */ aj5(dk5 dk5Var, String str, String str2, String str3, int i) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = dk5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        String str = this.d;
        String str2 = this.c;
        String str3 = this.b;
        dk5 dk5Var = this.e;
        switch (i) {
            case 0:
                dk5Var.a.B();
                s45 s45Var = dk5Var.a.c;
                ut5.T(s45Var);
                return s45Var.l0(str3, str2, str);
            case 1:
                dk5Var.a.B();
                s45 s45Var2 = dk5Var.a.c;
                ut5.T(s45Var2);
                return s45Var2.l0(str3, str2, str);
            case 2:
                dk5Var.a.B();
                s45 s45Var3 = dk5Var.a.c;
                ut5.T(s45Var3);
                return s45Var3.p0(str3, str2, str);
            default:
                dk5Var.a.B();
                s45 s45Var4 = dk5Var.a.c;
                ut5.T(s45Var4);
                return s45Var4.p0(str3, str2, str);
        }
    }
}
