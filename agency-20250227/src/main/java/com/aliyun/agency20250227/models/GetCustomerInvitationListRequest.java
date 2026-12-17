// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerInvitationListRequest extends TeaModel {
    /**
     * <p>The ID of the registration record. The value must be a positive integer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("RecordId")
    public Long recordId;

    public static GetCustomerInvitationListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerInvitationListRequest self = new GetCustomerInvitationListRequest();
        return TeaModel.build(map, self);
    }

    public GetCustomerInvitationListRequest setRecordId(Long recordId) {
        this.recordId = recordId;
        return this;
    }
    public Long getRecordId() {
        return this.recordId;
    }

}
