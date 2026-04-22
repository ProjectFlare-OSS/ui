package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.firebase.crashlytics.internal.common.Utils;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qs3 implements si2, ki2, ov3, ai2, lr3, zv3, fe0, ad4, ol4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qs3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.fe0
    public Object b(gx3 gx3Var) {
        return Utils.lambda$awaitEvenIfOnMainThread$0((CountDownLatch) this.b, gx3Var);
    }

    @Override // defpackage.zv3
    public Object c() {
        SQLiteDatabase sQLiteDatabaseB;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 6:
                qb3 qb3Var = (qb3) ((l35) obj).i;
                sQLiteDatabaseB = qb3Var.b();
                sQLiteDatabaseB.beginTransaction();
                try {
                    sQLiteDatabaseB.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseB.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + qb3Var.b.b()).execute();
                    sQLiteDatabaseB.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                k24 k24Var = (k24) obj;
                sQLiteDatabaseB = ((qb3) k24Var.c).b();
                sQLiteDatabaseB.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseB.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            s15 s15VarA = cp.a();
                            s15VarA.y(cursorRawQuery.getString(1));
                            s15VarA.d = fx2.b(cursorRawQuery.getInt(2));
                            String string = cursorRawQuery.getString(3);
                            s15VarA.c = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(s15VarA.i());
                            break;
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseB.setTransactionSuccessful();
                        sQLiteDatabaseB.endTransaction();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            ((bk1) k24Var.d).y((cp) obj2, 1, false);
                        }
                        return null;
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } finally {
                }
        }
    }

    @Override // defpackage.ai2
    public ue4 j(View view, ue4 ue4Var) {
        fw3 fw3Var = (fw3) this.b;
        ArrayList arrayList = fw3Var.b;
        re4 re4Var = ue4Var.a;
        fl1 fl1VarB = fl1.b(re4Var.f(519), re4Var.f(64));
        fl1 fl1VarB2 = fl1.b(re4Var.g(519), re4Var.g(64));
        if (!fl1VarB.equals(fw3Var.c) || !fl1VarB2.equals(fw3Var.d)) {
            fw3Var.c = fl1VarB;
            fw3Var.d = fl1VarB2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                iy2 iy2Var = (iy2) arrayList.get(size);
                iy2Var.c = fl1VarB;
                iy2Var.d = fl1VarB2;
                iy2Var.c();
            }
        }
        return ue4Var;
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        GoogleSignInAccount googleSignInAccount;
        ws3 ws3Var = (ws3) this.b;
        gx3Var.getClass();
        ws3Var.n = System.currentTimeMillis();
        try {
            googleSignInAccount = (GoogleSignInAccount) gx3Var.g();
        } catch (Exception unused) {
            googleSignInAccount = null;
        }
        if (googleSignInAccount == null) {
            return;
        }
        ws3Var.f().j(googleSignInAccount);
    }

    @Override // defpackage.ad4
    public void onSuccess(ld4 ld4Var) {
        new Handler(Looper.getMainLooper()).post(new z73(5, (ad4) this.b, ld4Var));
    }

    @Override // defpackage.si2
    public void onSuccess(Object obj) {
        ((h) this.b).invoke(obj);
    }
}
