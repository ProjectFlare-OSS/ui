package defpackage;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gd1 implements WildcardType, Serializable {
    public final Type a;
    public final Type b;

    public gd1(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            xw.l("At most one lower bound is supported");
            throw null;
        }
        if (typeArr.length != 1) {
            xw.l("Exactly one upper bound must be specified");
            throw null;
        }
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            sg0.n(typeArr[0]);
            this.b = null;
            this.a = sg0.k(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        sg0.n(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            xw.l("When lower bound is specified, upper bound must be Object");
            throw null;
        }
        this.b = sg0.k(typeArr2[0]);
        this.a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && sg0.u(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.b;
        return type != null ? new Type[]{type} : sg0.e;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.a};
    }

    public final int hashCode() {
        Type type = this.b;
        return (this.a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.b;
        if (type != null) {
            return "? super " + sg0.f0(type);
        }
        Type type2 = this.a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + sg0.f0(type2);
    }
}
