package ads_mobile_sdk;

import defpackage.ez4;
import defpackage.tk3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xn extends ez4 {
    public int a = 0;
    public final int b;
    public final /* synthetic */ go c;

    public xn(go goVar) {
        this.c = goVar;
        this.b = goVar.size();
    }

    @Override // defpackage.ok4
    public final byte a() {
        int i = this.a;
        if (i < this.b) {
            this.a = i + 1;
            return this.c.b(i);
        }
        tk3.h();
        return (byte) 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }
}
