package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hg4 {
    public final void a(zi2 zi2Var) {
        List listSingletonList = Collections.singletonList(zi2Var);
        ig4 ig4Var = (ig4) this;
        if (listSingletonList.isEmpty()) {
            xw.l("enqueue needs at least one WorkRequest.");
            return;
        }
        zf4 zf4Var = new zf4(ig4Var, listSingletonList);
        if (zf4Var.e) {
            g02.e().h(zf4.f, s82.q("Already enqueued work ids (", TextUtils.join(", ", zf4Var.c), ")"), new Throwable[0]);
        } else {
            ig4Var.d.o(new xw0(zf4Var));
        }
    }
}
