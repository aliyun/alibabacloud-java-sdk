// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaIssueCheckRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>U1</p>
     */
    @NameInMap("uniqueId")
    public String uniqueId;

    public static TravelokaIssueCheckRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaIssueCheckRequest self = new TravelokaIssueCheckRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaIssueCheckRequest setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }
    public String getUniqueId() {
        return this.uniqueId;
    }

}
