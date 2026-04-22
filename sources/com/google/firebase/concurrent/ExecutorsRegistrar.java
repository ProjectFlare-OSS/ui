package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.b80;
import defpackage.c80;
import defpackage.eu;
import defpackage.jd0;
import defpackage.jw1;
import defpackage.kz2;
import defpackage.lu1;
import defpackage.q44;
import defpackage.u80;
import defpackage.up;
import defpackage.vk5;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final lu1 a = new lu1(new u80(1));
    public static final lu1 b = new lu1(new u80(2));
    public static final lu1 c = new lu1(new u80(3));
    public static final lu1 d = new lu1(new u80(4));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kz2 kz2Var = new kz2(up.class, ScheduledExecutorService.class);
        kz2[] kz2VarArr = {new kz2(up.class, ExecutorService.class), new kz2(up.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(kz2Var);
        for (kz2 kz2Var2 : kz2VarArr) {
            vk5.e(kz2Var2, "Null interface");
        }
        Collections.addAll(hashSet, kz2VarArr);
        c80 c80Var = new c80(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new jd0(26), hashSet3);
        kz2 kz2Var3 = new kz2(eu.class, ScheduledExecutorService.class);
        kz2[] kz2VarArr2 = {new kz2(eu.class, ExecutorService.class), new kz2(eu.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(kz2Var3);
        for (kz2 kz2Var4 : kz2VarArr2) {
            vk5.e(kz2Var4, "Null interface");
        }
        Collections.addAll(hashSet4, kz2VarArr2);
        c80 c80Var2 = new c80(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new jd0(27), hashSet6);
        kz2 kz2Var5 = new kz2(jw1.class, ScheduledExecutorService.class);
        kz2[] kz2VarArr3 = {new kz2(jw1.class, ExecutorService.class), new kz2(jw1.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(kz2Var5);
        for (kz2 kz2Var6 : kz2VarArr3) {
            vk5.e(kz2Var6, "Null interface");
        }
        Collections.addAll(hashSet7, kz2VarArr3);
        c80 c80Var3 = new c80(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new jd0(28), hashSet9);
        b80 b80VarA = c80.a(new kz2(q44.class, Executor.class));
        b80VarA.f = new jd0(29);
        return Arrays.asList(c80Var, c80Var2, c80Var3, b80VarA.b());
    }
}
