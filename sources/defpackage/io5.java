package defpackage;

import android.app.Service;
import android.content.Intent;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class io5 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Cloneable e;

    public /* synthetic */ io5(la5 la5Var, int i, if5 if5Var, Intent intent) {
        this.c = la5Var;
        this.b = i;
        this.d = if5Var;
        this.e = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                ((ho5) ((tf5) obj3).f).i(i2, (Exception) obj2, (byte[]) obj);
                break;
            default:
                if5 if5Var = (if5) obj2;
                Intent intent = (Intent) obj;
                Service service = (Service) ((la5) obj3).a;
                fr5 fr5Var = (fr5) service;
                if (fr5Var.a(i2)) {
                    if5Var.o.c(Integer.valueOf(i2), "Local AppMeasurementService processed last upload request. StartId");
                    if5 if5Var2 = ji5.r(service, null, null).f;
                    ji5.l(if5Var2);
                    if5Var2.o.b("Completed wakeful intent.");
                    fr5Var.b(intent);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ io5(tf5 tf5Var, int i, Exception exc, byte[] bArr, Map map) {
        this.c = tf5Var;
        this.b = i;
        this.d = exc;
        this.e = bArr;
    }
}
