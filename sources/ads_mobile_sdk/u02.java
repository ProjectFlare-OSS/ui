package ads_mobile_sdk;

import defpackage.mr4;
import defpackage.no4;
import defpackage.vr4;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u02 implements vr4 {
    public final mr4 a;
    public final n33 b;
    public final long c;

    public u02(mr4 mr4Var, n33 n33Var, long j) {
        this.a = mr4Var;
        this.b = n33Var;
        this.c = j;
    }

    @Override // defpackage.vr4
    public final boolean a(b92 b92Var) {
        if (b92Var == null || b92Var.equals(b92.q())) {
            this.b.b(zg0.EVENT_ID_ORCAS_VALIDATOR_UPDATE_METADATA_NOT_FOUND);
            return true;
        }
        short sP = (short) b92Var.s().r().p();
        int iQ = b92Var.s().r().q();
        byte[] bArrB = no4.b();
        bArrB.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(sP);
        byteBufferAllocate.putInt(iQ);
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        if (!Arrays.equals(bArrArray, bArrB)) {
            this.b.b(zg0.EVENT_ID_ORCAS_VALIDATOR_UPDATE_VM_VERSION_MISMATCH);
            return true;
        }
        long jP = b92Var.s().p();
        this.a.getClass();
        boolean z = jP - System.currentTimeMillis() <= this.c;
        if (z) {
            this.b.b(zg0.EVENT_ID_ORCAS_VALIDATOR_UPDATE_PROGRAM_ALMOST_EXPIRED);
        }
        return z;
    }

    @Override // defpackage.vr4
    public final boolean b(b92 b92Var) {
        if (b92Var == null || b92Var.equals(b92.q())) {
            this.b.b(zg0.EVENT_ID_ORCAS_VALIDATOR_INIT_METADATA_NOT_FOUND);
            return false;
        }
        short sP = (short) b92Var.s().r().p();
        int iQ = b92Var.s().r().q();
        byte[] bArrB = no4.b();
        bArrB.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(sP);
        byteBufferAllocate.putInt(iQ);
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        if (Arrays.equals(bArrArray, bArrB)) {
            return true;
        }
        this.b.b(zg0.EVENT_ID_ORCAS_VALIDATOR_INIT_VM_VERSION_MISMATCH);
        return false;
    }
}
