// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateVpcConnectionResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the network connectivity.</p>
     * 
     * <strong>example:</strong>
     * <p>vc-xxx</p>
     */
    @NameInMap("VpcConnectionId")
    public String vpcConnectionId;

    public static CreateVpcConnectionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcConnectionResponseBody self = new CreateVpcConnectionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateVpcConnectionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateVpcConnectionResponseBody setVpcConnectionId(String vpcConnectionId) {
        this.vpcConnectionId = vpcConnectionId;
        return this;
    }
    public String getVpcConnectionId() {
        return this.vpcConnectionId;
    }

}
