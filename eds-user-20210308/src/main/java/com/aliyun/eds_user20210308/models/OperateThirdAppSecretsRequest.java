// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class OperateThirdAppSecretsRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The type of operation to perform on the third-party application key.</p>
     * 
     * <strong>example:</strong>
     * <p>GENERATE</p>
     */
    @NameInMap("OperateType")
    public String operateType;

    public static OperateThirdAppSecretsRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateThirdAppSecretsRequest self = new OperateThirdAppSecretsRequest();
        return TeaModel.build(map, self);
    }

    public OperateThirdAppSecretsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public OperateThirdAppSecretsRequest setOperateType(String operateType) {
        this.operateType = operateType;
        return this;
    }
    public String getOperateType() {
        return this.operateType;
    }

}
