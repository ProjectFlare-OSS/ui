package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import defpackage.a44;
import defpackage.bq1;
import defpackage.e02;
import defpackage.eq1;
import defpackage.jq1;
import defpackage.ju1;
import defpackage.l61;
import defpackage.mq1;
import defpackage.oq1;
import defpackage.qq1;
import defpackage.rl5;
import defpackage.uq1;
import defpackage.w22;
import defpackage.x22;
import defpackage.x34;
import defpackage.xp1;
import defpackage.zz0;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final l61 h = l61.d;
    public static final int i = 1;
    public static final int j = 1;
    public static final int k = 2;
    public final ThreadLocal a;
    public final ConcurrentHashMap b;
    public final rl5 c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List e;
    public final boolean f;
    public final l61 g;

    public a(Excluder excluder, int i2, Map map, boolean z, l61 l61Var, boolean z2, int i3, List list, int i4, int i5, List list2) {
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        rl5 rl5Var = new rl5(map, z2, list2, 2);
        this.c = rl5Var;
        this.f = z;
        this.g = l61Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.internal.bind.b.A);
        arrayList.add(ObjectTypeAdapter.d(i4));
        arrayList.add(excluder);
        arrayList.addAll(list);
        arrayList.add(com.google.gson.internal.bind.b.p);
        arrayList.add(com.google.gson.internal.bind.b.g);
        arrayList.add(com.google.gson.internal.bind.b.d);
        arrayList.add(com.google.gson.internal.bind.b.e);
        arrayList.add(com.google.gson.internal.bind.b.f);
        final b bVar = i3 == 1 ? com.google.gson.internal.bind.b.k : new b() { // from class: com.google.gson.Gson$3
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return Long.valueOf(jq1Var.Y());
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
                    uq1Var.Z(number.toString());
                }
            }
        };
        arrayList.add(com.google.gson.internal.bind.b.b(Long.TYPE, Long.class, bVar));
        arrayList.add(com.google.gson.internal.bind.b.b(Double.TYPE, Double.class, new Gson$1()));
        arrayList.add(com.google.gson.internal.bind.b.b(Float.TYPE, Float.class, new Gson$2()));
        arrayList.add(i5 == 2 ? NumberTypeAdapter.b : NumberTypeAdapter.d(i5));
        arrayList.add(com.google.gson.internal.bind.b.h);
        arrayList.add(com.google.gson.internal.bind.b.i);
        arrayList.add(com.google.gson.internal.bind.b.a(AtomicLong.class, new b() { // from class: com.google.gson.Gson$4
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) {
                return new AtomicLong(((Number) bVar.b(jq1Var)).longValue());
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) {
                bVar.c(uq1Var, Long.valueOf(((AtomicLong) obj).get()));
            }
        }.a()));
        arrayList.add(com.google.gson.internal.bind.b.a(AtomicLongArray.class, new b() { // from class: com.google.gson.Gson$5
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                jq1Var.b();
                while (jq1Var.K()) {
                    arrayList2.add(Long.valueOf(((Number) bVar.b(jq1Var)).longValue()));
                }
                jq1Var.h();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicLongArray.set(i6, ((Long) arrayList2.get(i6)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                uq1Var.c();
                int length = atomicLongArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    bVar.c(uq1Var, Long.valueOf(atomicLongArray.get(i6)));
                }
                uq1Var.h();
            }
        }.a()));
        arrayList.add(com.google.gson.internal.bind.b.j);
        arrayList.add(com.google.gson.internal.bind.b.l);
        arrayList.add(com.google.gson.internal.bind.b.q);
        arrayList.add(com.google.gson.internal.bind.b.r);
        arrayList.add(com.google.gson.internal.bind.b.a(BigDecimal.class, com.google.gson.internal.bind.b.m));
        arrayList.add(com.google.gson.internal.bind.b.a(BigInteger.class, com.google.gson.internal.bind.b.n));
        arrayList.add(com.google.gson.internal.bind.b.a(ju1.class, com.google.gson.internal.bind.b.o));
        arrayList.add(com.google.gson.internal.bind.b.s);
        arrayList.add(com.google.gson.internal.bind.b.t);
        arrayList.add(com.google.gson.internal.bind.b.v);
        arrayList.add(com.google.gson.internal.bind.b.w);
        arrayList.add(com.google.gson.internal.bind.b.y);
        arrayList.add(com.google.gson.internal.bind.b.u);
        arrayList.add(com.google.gson.internal.bind.b.b);
        arrayList.add(DefaultDateTypeAdapter.c);
        arrayList.add(com.google.gson.internal.bind.b.x);
        if (com.google.gson.internal.sql.a.a) {
            arrayList.add(com.google.gson.internal.sql.a.e);
            arrayList.add(com.google.gson.internal.sql.a.d);
            arrayList.add(com.google.gson.internal.sql.a.f);
        }
        arrayList.add(ArrayTypeAdapter.c);
        arrayList.add(com.google.gson.internal.bind.b.a);
        arrayList.add(new CollectionTypeAdapterFactory(rl5Var));
        arrayList.add(new MapTypeAdapterFactory(rl5Var));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(rl5Var);
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(com.google.gson.internal.bind.b.B);
        arrayList.add(new ReflectiveTypeAdapterFactory(rl5Var, i2, excluder, jsonAdapterAnnotationTypeAdapterFactory, list2));
        this.e = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(xp1 xp1Var, Class cls) {
        a44 a44Var = new a44(cls);
        if (xp1Var == null) {
            return null;
        }
        oq1 oq1Var = new oq1(oq1.t);
        oq1Var.p = new Object[32];
        oq1Var.q = 0;
        oq1Var.r = new String[32];
        oq1Var.s = new int[32];
        oq1Var.v0(xp1Var);
        return c(oq1Var, a44Var);
    }

    public final Object c(jq1 jq1Var, a44 a44Var) {
        int i2 = jq1Var.o;
        boolean z = true;
        if (i2 == 2) {
            jq1Var.o = 1;
        }
        try {
            try {
                try {
                    try {
                        try {
                            jq1Var.f0();
                            z = false;
                            b bVarE = e(a44Var);
                            Class cls = a44Var.a;
                            Object objB = bVarE.b(jq1Var);
                            Class clsY = w22.y(cls);
                            if (objB != null && !clsY.isInstance(objB)) {
                                throw new ClassCastException("Type adapter '" + bVarE + "' returned wrong type; requested " + cls + " but got instance of " + objB.getClass() + "\nVerify that the adapter was registered for the correct type.");
                            }
                            return objB;
                        } catch (IOException e) {
                            throw new mq1(e);
                        }
                    } catch (IllegalStateException e2) {
                        throw new mq1(e2);
                    }
                } catch (EOFException e3) {
                    if (!z) {
                        throw new mq1(e3);
                    }
                    jq1Var.i0(i2);
                    return null;
                }
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.13.2): " + e4.getMessage(), e4);
            }
        } finally {
            jq1Var.i0(i2);
        }
    }

    public final Object d(String str, a44 a44Var) {
        if (str == null) {
            return null;
        }
        jq1 jq1Var = new jq1(new StringReader(str));
        jq1Var.i0(2);
        Object objC = c(jq1Var, a44Var);
        if (objC != null) {
            try {
                if (jq1Var.f0() != 10) {
                    throw new mq1("JSON document was not fully consumed.");
                }
            } catch (x22 e) {
                throw new mq1(e);
            } catch (IOException e2) {
                throw new bq1(e2);
            }
        }
        return objC;
    }

    public final b e(a44 a44Var) {
        boolean z;
        Objects.requireNonNull(a44Var, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.b;
        b bVar = (b) concurrentHashMap.get(a44Var);
        if (bVar != null) {
            return bVar;
        }
        ThreadLocal threadLocal = this.a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            b bVar2 = (b) map.get(a44Var);
            if (bVar2 != null) {
                return bVar2;
            }
            z = false;
        }
        try {
            Gson$FutureTypeAdapter gson$FutureTypeAdapter = new Gson$FutureTypeAdapter();
            map.put(a44Var, gson$FutureTypeAdapter);
            Iterator it = this.e.iterator();
            b bVarA = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                bVarA = ((x34) it.next()).a(this, a44Var);
                if (bVarA != null) {
                    if (gson$FutureTypeAdapter.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    gson$FutureTypeAdapter.a = bVarA;
                    map.put(a44Var, bVarA);
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (bVarA == null) {
                zz0.p(a44Var, "GSON (2.13.2) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return bVarA;
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.b f(defpackage.x34 r8, defpackage.a44 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "skipPast must not be null"
            java.util.Objects.requireNonNull(r8, r0)
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r9, r0)
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r0 = r7.d
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap r1 = r0.b
            x34 r2 = com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory.c
            r3 = 1
            if (r8 != r2) goto L17
            goto L58
        L17:
            java.lang.Class r2 = r9.a
            java.lang.Object r4 = r1.get(r2)
            x34 r4 = (defpackage.x34) r4
            if (r4 == 0) goto L24
            if (r4 != r8) goto L59
            goto L58
        L24:
            java.lang.Class<op1> r4 = defpackage.op1.class
            java.lang.annotation.Annotation r4 = r2.getAnnotation(r4)
            op1 r4 = (defpackage.op1) r4
            if (r4 != 0) goto L2f
            goto L59
        L2f:
            java.lang.Class r4 = r4.value()
            java.lang.Class<x34> r5 = defpackage.x34.class
            boolean r5 = r5.isAssignableFrom(r4)
            if (r5 != 0) goto L3c
            goto L59
        L3c:
            rl5 r5 = r0.a
            a44 r6 = new a44
            r6.<init>(r4)
            tg2 r4 = r5.b(r6, r3)
            java.lang.Object r4 = r4.h()
            x34 r4 = (defpackage.x34) r4
            java.lang.Object r1 = r1.putIfAbsent(r2, r4)
            x34 r1 = (defpackage.x34) r1
            if (r1 == 0) goto L56
            r4 = r1
        L56:
            if (r4 != r8) goto L59
        L58:
            r8 = r0
        L59:
            java.util.List r0 = r7.e
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L60:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r0.next()
            x34 r2 = (defpackage.x34) r2
            if (r1 != 0) goto L72
            if (r2 != r8) goto L60
            r1 = r3
            goto L60
        L72:
            com.google.gson.b r2 = r2.a(r7, r9)
            if (r2 == 0) goto L60
            return r2
        L79:
            if (r1 != 0) goto L80
            com.google.gson.b r7 = r7.e(r9)
            return r7
        L80:
            java.lang.String r7 = "GSON cannot serialize or deserialize "
            defpackage.zz0.p(r9, r7)
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.a.f(x34, a44):com.google.gson.b");
    }

    public final uq1 g(Writer writer) {
        uq1 uq1Var = new uq1(writer);
        uq1Var.K(this.g);
        uq1Var.i = this.f;
        uq1Var.M(2);
        uq1Var.k = false;
        return uq1Var;
    }

    public final String h(xp1 xp1Var) {
        StringBuilder sb = new StringBuilder();
        try {
            j(xp1Var, g(new e02(sb)));
            return sb.toString();
        } catch (IOException e) {
            throw new bq1(e);
        }
    }

    public final String i(Object obj) {
        if (obj == null) {
            return h(eq1.a);
        }
        Class<?> cls = obj.getClass();
        StringBuilder sb = new StringBuilder();
        try {
            k(obj, cls, g(new e02(sb)));
            return sb.toString();
        } catch (IOException e) {
            throw new bq1(e);
        }
    }

    public final void j(xp1 xp1Var, uq1 uq1Var) {
        int i2 = uq1Var.h;
        boolean z = uq1Var.i;
        boolean z2 = uq1Var.k;
        uq1Var.i = this.f;
        uq1Var.k = false;
        if (i2 == 2) {
            uq1Var.h = 1;
        }
        try {
            try {
                com.google.gson.internal.bind.b.z.c(uq1Var, xp1Var);
                uq1Var.M(i2);
                uq1Var.i = z;
                uq1Var.k = z2;
            } catch (IOException e) {
                throw new bq1(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.13.2): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            uq1Var.M(i2);
            uq1Var.i = z;
            uq1Var.k = z2;
            throw th;
        }
    }

    public final void k(Object obj, Class cls, uq1 uq1Var) {
        b bVarE = e(new a44(cls));
        int i2 = uq1Var.h;
        if (i2 == 2) {
            uq1Var.h = 1;
        }
        boolean z = uq1Var.i;
        boolean z2 = uq1Var.k;
        uq1Var.i = this.f;
        uq1Var.k = false;
        try {
            try {
                bVarE.c(uq1Var, obj);
            } catch (IOException e) {
                throw new bq1(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.13.2): " + e2.getMessage(), e2);
            }
        } finally {
            uq1Var.M(i2);
            uq1Var.i = z;
            uq1Var.k = z2;
        }
    }

    public final xp1 l(Object obj) {
        if (obj == null) {
            return eq1.a;
        }
        Class cls = obj.getClass();
        qq1 qq1Var = new qq1();
        k(obj, cls, qq1Var);
        ArrayList arrayList = qq1Var.o;
        if (arrayList.isEmpty()) {
            return qq1Var.q;
        }
        zz0.s(arrayList, "Expected one JSON element but was ");
        return null;
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        Excluder excluder = Excluder.c;
        Map map = Collections.EMPTY_MAP;
        List list = Collections.EMPTY_LIST;
        this(excluder, i, map, true, h, true, 1, list, j, k, list);
    }
}
