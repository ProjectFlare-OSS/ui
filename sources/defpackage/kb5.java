package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kb5 extends mb5 {
    public final /* synthetic */ Long e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Bundle h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ gc5 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb5(gc5 gc5Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(gc5Var, true);
        this.e = l;
        this.f = str;
        this.g = str2;
        this.h = bundle;
        this.i = z;
        this.j = z2;
        this.k = gc5Var;
    }

    @Override // defpackage.mb5
    public final void a() {
        Long l = this.e;
        long jLongValue = l == null ? this.a : l.longValue();
        g85 g85Var = this.k.g;
        n95.j(g85Var);
        g85Var.logEvent(this.f, this.g, this.h, this.i, this.j, jLongValue);
    }
}
