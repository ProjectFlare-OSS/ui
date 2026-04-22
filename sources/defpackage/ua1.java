package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ua1 {
    public final ArrayList a;
    public final List b;

    public ua1(ArrayList arrayList, List list) {
        this.a = arrayList;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua1)) {
            return false;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        ua1 ua1Var = (ua1) obj;
        List list = ua1Var.b;
        ArrayList arrayList2 = ua1Var.a;
        if (size != arrayList2.size()) {
            return false;
        }
        List list2 = this.b;
        return list2.size() == list.size() && new HashSet(arrayList).equals(new HashSet(arrayList2)) && new HashSet(list2).equals(new HashSet(list));
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return "GetTopicsResponse: Topics=" + this.a + ", EncryptedTopics=" + this.b;
    }
}
