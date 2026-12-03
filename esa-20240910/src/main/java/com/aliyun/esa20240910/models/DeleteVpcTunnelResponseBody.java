// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteVpcTunnelResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the VPC tunnel.</p>
     * 
     * <strong>example:</strong>
     * <p>deleted</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the VPC tunnel.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static DeleteVpcTunnelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteVpcTunnelResponseBody self = new DeleteVpcTunnelResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteVpcTunnelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteVpcTunnelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DeleteVpcTunnelResponseBody setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}
