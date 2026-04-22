package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.bq1;
import defpackage.d55;
import defpackage.jq1;
import defpackage.ju1;
import defpackage.mq1;
import defpackage.nm4;
import defpackage.pk4;
import defpackage.uq1;
import defpackage.x34;
import defpackage.xp1;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final x34 A;
    public static final x34 B;
    public static final x34 a = new TypeAdapters$29(Class.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$1
        @Override // com.google.gson.b
        public final Object b(jq1 jq1Var) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee ".concat("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("java-lang-class-unsupported")));
        }

        @Override // com.google.gson.b
        public final void c(uq1 uq1Var, Object obj) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("java-lang-class-unsupported"));
        }
    }.a());
    public static final x34 b = new TypeAdapters$29(BitSet.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$2
        @Override // com.google.gson.b
        public final Object b(jq1 jq1Var) throws IOException {
            boolean zV;
            BitSet bitSet = new BitSet();
            jq1Var.b();
            int iF0 = jq1Var.f0();
            int i2 = 0;
            while (iF0 != 2) {
                int iQ = nm4.q(iF0);
                if (iQ == 5 || iQ == 6) {
                    int iX = jq1Var.X();
                    if (iX == 0) {
                        zV = false;
                    } else {
                        if (iX != 1) {
                            StringBuilder sbR = pk4.r(iX, "Invalid bitset value ", ", expected 0 or 1; at path ");
                            sbR.append(jq1Var.E());
                            throw new mq1(sbR.toString());
                        }
                        zV = true;
                    }
                } else {
                    if (iQ != 7) {
                        throw new mq1("Invalid bitset value type: " + nm4.t(iF0) + "; at path " + jq1Var.q());
                    }
                    zV = jq1Var.V();
                }
                if (zV) {
                    bitSet.set(i2);
                }
                i2++;
                iF0 = jq1Var.f0();
            }
            jq1Var.h();
            return bitSet;
        }

        @Override // com.google.gson.b
        public final void c(uq1 uq1Var, Object obj) throws IOException {
            BitSet bitSet = (BitSet) obj;
            uq1Var.c();
            int length = bitSet.length();
            for (int i2 = 0; i2 < length; i2++) {
                uq1Var.W(bitSet.get(i2) ? 1L : 0L);
            }
            uq1Var.h();
        }
    }.a());
    public static final com.google.gson.b c;
    public static final x34 d;
    public static final x34 e;
    public static final x34 f;
    public static final x34 g;
    public static final x34 h;
    public static final x34 i;
    public static final x34 j;
    public static final com.google.gson.b k;
    public static final x34 l;
    public static final com.google.gson.b m;
    public static final com.google.gson.b n;
    public static final com.google.gson.b o;
    public static final x34 p;
    public static final x34 q;
    public static final x34 r;
    public static final x34 s;
    public static final x34 t;
    public static final x34 u;
    public static final x34 v;
    public static final x34 w;
    public static final x34 x;
    public static final x34 y;
    public static final com.google.gson.b z;

    static {
        com.google.gson.b bVar = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$3
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                int iF0 = jq1Var.f0();
                if (iF0 != 9) {
                    return iF0 == 6 ? Boolean.valueOf(Boolean.parseBoolean(jq1Var.d0())) : Boolean.valueOf(jq1Var.V());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.X((Boolean) obj);
            }
        };
        c = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$4
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return Boolean.valueOf(jq1Var.d0());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                Boolean bool = (Boolean) obj;
                uq1Var.Z(bool == null ? "null" : bool.toString());
            }
        };
        d = new TypeAdapters$30(Boolean.TYPE, Boolean.class, bVar);
        e = new TypeAdapters$30(Byte.TYPE, Byte.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$5
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                try {
                    int iX = jq1Var.X();
                    if (iX <= 255 && iX >= -128) {
                        return Byte.valueOf((byte) iX);
                    }
                    StringBuilder sbR = pk4.r(iX, "Lossy conversion from ", " to byte; at path ");
                    sbR.append(jq1Var.E());
                    throw new mq1(sbR.toString());
                } catch (NumberFormatException e2) {
                    throw new mq1(e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                if (((Number) obj) == null) {
                    uq1Var.u();
                } else {
                    uq1Var.W(r4.byteValue());
                }
            }
        });
        f = new TypeAdapters$30(Short.TYPE, Short.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$6
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                try {
                    int iX = jq1Var.X();
                    if (iX <= 65535 && iX >= -32768) {
                        return Short.valueOf((short) iX);
                    }
                    StringBuilder sbR = pk4.r(iX, "Lossy conversion from ", " to short; at path ");
                    sbR.append(jq1Var.E());
                    throw new mq1(sbR.toString());
                } catch (NumberFormatException e2) {
                    throw new mq1(e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                if (((Number) obj) == null) {
                    uq1Var.u();
                } else {
                    uq1Var.W(r4.shortValue());
                }
            }
        });
        g = new TypeAdapters$30(Integer.TYPE, Integer.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$7
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                try {
                    return Integer.valueOf(jq1Var.X());
                } catch (NumberFormatException e2) {
                    throw new mq1(e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                if (((Number) obj) == null) {
                    uq1Var.u();
                } else {
                    uq1Var.W(r4.intValue());
                }
            }
        });
        h = new TypeAdapters$29(AtomicInteger.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$8
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) {
                try {
                    return new AtomicInteger(jq1Var.X());
                } catch (NumberFormatException e2) {
                    throw new mq1(e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.W(((AtomicInteger) obj).get());
            }
        }.a());
        i = new TypeAdapters$29(AtomicBoolean.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$9
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) {
                return new AtomicBoolean(jq1Var.V());
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.a0(((AtomicBoolean) obj).get());
            }
        }.a());
        j = new TypeAdapters$29(AtomicIntegerArray.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$10
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                ArrayList arrayList = new ArrayList();
                jq1Var.b();
                while (jq1Var.K()) {
                    try {
                        arrayList.add(Integer.valueOf(jq1Var.X()));
                    } catch (NumberFormatException e2) {
                        throw new mq1(e2);
                    }
                }
                jq1Var.h();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i2 = 0; i2 < size; i2++) {
                    atomicIntegerArray.set(i2, ((Integer) arrayList.get(i2)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.c();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i2 = 0; i2 < length; i2++) {
                    uq1Var.W(r5.get(i2));
                }
                uq1Var.h();
            }
        }.a());
        k = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$11
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                try {
                    return Long.valueOf(jq1Var.Y());
                } catch (NumberFormatException e2) {
                    throw new mq1(e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    uq1Var.u();
                } else {
                    uq1Var.W(number.longValue());
                }
            }
        };
        new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$12
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return Float.valueOf((float) jq1Var.W());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    uq1Var.u();
                    return;
                }
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(numberValueOf.floatValue());
                }
                uq1Var.Y(numberValueOf);
            }
        };
        new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$13
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return Double.valueOf(jq1Var.W());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    uq1Var.u();
                } else {
                    uq1Var.V(number.doubleValue());
                }
            }
        };
        l = new TypeAdapters$30(Character.TYPE, Character.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$14
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                String strD0 = jq1Var.d0();
                if (strD0.length() == 1) {
                    return Character.valueOf(strD0.charAt(0));
                }
                StringBuilder sbS = pk4.s("Expecting character, got: ", strD0, "; at ");
                sbS.append(jq1Var.E());
                throw new mq1(sbS.toString());
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                Character ch = (Character) obj;
                uq1Var.Z(ch == null ? null : String.valueOf(ch));
            }
        });
        com.google.gson.b bVar2 = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$15
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                int iF0 = jq1Var.f0();
                if (iF0 != 9) {
                    return iF0 == 8 ? Boolean.toString(jq1Var.V()) : jq1Var.d0();
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.Z((String) obj);
            }
        };
        m = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$16
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                String strD0 = jq1Var.d0();
                try {
                    return d55.B(strD0);
                } catch (NumberFormatException e2) {
                    StringBuilder sbS = pk4.s("Failed parsing '", strD0, "' as BigDecimal; at path ");
                    sbS.append(jq1Var.E());
                    throw new mq1(sbS.toString(), e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.Y((BigDecimal) obj);
            }
        };
        n = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$17
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                String strD0 = jq1Var.d0();
                try {
                    d55.i(strD0);
                    return new BigInteger(strD0);
                } catch (NumberFormatException e2) {
                    StringBuilder sbS = pk4.s("Failed parsing '", strD0, "' as BigInteger; at path ");
                    sbS.append(jq1Var.E());
                    throw new mq1(sbS.toString(), e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.Y((BigInteger) obj);
            }
        };
        o = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$18
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return new ju1(jq1Var.d0());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.Y((ju1) obj);
            }
        };
        p = new TypeAdapters$29(String.class, bVar2);
        q = new TypeAdapters$29(StringBuilder.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$19
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return new StringBuilder(jq1Var.d0());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                StringBuilder sb = (StringBuilder) obj;
                uq1Var.Z(sb == null ? null : sb.toString());
            }
        });
        r = new TypeAdapters$29(StringBuffer.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$20
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return new StringBuffer(jq1Var.d0());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                StringBuffer stringBuffer = (StringBuffer) obj;
                uq1Var.Z(stringBuffer == null ? null : stringBuffer.toString());
            }
        });
        s = new TypeAdapters$29(URL.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$21
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                String strD0 = jq1Var.d0();
                if (strD0.equals("null")) {
                    return null;
                }
                return new URL(strD0);
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                URL url = (URL) obj;
                uq1Var.Z(url == null ? null : url.toExternalForm());
            }
        });
        t = new TypeAdapters$29(URI.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$22
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                try {
                    String strD0 = jq1Var.d0();
                    if (strD0.equals("null")) {
                        return null;
                    }
                    return new URI(strD0);
                } catch (URISyntaxException e2) {
                    throw new bq1(e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                URI uri = (URI) obj;
                uq1Var.Z(uri == null ? null : uri.toASCIIString());
            }
        });
        final com.google.gson.b bVar3 = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$23
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return InetAddress.getByName(jq1Var.d0());
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                InetAddress inetAddress = (InetAddress) obj;
                uq1Var.Z(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        final Class<InetAddress> cls = InetAddress.class;
        u = new x34() { // from class: com.google.gson.internal.bind.TypeAdapters$32
            @Override // defpackage.x34
            public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
                final Class<?> cls2 = a44Var.a;
                if (cls.isAssignableFrom(cls2)) {
                    return new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$32.1
                        @Override // com.google.gson.b
                        public final Object b(jq1 jq1Var) {
                            Object objB = bVar3.b(jq1Var);
                            if (objB != null) {
                                Class cls3 = cls2;
                                if (!cls3.isInstance(objB)) {
                                    throw new mq1("Expected a " + cls3.getName() + " but was " + objB.getClass().getName() + "; at path " + jq1Var.E());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.b
                        public final void c(uq1 uq1Var, Object obj) {
                            bVar3.c(uq1Var, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + bVar3 + "]";
            }
        };
        v = new TypeAdapters$29(UUID.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$24
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                String strD0 = jq1Var.d0();
                try {
                    return UUID.fromString(strD0);
                } catch (IllegalArgumentException e2) {
                    StringBuilder sbS = pk4.s("Failed parsing '", strD0, "' as UUID; at path ");
                    sbS.append(jq1Var.E());
                    throw new mq1(sbS.toString(), e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                UUID uuid = (UUID) obj;
                uq1Var.Z(uuid == null ? null : uuid.toString());
            }
        });
        w = new TypeAdapters$29(Currency.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$25
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) {
                String strD0 = jq1Var.d0();
                try {
                    return Currency.getInstance(strD0);
                } catch (IllegalArgumentException e2) {
                    StringBuilder sbS = pk4.s("Failed parsing '", strD0, "' as Currency; at path ");
                    sbS.append(jq1Var.E());
                    throw new mq1(sbS.toString(), e2);
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                uq1Var.Z(((Currency) obj).getCurrencyCode());
            }
        }.a());
        final com.google.gson.b bVar4 = new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$26
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                int iX;
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                jq1Var.c();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (jq1Var.f0() == 4) {
                        jq1Var.n();
                        return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
                    }
                    String strZ = jq1Var.Z();
                    iX = jq1Var.X();
                    strZ.getClass();
                    switch (strZ) {
                        case "dayOfMonth":
                            i4 = iX;
                            break;
                        case "minute":
                            i6 = iX;
                            break;
                        case "second":
                            i7 = iX;
                            break;
                        case "year":
                            i2 = iX;
                            break;
                        case "month":
                            i3 = iX;
                            break;
                        case "hourOfDay":
                            i5 = iX;
                            break;
                    }
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                if (((Calendar) obj) == null) {
                    uq1Var.u();
                    return;
                }
                uq1Var.d();
                uq1Var.p("year");
                uq1Var.W(r4.get(1));
                uq1Var.p("month");
                uq1Var.W(r4.get(2));
                uq1Var.p("dayOfMonth");
                uq1Var.W(r4.get(5));
                uq1Var.p("hourOfDay");
                uq1Var.W(r4.get(11));
                uq1Var.p("minute");
                uq1Var.W(r4.get(12));
                uq1Var.p("second");
                uq1Var.W(r4.get(13));
                uq1Var.n();
            }
        };
        x = new x34() { // from class: com.google.gson.internal.bind.TypeAdapters$31
            @Override // defpackage.x34
            public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
                Class cls2 = a44Var.a;
                if (cls2 == Calendar.class || cls2 == GregorianCalendar.class) {
                    return bVar4;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + bVar4 + "]";
            }
        };
        y = new TypeAdapters$29(Locale.class, new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$27
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() == 9) {
                    jq1Var.b0();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(jq1Var.d0(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                Locale locale = (Locale) obj;
                uq1Var.Z(locale == null ? null : locale.toString());
            }
        });
        final JsonElementTypeAdapter jsonElementTypeAdapter = JsonElementTypeAdapter.a;
        z = jsonElementTypeAdapter;
        final Class<xp1> cls2 = xp1.class;
        A = new x34() { // from class: com.google.gson.internal.bind.TypeAdapters$32
            @Override // defpackage.x34
            public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
                final Class cls22 = a44Var.a;
                if (cls2.isAssignableFrom(cls22)) {
                    return new com.google.gson.b() { // from class: com.google.gson.internal.bind.TypeAdapters$32.1
                        @Override // com.google.gson.b
                        public final Object b(jq1 jq1Var) {
                            Object objB = jsonElementTypeAdapter.b(jq1Var);
                            if (objB != null) {
                                Class cls3 = cls22;
                                if (!cls3.isInstance(objB)) {
                                    throw new mq1("Expected a " + cls3.getName() + " but was " + objB.getClass().getName() + "; at path " + jq1Var.E());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.b
                        public final void c(uq1 uq1Var, Object obj) {
                            jsonElementTypeAdapter.c(uq1Var, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + jsonElementTypeAdapter + "]";
            }
        };
        B = EnumTypeAdapter.d;
    }

    public static x34 a(Class cls, com.google.gson.b bVar) {
        return new TypeAdapters$29(cls, bVar);
    }

    public static x34 b(Class cls, Class cls2, com.google.gson.b bVar) {
        return new TypeAdapters$30(cls, cls2, bVar);
    }
}
