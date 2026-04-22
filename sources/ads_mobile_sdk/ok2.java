package ads_mobile_sdk;

import defpackage.bl4;
import defpackage.tk3;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ok2 implements Iterator {
    public final ArrayDeque a;
    public bl4 b;

    public ok2(go goVar) {
        if (!(goVar instanceof pk2)) {
            this.a = null;
            this.b = (bl4) goVar;
            return;
        }
        pk2 pk2Var = (pk2) goVar;
        ArrayDeque arrayDeque = new ArrayDeque(pk2Var.a());
        this.a = arrayDeque;
        arrayDeque.push(pk2Var);
        this.b = a(pk2Var.e);
    }

    public final bl4 a(go goVar) {
        while (goVar instanceof pk2) {
            pk2 pk2Var = (pk2) goVar;
            this.a.push(pk2Var);
            goVar = pk2Var.e;
        }
        return (bl4) goVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bl4 next() {
        bl4 bl4Var = this.b;
        bl4 bl4Var2 = null;
        if (bl4Var == null) {
            tk3.h();
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque = this.a;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                bl4 bl4VarA = a(((pk2) this.a.pop()).f);
                if (bl4VarA.size() != 0) {
                    bl4Var2 = bl4VarA;
                    break;
                }
            } else {
                break;
            }
        }
        this.b = bl4Var2;
        return bl4Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
