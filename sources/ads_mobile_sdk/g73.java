package ads_mobile_sdk;

import defpackage.fj4;
import java.io.Serializable;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g73 {
    public static final Unsafe a;
    public static final Class b;
    public static final f73 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c A[PHI: r0
      0x009c: PHI (r0v19 java.lang.reflect.Field) = (r0v16 java.lang.reflect.Field), (r0v22 java.lang.reflect.Field) binds: [B:35:0x00ac, B:27:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    static {
        /*
            sun.misc.Unsafe r0 = a()
            ads_mobile_sdk.g73.a = r0
            java.lang.Class r1 = ads_mobile_sdk.jc.a()
            ads_mobile_sdk.g73.b = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r2 = d(r1)
            java.lang.Class r3 = java.lang.Integer.TYPE
            boolean r3 = d(r3)
            r4 = 1
            r5 = 0
            r6 = 0
            if (r0 != 0) goto L1e
            goto L34
        L1e:
            boolean r7 = ads_mobile_sdk.jc.b()
            if (r7 == 0) goto L36
            if (r2 == 0) goto L2c
            bk4 r2 = new bk4
            r2.<init>(r0, r4)
            goto L3b
        L2c:
            if (r3 == 0) goto L34
            bk4 r2 = new bk4
            r2.<init>(r0, r5)
            goto L3b
        L34:
            r2 = r6
            goto L3b
        L36:
            jl4 r2 = new jl4
            r2.<init>(r0)
        L3b:
            ads_mobile_sdk.g73.c = r2
            if (r2 != 0) goto L41
            r0 = r5
            goto L45
        L41:
            boolean r0 = r2.b()
        L45:
            ads_mobile_sdk.g73.d = r0
            if (r2 != 0) goto L4b
            r0 = r5
            goto L4f
        L4b:
            boolean r0 = r2.a()
        L4f:
            ads_mobile_sdk.g73.e = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = b(r0)
            long r7 = (long) r0
            ads_mobile_sdk.g73.f = r7
            java.lang.Class<boolean[]> r0 = boolean[].class
            b(r0)
            c(r0)
            java.lang.Class<int[]> r0 = int[].class
            b(r0)
            c(r0)
            java.lang.Class<long[]> r0 = long[].class
            b(r0)
            c(r0)
            java.lang.Class<float[]> r0 = float[].class
            b(r0)
            c(r0)
            java.lang.Class<double[]> r0 = double[].class
            b(r0)
            c(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            b(r0)
            c(r0)
            boolean r0 = ads_mobile_sdk.jc.b()
            java.lang.Class<java.nio.Buffer> r3 = java.nio.Buffer.class
            if (r0 == 0) goto L9e
            java.lang.String r0 = "effectiveDirectAddress"
            java.lang.reflect.Field r0 = r3.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L99
            goto L9a
        L99:
            r0 = r6
        L9a:
            if (r0 == 0) goto L9e
        L9c:
            r6 = r0
            goto Laf
        L9e:
            java.lang.String r0 = "address"
            java.lang.reflect.Field r0 = r3.getDeclaredField(r0)     // Catch: java.lang.Throwable -> La5
            goto La6
        La5:
            r0 = r6
        La6:
            if (r0 == 0) goto Laf
            java.lang.Class r3 = r0.getType()
            if (r3 != r1) goto Laf
            goto L9c
        Laf:
            if (r6 == 0) goto Lb7
            if (r2 != 0) goto Lb4
            goto Lb7
        Lb4:
            r2.a(r6)
        Lb7:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto Lc0
            goto Lc1
        Lc0:
            r4 = r5
        Lc1:
            ads_mobile_sdk.g73.g = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.g73.<clinit>():void");
    }

    public static Unsafe a() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new fj4());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(g73.class.getName()).log(Level.WARNING, "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static void b(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        f73 f73Var = c;
        int i = (((int) j) & 3) << 3;
        f73Var.a(((255 & b2) << i) | (f73Var.e(obj, j2) & (~(255 << i))), j2, obj);
    }

    public static void c(Class cls) {
        if (e) {
            c.b(cls);
        }
    }

    public static boolean d(Class cls) {
        if (!jc.b()) {
            return false;
        }
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int b(Class cls) {
        if (e) {
            return c.a(cls);
        }
        return -1;
    }

    public static byte a(Object obj, long j) {
        return (byte) ((c.e(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static void a(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        f73 f73Var = c;
        int iE = f73Var.e(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        f73Var.a(((255 & b2) << i) | (iE & (~(255 << i))), j2, obj);
    }

    public static Object a(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static void a(int i, long j, Object obj) {
        c.a(i, j, obj);
    }

    public static void a(Object obj, long j, boolean z) {
        c.a(obj, j, z);
    }

    public static void a(Object obj, long j, float f2) {
        c.a(obj, j, f2);
    }

    public static void a(Object obj, long j, double d2) {
        c.a(obj, j, d2);
    }

    public static void a(long j, Object obj, Serializable serializable) {
        c.a(j, obj, serializable);
    }

    public static void a(Throwable th) {
        Logger.getLogger(g73.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th)));
    }
}
