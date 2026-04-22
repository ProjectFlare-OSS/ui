package ads_mobile_sdk;

import defpackage.y73;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ni2 implements y73 {
    public final int a;
    public final String b;

    public ni2(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.y73
    public final int getAmount() {
        return this.a;
    }

    @Override // defpackage.y73
    public final String getType() {
        return this.b;
    }
}
