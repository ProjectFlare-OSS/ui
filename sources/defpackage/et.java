package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class et {
    public static final et a;
    public static final et b;
    public static final et c;
    public static final et d;
    public static final et e;
    public static final /* synthetic */ et[] f;

    static {
        et etVar = new et("UNKNOWN", 0);
        a = etVar;
        et etVar2 = new et("UNPURCHASED", 1);
        b = etVar2;
        et etVar3 = new et("PENDING", 2);
        c = etVar3;
        et etVar4 = new et("PURCHASED", 3);
        d = etVar4;
        et etVar5 = new et("PURCHASED_AND_ACKNOWLEDGED", 4);
        e = etVar5;
        f = new et[]{etVar, etVar2, etVar3, etVar4, etVar5};
    }

    public static et valueOf(String str) {
        return (et) Enum.valueOf(et.class, str);
    }

    public static et[] values() {
        return (et[]) f.clone();
    }
}
