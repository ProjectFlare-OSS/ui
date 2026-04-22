package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zt {
    public int a;
    public int b;
    public String c;

    public static yt a() {
        yt ytVar = new yt();
        ytVar.b = 0;
        ytVar.c = "";
        return ytVar;
    }

    public final String toString() {
        int i = this.a;
        int i2 = z65.a;
        k75 k75Var = z45.c;
        Integer numValueOf = Integer.valueOf(i);
        return "Response Code: " + (!k75Var.containsKey(numValueOf) ? z45.RESPONSE_CODE_UNSPECIFIED : (z45) k75Var.get(numValueOf)).toString() + ", Debug Message: " + this.c;
    }
}
