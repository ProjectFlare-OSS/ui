package com.tombayley.volumepanel.room;

import defpackage.aw3;
import defpackage.b7;
import defpackage.cw0;
import defpackage.hk;
import defpackage.kn1;
import defpackage.x33;
import defpackage.yk3;
import defpackage.zu0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public final aw3 m = new aw3(new b7(1, this));

    @Override // defpackage.s83
    public final List d(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // defpackage.s83
    public final kn1 e() {
        return new kn1(this, new LinkedHashMap(), new LinkedHashMap(), "shortcut_items");
    }

    @Override // defpackage.s83
    public final zu0 f() {
        return new hk(this);
    }

    @Override // defpackage.s83
    public final Set k() {
        return new LinkedHashSet();
    }

    @Override // defpackage.s83
    public final LinkedHashMap l() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(x33.a(yk3.class), cw0.a);
        return linkedHashMap;
    }

    @Override // com.tombayley.volumepanel.room.AppDatabase
    public final yk3 r() {
        return (yk3) this.m.getValue();
    }
}
