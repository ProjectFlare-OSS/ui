package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ev1 extends sp2 {
    public final String a;
    public final ol2 b;

    public ev1(String str, ol2 ol2Var) {
        this.a = str;
        this.b = ol2Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.b != ol2.RAW;
    }

    public final String toString() {
        int iOrdinal = this.b.ordinal();
        return s82.r("(typeUrl=", this.a, ", outputPrefixType=", iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }
}
