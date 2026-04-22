package androidx.work;

import android.content.Context;
import defpackage.g02;
import defpackage.ig4;
import defpackage.li3;
import defpackage.lk1;
import defpackage.xm5;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements lk1 {
    public static final String a = g02.g("WrkMgrInitializer");

    @Override // defpackage.lk1
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.lk1
    public final Object b(Context context) {
        g02.e().b(a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        ig4.c(context, new li3(new xm5(20)));
        return ig4.b(context);
    }
}
