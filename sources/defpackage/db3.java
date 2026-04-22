package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class db3 {
    public static final db3 a;
    public static final db3 b;
    public static final db3 c;
    public static final /* synthetic */ db3[] d;

    static {
        db3 db3Var = new db3("On", 0);
        a = db3Var;
        db3 db3Var2 = new db3("Off", 1);
        b = db3Var2;
        db3 db3Var3 = new db3("Auto", 2);
        c = db3Var3;
        d = new db3[]{db3Var, db3Var2, db3Var3};
    }

    public static db3 valueOf(String str) {
        return (db3) Enum.valueOf(db3.class, str);
    }

    public static db3[] values() {
        return (db3[]) d.clone();
    }
}
