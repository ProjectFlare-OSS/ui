package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d40 {
    public static final d40 a;
    public static final /* synthetic */ d40[] b;

    /* JADX INFO: Fake field, exist only in values array */
    d40 EF0;

    static {
        d40 d40Var = new d40("UNKNOWN", 0);
        d40 d40Var2 = new d40("ANDROID_FIREBASE", 1);
        a = d40Var2;
        b = new d40[]{d40Var, d40Var2};
    }

    public static d40 valueOf(String str) {
        return (d40) Enum.valueOf(d40.class, str);
    }

    public static d40[] values() {
        return (d40[]) b.clone();
    }
}
