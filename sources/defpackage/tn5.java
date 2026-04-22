package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tn5 implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ cm5 c;

    public /* synthetic */ tn5(boolean z, String str, cm5 cm5Var) {
        this.a = z;
        this.b = str;
        this.c = cm5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        int i = 0;
        boolean z = this.a;
        String str = this.b;
        cm5 cm5Var = this.c;
        String str2 = (z || !xr5.b(str, cm5Var, true, false).b) ? "not allowed" : "debug cert rejected";
        while (true) {
            if (i >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                break;
            }
            i++;
        }
        n95.j(messageDigest);
        return str2 + ": pkg=" + str + ", sha256=" + w22.f(messageDigest.digest(cm5Var.c)) + ", atk=" + z + ", ver=12451000.false";
    }
}
