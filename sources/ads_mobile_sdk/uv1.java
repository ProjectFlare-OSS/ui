package ads_mobile_sdk;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uv1 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ vv1 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(vv1 vv1Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = vv1Var;
        this.c = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        uv1 uv1Var = new uv1(this.b, this.c, ee0Var);
        uv1Var.a = obj;
        return uv1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((uv1) create((SQLiteDatabase) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.a;
        vv1 vv1Var = this.b;
        String str = this.c;
        String str2 = vv1.f;
        vv1Var.getClass();
        ContentValues contentValues = new ContentValues();
        nv1 nv1Var = nv1.READY_TO_PING;
        contentValues.put("event_state", (Integer) 1);
        sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str});
        vv1.a(this.b, sQLiteDatabase);
        return y44.a;
    }
}
