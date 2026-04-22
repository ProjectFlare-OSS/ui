package defpackage;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ed1 implements GenericArrayType, Serializable {
    public final Type a;

    public ed1(Type type) {
        Objects.requireNonNull(type);
        this.a = sg0.k(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && sg0.u(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return sg0.f0(this.a) + "[]";
    }
}
