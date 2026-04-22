package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f75 {
    public static final f75 a;
    public static final /* synthetic */ f75[] b;

    /* JADX INFO: Fake field, exist only in values array */
    f75 EF0;

    static {
        f75 f75Var = new f75("DEBUG_PARAM_UNKNOWN", 0);
        f75 f75Var2 = new f75("ALWAYS_SHOW", 1);
        f75 f75Var3 = new f75("GEO_OVERRIDE_EEA", 2);
        f75 f75Var4 = new f75("GEO_OVERRIDE_REGULATED_US_STATE", 3);
        f75 f75Var5 = new f75("GEO_OVERRIDE_OTHER", 4);
        f75 f75Var6 = new f75("GEO_OVERRIDE_NON_EEA", 5);
        f75 f75Var7 = new f75("PREVIEWING_DEBUG_MESSAGES", 6);
        a = f75Var7;
        b = new f75[]{f75Var, f75Var2, f75Var3, f75Var4, f75Var5, f75Var6, f75Var7, new f75("GEO_OVERRIDE_USFL", 7)};
    }

    public static f75[] values() {
        return (f75[]) b.clone();
    }
}
