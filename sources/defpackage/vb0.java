package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vb0 extends h22 {
    public final /* synthetic */ int h = 1;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb0(ph5 ph5Var) {
        super(20);
        this.i = ph5Var;
    }

    @Override // defpackage.h22
    public final Object c(Object obj) throws Throwable {
        LinkedHashMap linkedHashMap;
        switch (this.h) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return ((wb0) this.i).a.R(str);
            default:
                String str2 = (String) obj;
                n95.g(str2);
                ph5 ph5Var = (ph5) this.i;
                ph5Var.q();
                n95.g(str2);
                s45 s45Var = ph5Var.c.c;
                ut5.T(s45Var);
                x24 x24VarV0 = s45Var.v0(str2);
                if (x24VarV0 == null) {
                    return null;
                }
                if5 if5Var = ((ji5) ph5Var.b).f;
                ji5.l(if5Var);
                if5Var.o.c(str2, "Populate EES config from database on cache miss. appId");
                ph5Var.x(str2, ph5Var.y(str2, (byte[]) x24VarV0.b));
                vb0 vb0Var = ph5Var.k;
                synchronized (((m51) vb0Var.g)) {
                    Set setEntrySet = ((LinkedHashMap) ((wa1) vb0Var.f).b).entrySet();
                    setEntrySet.getClass();
                    linkedHashMap = new LinkedHashMap(setEntrySet.size());
                    Set<Map.Entry> setEntrySet2 = ((LinkedHashMap) ((wa1) vb0Var.f).b).entrySet();
                    setEntrySet2.getClass();
                    for (Map.Entry entry : setEntrySet2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                        break;
                    }
                }
                return (y65) linkedHashMap.get(str2);
        }
    }

    @Override // defpackage.h22
    public void d(Object obj, Object obj2, Object obj3) throws Exception {
        switch (this.h) {
            case 0:
                ((String) obj).getClass();
                ((rb3) obj2).close();
                break;
            default:
                super.d(obj, obj2, obj3);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb0(wb0 wb0Var) {
        super(25);
        this.i = wb0Var;
    }
}
