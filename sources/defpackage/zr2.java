package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zr2 extends as2 implements fa0 {
    public static final zr2 d = new zr2(c34.e, 0);

    public final zr2 b(xy2 xy2Var, y74 y74Var) {
        y75 y75VarU = this.a.u(xy2Var, xy2Var.hashCode(), 0, y74Var);
        return y75VarU == null ? this : new zr2((c34) y75VarU.c, this.b + y75VarU.b);
    }

    @Override // defpackage.as2, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof xy2) {
            return super.containsKey((xy2) obj);
        }
        return false;
    }

    @Override // defpackage.as2, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof y74) {
            return super.containsValue((y74) obj);
        }
        return false;
    }

    @Override // defpackage.as2, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof xy2) {
            return (y74) super.get((xy2) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof xy2) ? obj2 : (y74) super.getOrDefault((xy2) obj, (y74) obj2);
    }
}
