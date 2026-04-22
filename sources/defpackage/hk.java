package defpackage;

import com.tombayley.volumepanel.room.AppDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hk extends zu0 {
    public final /* synthetic */ AppDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(AppDatabase_Impl appDatabase_Impl) {
        super(1, "19251da1a510a08c77718f8ca8516c61", "96d2dbbbb79322f09e0749384341ea9b");
        this.d = appDatabase_Impl;
    }

    @Override // defpackage.zu0
    public final void a(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        sg0.v(lb3Var, "CREATE TABLE IF NOT EXISTS `shortcut_items` (`shortcut_key` TEXT NOT NULL, `position` INTEGER NOT NULL, `type` INTEGER NOT NULL, `intent_uri` TEXT NOT NULL, `package_name` TEXT NOT NULL, PRIMARY KEY(`shortcut_key`))");
        sg0.v(lb3Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sg0.v(lb3Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '19251da1a510a08c77718f8ca8516c61')");
    }

    @Override // defpackage.zu0
    public final void c(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        sg0.v(lb3Var, "DROP TABLE IF EXISTS `shortcut_items`");
    }

    @Override // defpackage.zu0
    public final void s(lb3 lb3Var) {
        lb3Var.getClass();
    }

    @Override // defpackage.zu0
    public final void t(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        this.d.o(lb3Var);
    }

    @Override // defpackage.zu0
    public final void u(lb3 lb3Var) {
        lb3Var.getClass();
    }

    @Override // defpackage.zu0
    public final void v(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        w22.l(lb3Var);
    }

    @Override // defpackage.zu0
    public final v83 w(lb3 lb3Var) throws Exception {
        lb3Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("shortcut_key", new yw3("shortcut_key", "TEXT", true, 1, null, 1));
        linkedHashMap.put("position", new yw3("position", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("type", new yw3("type", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("intent_uri", new yw3("intent_uri", "TEXT", true, 0, null, 1));
        linkedHashMap.put("package_name", new yw3("package_name", "TEXT", true, 0, null, 1));
        bx3 bx3Var = new bx3("shortcut_items", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        bx3 bx3VarL = z34.L(lb3Var, "shortcut_items");
        if (bx3Var.equals(bx3VarL)) {
            return new v83(null, true);
        }
        return new v83("shortcut_items(com.tombayley.volumepanel.room.ShortcutItemEntity).\n Expected:\n" + bx3Var + "\n Found:\n" + bx3VarL, false);
    }
}
