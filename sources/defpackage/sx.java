package defpackage;

import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sx {
    public long a;

    public rk3 a(Process process) {
        try {
            rk3 rk3Var = new rk3(this, process);
            synchronized (w22.class) {
                if (w22.b) {
                    rk3[] rk3VarArr = w22.a;
                    synchronized (rk3VarArr) {
                        rk3VarArr[0] = rk3Var;
                    }
                }
            }
            return rk3Var;
        } catch (IOException e) {
            throw new qf2("Unable to create a shell!", e);
        }
    }

    public rk3 b(String... strArr) {
        try {
            TextUtils.join(" ", strArr);
            return a(Runtime.getRuntime().exec(strArr));
        } catch (IOException e) {
            throw new qf2("Unable to create a shell!", e);
        }
    }
}
