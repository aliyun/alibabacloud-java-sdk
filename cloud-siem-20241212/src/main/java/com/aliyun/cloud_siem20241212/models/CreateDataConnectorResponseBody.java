// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class CreateDataConnectorResponseBody extends TeaModel {
    /**
     * <p>The ID of the data connector.</p>
     * 
     * <strong>example:</strong>
     * <p>dc-xxxxx</p>
     */
    @NameInMap("DataConnectorId")
    public String dataConnectorId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>6276D891-*****-55B2-87B9-74D413F7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDataConnectorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDataConnectorResponseBody self = new CreateDataConnectorResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDataConnectorResponseBody setDataConnectorId(String dataConnectorId) {
        this.dataConnectorId = dataConnectorId;
        return this;
    }
    public String getDataConnectorId() {
        return this.dataConnectorId;
    }

    public CreateDataConnectorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
