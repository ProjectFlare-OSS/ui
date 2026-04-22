package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class v85 {
    public static final /* synthetic */ int a = 0;

    static {
        int i = y85.xo;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = z65.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to get truncated exception info");
            return null;
        }
    }

    public static qj5 b(int i, int i2, zt ztVar, String str, rk5 rk5Var) {
        try {
            ck5 ck5VarP = hk5.p();
            int i3 = ztVar.a;
            ck5VarP.c();
            hk5.o((hk5) ck5VarP.b, i3);
            String str2 = ztVar.c;
            ck5VarP.c();
            hk5.r((hk5) ck5VarP.b, str2);
            int i4 = ztVar.b;
            if (i4 != 0) {
                ck5VarP.c();
                hk5.t((hk5) ck5VarP.b, i4);
            }
            if (i != 0) {
                ck5VarP.c();
                hk5.u((hk5) ck5VarP.b, i);
            }
            if (str != null) {
                ck5VarP.c();
                hk5.q((hk5) ck5VarP.b, str);
            }
            mj5 mj5VarR = qj5.r();
            mj5VarR.e(ck5VarP);
            mj5VarR.c();
            qj5.q((qj5) mj5VarR.b, i2);
            if (!rk5Var.equals(rk5.BROADCAST_ACTION_UNSPECIFIED)) {
                mj5VarR.c();
                qj5.u((qj5) mj5VarR.b, rk5Var);
            }
            return (qj5) mj5VarR.a();
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to create logging payload");
            return null;
        }
    }

    public static bk5 c(int i, rk5 rk5Var) {
        try {
            tj5 tj5VarP = bk5.p();
            tj5VarP.c();
            bk5.o((bk5) tj5VarP.b, i);
            if (!rk5Var.equals(rk5.BROADCAST_ACTION_UNSPECIFIED)) {
                tj5VarP.c();
                bk5.r((bk5) tj5VarP.b, rk5Var);
            }
            return (bk5) tj5VarP.a();
        } catch (Exception e) {
            z65.i("BillingLogger", e, "Unable to create logging payload");
            return null;
        }
    }
}
