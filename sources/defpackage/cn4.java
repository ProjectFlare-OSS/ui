package defpackage;

import ads_mobile_sdk.vl;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cn4 extends vl {
    public final long b() {
        int i = es0.d;
        return ((es0) a("gads:js_eng_full_load:timeout_millis", new es0(as4.G(60, gs0.SECONDS)), vl.j)).a;
    }

    public final String c() {
        return (String) a("gads:sdk_core_constants:experiment_id", "", vl.o);
    }
}
