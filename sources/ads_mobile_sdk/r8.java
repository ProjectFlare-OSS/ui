package ads_mobile_sdk;

import defpackage.w6;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r8 implements defpackage.x6 {
    public final w6 a;
    public final String b;
    public final int c;
    public final /* synthetic */ w6 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;

    public r8(w6 w6Var, String str, int i) {
        this.d = w6Var;
        this.e = str;
        this.f = i;
        this.a = w6Var;
        this.b = str;
        this.c = i;
    }

    @Override // defpackage.x6
    public final String getDescription() {
        return this.b;
    }

    @Override // defpackage.x6
    public final w6 getInitializationState() {
        return this.a;
    }

    @Override // defpackage.x6
    public final int getLatency() {
        return this.c;
    }

    public final String toString() {
        return "Adapter in state " + this.d + " completed in " + this.f + " with description: " + this.e;
    }
}
