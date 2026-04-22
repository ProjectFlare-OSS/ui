package ads_mobile_sdk;

import defpackage.kn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum kn implements kn4 {
    UNKNOWN(0),
    COLLECTED_BIDDING_SIGNAL(1);

    public final int a;

    kn(int i) {
        this.a = i;
    }

    @Override // defpackage.kn4
    public final int getNumber() {
        return this.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + kn.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.a + " name=" + name() + '>';
    }
}
