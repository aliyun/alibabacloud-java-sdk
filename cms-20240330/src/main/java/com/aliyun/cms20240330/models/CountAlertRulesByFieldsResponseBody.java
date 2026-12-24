// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertRulesByFieldsResponseBody extends TeaModel {
    /**
     * <p>The key is the name of the field used for grouping.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;level&quot;:{&quot;CRITICAL&quot;:1}}</p>
     */
    @NameInMap("data")
    public java.util.Map<String, java.util.Map<String, ?>> data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8FDE2569-626B-5176-9844-28877A*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of rules that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>66</p>
     */
    @NameInMap("totalCount")
    public String totalCount;

    public static CountAlertRulesByFieldsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CountAlertRulesByFieldsResponseBody self = new CountAlertRulesByFieldsResponseBody();
        return TeaModel.build(map, self);
    }

    public CountAlertRulesByFieldsResponseBody setData(java.util.Map<String, java.util.Map<String, ?>> data) {
        this.data = data;
        return this;
    }
    public java.util.Map<String, java.util.Map<String, ?>> getData() {
        return this.data;
    }

    public CountAlertRulesByFieldsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CountAlertRulesByFieldsResponseBody setTotalCount(String totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public String getTotalCount() {
        return this.totalCount;
    }

}
