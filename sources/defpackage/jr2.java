package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jr2 implements nk3 {
    public static final ArrayList f = new ArrayList(0);
    public static final String g;
    public static final byte[] h;
    public final ArrayList a = new ArrayList();
    public final List b;
    public final ArrayList c;
    public m51 d;
    public f62 e;

    static {
        String string = UUID.randomUUID().toString();
        g = string;
        h = String.format("__RET=$?;echo %1$s;echo %1$s >&2;echo $__RET;unset __RET\n", string).getBytes(StandardCharsets.UTF_8);
    }

    public jr2() {
        ArrayList arrayList = f;
        this.b = arrayList;
        this.c = arrayList;
    }

    @Override // defpackage.nk3
    public final void a(OutputStream outputStream, InputStream inputStream, InputStream inputStream2) {
        ArrayList arrayList = this.a;
        int i = 0;
        List listSynchronizedList = this.b;
        ArrayList arrayList2 = f;
        boolean z = listSynchronizedList == arrayList2;
        List list = this.c;
        boolean z2 = list == arrayList2;
        if (z) {
            listSynchronizedList = this.d == null ? null : new ArrayList();
        }
        if (z2) {
            ExecutorService executorService = rk3.j;
            list = null;
        }
        if (listSynchronizedList != null && listSynchronizedList == list) {
            if (q74.a == null) {
                q74.a = Collections.synchronizedCollection(Collections.EMPTY_LIST).getClass();
            }
            if (!q74.a.isInstance(listSynchronizedList)) {
                listSynchronizedList = Collections.synchronizedList(listSynchronizedList);
                list = listSynchronizedList;
            }
        }
        FutureTask futureTask = new FutureTask(new tr3(inputStream, listSynchronizedList, 1));
        FutureTask futureTask2 = new FutureTask(new tr3(inputStream2, list, 0));
        ExecutorService executorService2 = rk3.j;
        executorService2.execute(futureTask);
        executorService2.execute(futureTask2);
        try {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((g70) obj).b(outputStream);
            }
            outputStream.write(h);
            outputStream.flush();
            ((Integer) futureTask.get()).getClass();
            futureTask2.get();
        } catch (IOException e) {
            e = e;
            Log.d("LIBSU", "", e);
        } catch (InterruptedException e2) {
            e = e2;
            Log.d("LIBSU", "", e);
        } catch (ExecutionException e3) {
            e = e3;
            Log.d("LIBSU", "", e);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((g70) obj2).getClass();
        }
    }

    @Override // defpackage.nk3
    public final void b() {
        f62 f62Var = this.e;
        if (f62Var != null) {
            this.e = null;
            f62Var.run();
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g70) obj).getClass();
        }
    }
}
