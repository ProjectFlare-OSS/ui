package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z53 {
    public static final z53 b;
    public static final /* synthetic */ z53[] c;
    public static final /* synthetic */ bx0 d;
    public final String a;

    static {
        z53 z53Var = new z53(0, "MAX_AD_CONTENT_RATING_UNSPECIFIED", "");
        b = z53Var;
        z53[] z53VarArr = {z53Var, new z53(1, "MAX_AD_CONTENT_RATING_G", "G"), new z53(2, "MAX_AD_CONTENT_RATING_PG", "PG"), new z53(3, "MAX_AD_CONTENT_RATING_T", "T"), new z53(4, "MAX_AD_CONTENT_RATING_MA", "MA")};
        c = z53VarArr;
        d = new bx0(z53VarArr);
    }

    public z53(int i, String str, String str2) {
        this.a = str2;
    }

    public static z53[] values() {
        return (z53[]) c.clone();
    }
}
