// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateVpcTunnelResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The VPC tunnel status.</p>
     * 
     * <strong>example:</strong>
     * <p>init</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The list of tunnel route IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[1234567891]</p>
     */
    @NameInMap("TunnelRouteIds")
    public java.util.List<Long> tunnelRouteIds;

    /**
     * <p>The VPC tunnel ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static CreateVpcTunnelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcTunnelResponseBody self = new CreateVpcTunnelResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateVpcTunnelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateVpcTunnelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CreateVpcTunnelResponseBody setTunnelRouteIds(java.util.List<Long> tunnelRouteIds) {
        this.tunnelRouteIds = tunnelRouteIds;
        return this;
    }
    public java.util.List<Long> getTunnelRouteIds() {
        return this.tunnelRouteIds;
    }

    public CreateVpcTunnelResponseBody setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}
