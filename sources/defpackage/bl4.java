package defpackage;

import ads_mobile_sdk.go;
import ads_mobile_sdk.xn;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl4 extends go {
    @Override // ads_mobile_sdk.go
    public final int a() {
        return 0;
    }

    public abstract boolean a(go goVar, int i, int i2);

    @Override // ads_mobile_sdk.go
    public final boolean b() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new xn(this);
    }
}
