package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cm {
    public static final cm a;
    public static final cm b;
    public static final cm c;
    public static final cm d;
    public static final cm e;
    public static final /* synthetic */ cm[] f;

    static {
        cm cmVar = new cm("LEFT", 0);
        a = cmVar;
        cm cmVar2 = new cm("UP", 1);
        b = cmVar2;
        cm cmVar3 = new cm("RIGHT", 2);
        c = cmVar3;
        cm cmVar4 = new cm("DOWN", 3);
        d = cmVar4;
        cm cmVar5 = new cm("NONE", 4);
        e = cmVar5;
        f = new cm[]{cmVar, cmVar2, cmVar3, cmVar4, cmVar5};
    }

    public static cm valueOf(String str) {
        return (cm) Enum.valueOf(cm.class, str);
    }

    public static cm[] values() {
        return (cm[]) f.clone();
    }
}
