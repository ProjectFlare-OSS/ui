package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class on1 {
    public final defpackage.fq1 a;
    public final defpackage.fq1 b;
    public final defpackage.fq1 c;
    public final defpackage.fq1 d;
    public final defpackage.fq1 e;

    public on1(defpackage.fq1 fq1Var, defpackage.fq1 fq1Var2, defpackage.fq1 fq1Var3, defpackage.fq1 fq1Var4, defpackage.fq1 fq1Var5) {
        fq1Var.getClass();
        fq1Var2.getClass();
        fq1Var3.getClass();
        fq1Var4.getClass();
        fq1Var5.getClass();
        this.a = fq1Var;
        this.b = fq1Var2;
        this.c = fq1Var3;
        this.d = fq1Var4;
        this.e = fq1Var5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on1)) {
            return false;
        }
        on1 on1Var = (on1) obj;
        return defpackage.um1.d(this.a, on1Var.a) && defpackage.um1.d(this.b, on1Var.b) && defpackage.um1.d(this.c, on1Var.c) && defpackage.um1.d(this.d, on1Var.d) && defpackage.um1.d(this.e, on1Var.e);
    }

    public final int hashCode() {
        return this.e.a.hashCode() + ((this.d.a.hashCode() + ((this.c.a.hashCode() + ((this.b.a.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NativeAdSignals(assetViewsSignal=" + this.a + ", nativeAdViewSignal=" + this.b + ", scrollViewSignal=" + this.c + ", lockScreenSignal=" + this.d + ", adScreenSignal=" + this.e + ")";
    }
}
