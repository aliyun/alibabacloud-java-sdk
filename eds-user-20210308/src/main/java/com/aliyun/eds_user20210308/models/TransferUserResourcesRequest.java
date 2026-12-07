// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class TransferUserResourcesRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The identifier of the user from whom resources are transferred.</p>
     * 
     * <strong>example:</strong>
     * <p>4e7ca1b29d80****</p>
     */
    @NameInMap("SourceUser")
    public String sourceUser;

    /**
     * <p>The identifier of the user who accepts the resources.</p>
     * 
     * <strong>example:</strong>
     * <p>4e7ca1b29d80****i2r</p>
     */
    @NameInMap("TargetUser")
    public String targetUser;

    public static TransferUserResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        TransferUserResourcesRequest self = new TransferUserResourcesRequest();
        return TeaModel.build(map, self);
    }

    public TransferUserResourcesRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public TransferUserResourcesRequest setSourceUser(String sourceUser) {
        this.sourceUser = sourceUser;
        return this;
    }
    public String getSourceUser() {
        return this.sourceUser;
    }

    public TransferUserResourcesRequest setTargetUser(String targetUser) {
        this.targetUser = targetUser;
        return this;
    }
    public String getTargetUser() {
        return this.targetUser;
    }

}
