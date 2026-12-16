// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GenerateAppInstanceShareUrlForPartnerRequest extends TeaModel {
    /**
     * <p>Required. The business ID of the customer website instance, which starts with WS. Pass this parameter as an RPC query parameter. Use the same website ID for subsequent queries as the one used in the initial request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261216000000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>Optional. Omit this parameter for the initial build. For subsequent queries, pass the Module.PublishOrderId returned in the initial response. This is the PC preview publish order ID for the same website and is a 64-bit integer.</p>
     * 
     * <strong>example:</strong>
     * <p>801234567890123456</p>
     */
    @NameInMap("PublishOrderId")
    public Long publishOrderId;

    public static GenerateAppInstanceShareUrlForPartnerRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateAppInstanceShareUrlForPartnerRequest self = new GenerateAppInstanceShareUrlForPartnerRequest();
        return TeaModel.build(map, self);
    }

    public GenerateAppInstanceShareUrlForPartnerRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public GenerateAppInstanceShareUrlForPartnerRequest setPublishOrderId(Long publishOrderId) {
        this.publishOrderId = publishOrderId;
        return this;
    }
    public Long getPublishOrderId() {
        return this.publishOrderId;
    }

}
