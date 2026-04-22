package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uy2 implements vg2 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final hz0 g;
    public static final hz0 h;
    public static final rp1 i;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ug2 d;
    public final vy2 e = new vy2(this);

    static {
        pm pmVar = new pm(1);
        HashMap map = new HashMap();
        map.put(oy2.class, pmVar);
        g = new hz0("key", Collections.unmodifiableMap(new HashMap(map)));
        pm pmVar2 = new pm(2);
        HashMap map2 = new HashMap();
        map2.put(oy2.class, pmVar2);
        h = new hz0("value", Collections.unmodifiableMap(new HashMap(map2)));
        i = new rp1(1);
    }

    public uy2(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, ug2 ug2Var) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = ug2Var;
    }

    public static int k(hz0 hz0Var) {
        oy2 oy2Var = (oy2) ((Annotation) hz0Var.b.get(oy2.class));
        if (oy2Var != null) {
            return oy2Var.tag();
        }
        throw new lw0("Field has no @Protobuf config");
    }

    @Override // defpackage.vg2
    public final vg2 a(hz0 hz0Var, Object obj) {
        i(hz0Var, obj, true);
        return this;
    }

    public final void b(hz0 hz0Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return;
        }
        l((k(hz0Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(hz0 hz0Var, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        oy2 oy2Var = (oy2) ((Annotation) hz0Var.b.get(oy2.class));
        if (oy2Var == null) {
            throw new lw0("Field has no @Protobuf config");
        }
        int iOrdinal = oy2Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            l(oy2Var.tag() << 3);
            l(i2);
        } else if (iOrdinal == 1) {
            l(oy2Var.tag() << 3);
            l((i2 << 1) ^ (i2 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            l((oy2Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i2).array());
        }
    }

    @Override // defpackage.vg2
    public final vg2 d(hz0 hz0Var, boolean z) {
        c(hz0Var, z ? 1 : 0, true);
        return this;
    }

    @Override // defpackage.vg2
    public final vg2 e(hz0 hz0Var, int i2) {
        c(hz0Var, i2, true);
        return this;
    }

    @Override // defpackage.vg2
    public final vg2 f(hz0 hz0Var, double d) throws IOException {
        b(hz0Var, d, true);
        return this;
    }

    @Override // defpackage.vg2
    public final vg2 g(hz0 hz0Var, long j) throws IOException {
        h(hz0Var, j, true);
        return this;
    }

    public final void h(hz0 hz0Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        oy2 oy2Var = (oy2) ((Annotation) hz0Var.b.get(oy2.class));
        if (oy2Var == null) {
            throw new lw0("Field has no @Protobuf config");
        }
        int iOrdinal = oy2Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            l(oy2Var.tag() << 3);
            m(j);
        } else if (iOrdinal == 1) {
            l(oy2Var.tag() << 3);
            m((j >> 63) ^ (j << 1));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            l((oy2Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(hz0 hz0Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            l((k(hz0Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            l(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                i(hz0Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(i, hz0Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            b(hz0Var, ((Double) obj).doubleValue(), z);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            l((k(hz0Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            h(hz0Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            c(hz0Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            l((k(hz0Var) << 3) | 2);
            l(bArr.length);
            this.a.write(bArr);
            return;
        }
        ug2 ug2Var = (ug2) this.b.get(obj.getClass());
        if (ug2Var != null) {
            j(ug2Var, hz0Var, obj, z);
            return;
        }
        w74 w74Var = (w74) this.c.get(obj.getClass());
        if (w74Var != null) {
            vy2 vy2Var = this.e;
            vy2Var.a = false;
            vy2Var.c = hz0Var;
            vy2Var.b = z;
            w74Var.encode(obj, vy2Var);
            return;
        }
        if (obj instanceof a02) {
            c(hz0Var, ((a02) obj).a, true);
        } else if (obj instanceof Enum) {
            c(hz0Var, ((Enum) obj).ordinal(), true);
        } else {
            j(this.d, hz0Var, obj, z);
        }
    }

    public final void j(ug2 ug2Var, hz0 hz0Var, Object obj, boolean z) throws IOException {
        jv1 jv1Var = new jv1();
        jv1Var.a = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = jv1Var;
            try {
                ug2Var.encode(obj, this);
                this.a = outputStream;
                long j = jv1Var.a;
                jv1Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(hz0Var) << 3) | 2);
                m(j);
                ug2Var.encode(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                jv1Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2 & 127);
                return;
            } else {
                outputStream.write((i2 & 127) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                i2 >>>= 7;
            }
        }
    }

    public final void m(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                j >>>= 7;
            }
        }
    }
}
