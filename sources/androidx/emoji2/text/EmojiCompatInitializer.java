package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.bw1;
import defpackage.cv0;
import defpackage.dv0;
import defpackage.fv0;
import defpackage.lk1;
import defpackage.o51;
import defpackage.s15;
import defpackage.tv1;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements lk1 {
    @Override // defpackage.lk1
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.lk1
    public final Object b(Context context) {
        Object objN;
        o51 o51Var = new o51(new fv0(context, 0));
        o51Var.a = 1;
        if (cv0.k == null) {
            synchronized (cv0.j) {
                try {
                    if (cv0.k == null) {
                        cv0.k = new cv0(o51Var);
                    }
                } finally {
                }
            }
        }
        s15 s15VarQ = s15.q(context);
        s15VarQ.getClass();
        synchronized (s15.g) {
            try {
                objN = ((HashMap) s15VarQ.b).get(ProcessLifecycleInitializer.class);
                if (objN == null) {
                    objN = s15VarQ.n(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        tv1 lifecycle = ((bw1) objN).getLifecycle();
        lifecycle.a(new dv0(this, lifecycle));
        return Boolean.TRUE;
    }
}
