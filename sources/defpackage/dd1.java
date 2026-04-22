package defpackage;

import com.google.gson.a;
import com.google.gson.b;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dd1 implements je0 {
    public static final e72 c;
    public final a a;
    public final b b;

    static {
        Pattern pattern = e72.d;
        c = jw.o("application/json; charset=UTF-8");
    }

    public dd1(a aVar, b bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    @Override // defpackage.je0
    public final Object i(Object obj) throws IOException {
        ex exVar = new ex();
        uq1 uq1VarG = this.a.g(new OutputStreamWriter(new dx(exVar), StandardCharsets.UTF_8));
        this.b.c(uq1VarG, obj);
        uq1VarG.close();
        ly lyVarF = exVar.f(exVar.b);
        lyVarF.getClass();
        return new t53(c, lyVarF);
    }
}
