// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.privatelink20200415.models;

import com.aliyun.tea.*;

public class AddUserToVpcEndpointServiceResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0ED8D006-F706-4D23-88ED-E11ED28DCAC0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The service whitelist in ARN format that is added in this authorization.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram:<em>::</em></p>
     */
    @NameInMap("userARN")
    public String userARN;

    /**
     * <p>The service whitelist in UID format that is added in this authorization.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678</p>
     */
    @NameInMap("userId")
    public Long userId;

    public static AddUserToVpcEndpointServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddUserToVpcEndpointServiceResponseBody self = new AddUserToVpcEndpointServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public AddUserToVpcEndpointServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddUserToVpcEndpointServiceResponseBody setUserARN(String userARN) {
        this.userARN = userARN;
        return this;
    }
    public String getUserARN() {
        return this.userARN;
    }

    public AddUserToVpcEndpointServiceResponseBody setUserId(Long userId) {
        this.userId = userId;
        return this;
    }
    public Long getUserId() {
        return this.userId;
    }

}
