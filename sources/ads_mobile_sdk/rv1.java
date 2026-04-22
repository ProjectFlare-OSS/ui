package ads_mobile_sdk;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rv1 extends dv3 implements defpackage.e91 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ vv1 c;
    public final /* synthetic */ ov1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv1(vv1 vv1Var, ov1 ov1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = vv1Var;
        this.d = ov1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        rv1 rv1Var = new rv1(this.c, this.d, ee0Var);
        rv1Var.b = obj;
        return rv1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((rv1) create((SQLiteDatabase) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.b;
            ContentValues contentValues = new ContentValues();
            ov1 ov1Var = this.d;
            contentValues.put("timestamp", new Long(ov1Var.a));
            contentValues.put("gws_query_id", ov1Var.b);
            contentValues.put("url", ov1Var.c);
            nv1 nv1Var = nv1.READY_TO_PING;
            contentValues.put("event_state", new Integer(1));
            sQLiteDatabase.insert("offline_buffered_pings", null, contentValues);
            fw1 fw1Var = this.c.c;
            this.a = 1;
            fw1Var.getClass();
            Object objA = fw1.a(fw1Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44.a;
    }
}
