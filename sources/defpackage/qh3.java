package defpackage;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qh3 {
    public final e04 a;
    public final s74 b;

    public qh3(e04 e04Var, s74 s74Var) {
        e04Var.getClass();
        s74Var.getClass();
        this.a = e04Var;
        this.b = s74Var;
    }

    public final kh3 a(kh3 kh3Var) {
        String str;
        this.b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        String string = uuidRandomUUID.toString();
        string.getClass();
        String lowerCase = is3.I(string, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (kh3Var == null || (str = kh3Var.b) == null) ? lowerCase : str;
        int i = kh3Var != null ? kh3Var.c + 1 : 0;
        this.a.getClass();
        return new kh3(lowerCase, str2, i, e04.a().b);
    }
}
