package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pc3 {
    public final qc3 a;
    public final b7 b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final m51 c = new m51(28);
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    public pc3(qc3 qc3Var, b7 b7Var) {
        this.a = qc3Var;
        this.b = b7Var;
    }

    public final void a() {
        qc3 qc3Var = this.a;
        if (((dw1) qc3Var.getLifecycle()).d != sv1.b) {
            xw.p("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                xw.p("SavedStateRegistry was already attached.");
                return;
            }
            this.b.invoke();
            qc3Var.getLifecycle().a(new m01(1, this));
            this.e = true;
        }
    }
}
