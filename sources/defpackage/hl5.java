package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hl5 {
    public final Context a;
    public final Boolean b;
    public final long c;
    public final s95 d;
    public final boolean e;
    public final Long f;
    public final String g;

    public hl5(Context context, s95 s95Var, Long l) {
        this.e = true;
        n95.j(context);
        Context applicationContext = context.getApplicationContext();
        n95.j(applicationContext);
        this.a = applicationContext;
        this.f = l;
        if (s95Var != null) {
            this.d = s95Var;
            this.e = s95Var.h;
            this.c = s95Var.g;
            this.g = s95Var.j;
            Bundle bundle = s95Var.i;
            if (bundle != null) {
                this.b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
