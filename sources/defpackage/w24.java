package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w24 {
    public static volatile yj0 e;
    public final j40 a;
    public final j40 b;
    public final om0 c;
    public final l35 d;

    public w24(j40 j40Var, j40 j40Var2, om0 om0Var, l35 l35Var, k24 k24Var) {
        this.a = j40Var;
        this.b = j40Var2;
        this.c = om0Var;
        this.d = l35Var;
        ((Executor) k24Var.b).execute(new yc4(1, k24Var));
    }

    public static w24 a() {
        yj0 yj0Var = e;
        if (yj0Var != null) {
            return (w24) yj0Var.f.get();
        }
        xw.p("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (w24.class) {
                try {
                    if (e == null) {
                        tu tuVar = new tu();
                        context.getClass();
                        tuVar.a = context;
                        e = tuVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final u24 c(ny nyVar) {
        byte[] bytes;
        Set setUnmodifiableSet = nyVar instanceof ny ? Collections.unmodifiableSet(ny.d) : Collections.singleton(new kw0("proto"));
        s15 s15VarA = cp.a();
        nyVar.getClass();
        s15VarA.b = "cct";
        String str = nyVar.a;
        String str2 = nyVar.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        s15VarA.c = bytes;
        return new u24(setUnmodifiableSet, s15VarA.i(), this);
    }
}
