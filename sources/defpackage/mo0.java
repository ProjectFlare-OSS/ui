package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mo0 extends RuntimeException {
    public final f90 a;

    public mo0(f90 f90Var) {
        this.a = f90Var;
        if (f90Var.a()) {
            return;
        }
        ArrayList arrayListN = rd.n(f90Var);
        int size = arrayListN.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
        for (int i = 0; i < size; i++) {
            stackTraceElementArr[i] = new StackTraceElement("$$compose", "m$" + ((g90) arrayListN.get(i)).a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        f90 f90Var = this.a;
        if (!f90Var.a()) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        int i = 0;
        if (f90Var.a()) {
            mx1 mx1VarI = ei4.i();
            List list = f90Var.a;
            list.getClass();
            c42 c42Var = new c42(list);
            int iA = c42Var.a();
            for (int i2 = 0; i2 < iA; i2++) {
                ((g90) c42Var.get(i2)).getClass();
            }
            mx1 mx1VarF = ei4.f(mx1VarI);
            mx1VarF.getClass();
            c42 c42Var2 = new c42(mx1VarF);
            int iA2 = c42Var2.a();
            while (i < iA2) {
                String str = (String) c42Var2.get(i);
                sb.append("\tat ");
                sb.append(str);
                sb.append('\n');
                i++;
            }
        } else {
            ArrayList arrayListN = rd.n(f90Var);
            int size = arrayListN.size();
            while (i < size) {
                g90 g90Var = (g90) arrayListN.get(i);
                sb.append("\tat $$compose.m$");
                sb.append(g90Var.a);
                sb.append("(SourceFile:1)\n");
                i++;
            }
        }
        return sb.toString();
    }
}
