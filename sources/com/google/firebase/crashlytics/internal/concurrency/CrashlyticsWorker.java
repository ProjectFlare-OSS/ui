package com.google.firebase.crashlytics.internal.concurrency;

import defpackage.du3;
import defpackage.ey5;
import defpackage.fe0;
import defpackage.g7;
import defpackage.gx3;
import defpackage.j00;
import defpackage.ra;
import defpackage.wx4;
import defpackage.xf0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsWorker implements Executor {
    private final ExecutorService executor;
    private final Object tailLock = new Object();
    private gx3 tail = wx4.A(null);

    public CrashlyticsWorker(ExecutorService executorService) {
        this.executor = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$await$6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gx3 lambda$submit$0(Callable callable, gx3 gx3Var) {
        return wx4.A(callable.call());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gx3 lambda$submit$1(Runnable runnable, gx3 gx3Var) {
        runnable.run();
        return wx4.A(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gx3 lambda$submitTask$2(Callable callable, gx3 gx3Var) {
        return (gx3) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gx3 lambda$submitTask$3(Callable callable, gx3 gx3Var) {
        return (gx3) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gx3 lambda$submitTaskOnSuccess$4(Callable callable, gx3 gx3Var) {
        return (gx3) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static gx3 lambda$submitTaskOnSuccess$5(du3 du3Var, gx3 gx3Var) {
        if (gx3Var.i()) {
            return du3Var.then(gx3Var.g());
        }
        if (gx3Var.f() != null) {
            return wx4.z(gx3Var.f());
        }
        ey5 ey5Var = new ey5();
        ey5Var.p();
        return ey5Var;
    }

    public void await() throws InterruptedException, TimeoutException {
        wx4.o(submit(new ra(2)), 30L, TimeUnit.SECONDS);
        Thread.sleep(1L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }

    public ExecutorService getExecutor() {
        return this.executor;
    }

    public <T> gx3 submit(Callable<T> callable) {
        ey5 ey5VarE;
        synchronized (this.tailLock) {
            ey5VarE = this.tail.e(this.executor, new xf0(callable, 0));
            this.tail = ey5VarE;
        }
        return ey5VarE;
    }

    public <T, R> gx3 submitTask(Callable<gx3> callable, fe0 fe0Var) {
        ey5 ey5VarE;
        synchronized (this.tailLock) {
            ey5VarE = this.tail.e(this.executor, new xf0(callable, 2)).e(this.executor, fe0Var);
            this.tail = ey5VarE;
        }
        return ey5VarE;
    }

    public <T, R> gx3 submitTaskOnSuccess(Callable<gx3> callable, du3 du3Var) {
        ey5 ey5VarE;
        synchronized (this.tailLock) {
            ey5VarE = this.tail.e(this.executor, new xf0(callable, 3)).e(this.executor, new g7(10, du3Var));
            this.tail = ey5VarE;
        }
        return ey5VarE;
    }

    public gx3 submit(Runnable runnable) {
        ey5 ey5VarE;
        synchronized (this.tailLock) {
            ey5VarE = this.tail.e(this.executor, new j00(1, runnable));
            this.tail = ey5VarE;
        }
        return ey5VarE;
    }

    public <T> gx3 submitTask(Callable<gx3> callable) {
        ey5 ey5VarE;
        synchronized (this.tailLock) {
            ey5VarE = this.tail.e(this.executor, new xf0(callable, 1));
            this.tail = ey5VarE;
        }
        return ey5VarE;
    }
}
