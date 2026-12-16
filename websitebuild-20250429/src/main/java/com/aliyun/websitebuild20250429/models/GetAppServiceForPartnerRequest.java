// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppServiceForPartnerRequest extends TeaModel {
    /**
     * <p>Required. The ID of the original Wanxiaozhi design service order. The ID starts with WD. Pass this parameter as an RPC query parameter to query the design service order.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WD20261218000000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>Optional. The ID of the website instance. The ID starts with WS. Pass this parameter as an RPC query parameter. If provided, the instance must match the website attached to the design service order.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261218000000000001</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static GetAppServiceForPartnerRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAppServiceForPartnerRequest self = new GetAppServiceForPartnerRequest();
        return TeaModel.build(map, self);
    }

    public GetAppServiceForPartnerRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public GetAppServiceForPartnerRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

}
