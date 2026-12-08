// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DeleteModelOperatorServiceRequest extends TeaModel {
    /**
     * <p>The ID of the model operator service to be released. You can obtain the ID by calling ListModelOperatorServices. The service must belong to the current account and the requested region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>adbpg-mo-123456789abc</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    public static DeleteModelOperatorServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteModelOperatorServiceRequest self = new DeleteModelOperatorServiceRequest();
        return TeaModel.build(map, self);
    }

    public DeleteModelOperatorServiceRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

}
