// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateNetworkAccessRequest extends TeaModel {
    /**
     * <p>The ID of the unmanaged security group required when adding a private network endpoint. The security group must belong to the original user VPC. The security group is not changed for other directions. For explicit retries, use the original operation parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp1abc1234567890****</p>
     */
    @NameInMap("endpointSecurityGroupId")
    public String endpointSecurityGroupId;

    /**
     * <p>The ID of the original operation for explicit retry. The ID must match the current incomplete operation or the most recently completed operation that What to do next does not override. The target and security group parameters must be consistent. An old ID with an override returns a conflict.</p>
     * 
     * <strong>example:</strong>
     * <p>b6324124-9abd-4166-845a-332e7730a141</p>
     */
    @NameInMap("expectedOperationId")
    public String expectedOperationId;

    /**
     * <p>The expected network access type after the change. For example, if you add public network access to a private network gateway, set this parameter to private&amp;pubnet. If you remove private network access from a gateway that supports both public and private network access, set this parameter to pubnet.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>private&amp;pubnet</p>
     */
    @NameInMap("networkAccessType")
    public String networkAccessType;

    public static UpdateNetworkAccessRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNetworkAccessRequest self = new UpdateNetworkAccessRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNetworkAccessRequest setEndpointSecurityGroupId(String endpointSecurityGroupId) {
        this.endpointSecurityGroupId = endpointSecurityGroupId;
        return this;
    }
    public String getEndpointSecurityGroupId() {
        return this.endpointSecurityGroupId;
    }

    public UpdateNetworkAccessRequest setExpectedOperationId(String expectedOperationId) {
        this.expectedOperationId = expectedOperationId;
        return this;
    }
    public String getExpectedOperationId() {
        return this.expectedOperationId;
    }

    public UpdateNetworkAccessRequest setNetworkAccessType(String networkAccessType) {
        this.networkAccessType = networkAccessType;
        return this;
    }
    public String getNetworkAccessType() {
        return this.networkAccessType;
    }

}
