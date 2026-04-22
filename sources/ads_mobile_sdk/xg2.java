package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xg2 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ ch2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg2(ch2 ch2Var) {
        super(0);
        this.a = ch2Var;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        defpackage.fq1 fq1Var = this.a.t;
        if (fq1Var == null) {
            defpackage.um1.w("signalJson");
            throw null;
        }
        return "Ad Request Signals: " + fq1Var;
    }
}
