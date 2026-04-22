package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ch {
    public static final ch a;
    public static final ch b;
    public static final ch c;
    public static final ch d;
    public static final ch e;
    public static final ch f;
    public static final ch g;
    public static final /* synthetic */ ch[] h;

    static {
        ch chVar = new ch("Paragraph", 0);
        a = chVar;
        ch chVar2 = new ch("Span", 1);
        b = chVar2;
        ch chVar3 = new ch("VerbatimTts", 2);
        c = chVar3;
        ch chVar4 = new ch("Url", 3);
        d = chVar4;
        ch chVar5 = new ch("Link", 4);
        e = chVar5;
        ch chVar6 = new ch("Clickable", 5);
        f = chVar6;
        ch chVar7 = new ch("String", 6);
        g = chVar7;
        h = new ch[]{chVar, chVar2, chVar3, chVar4, chVar5, chVar6, chVar7};
    }

    public static ch valueOf(String str) {
        return (ch) Enum.valueOf(ch.class, str);
    }

    public static ch[] values() {
        return (ch[]) h.clone();
    }
}
