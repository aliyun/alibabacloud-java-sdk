// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DeleteVpcConnectionRequest extends TeaModel {
    /**
     * <p>The network connectivity ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vc-xxx</p>
     */
    @NameInMap("VpcConnectionId")
    public String vpcConnectionId;

    public static DeleteVpcConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteVpcConnectionRequest self = new DeleteVpcConnectionRequest();
        return TeaModel.build(map, self);
    }

    public DeleteVpcConnectionRequest setVpcConnectionId(String vpcConnectionId) {
        this.vpcConnectionId = vpcConnectionId;
        return this;
    }
    public String getVpcConnectionId() {
        return this.vpcConnectionId;
    }

}
