// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertHistoriesByFieldsResponseBody extends TeaModel {
    /**
     * <p>The aggregation data. The key is the name of the field used for grouping.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:{&quot;test2&quot;:15}}</p>
     */
    @NameInMap("data")
    public java.util.Map<String, java.util.Map<String, ?>> data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>350779DC-980D-58FD-BECB-D2275D2487CA</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of alert history records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>6370</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static CountAlertHistoriesByFieldsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CountAlertHistoriesByFieldsResponseBody self = new CountAlertHistoriesByFieldsResponseBody();
        return TeaModel.build(map, self);
    }

    public CountAlertHistoriesByFieldsResponseBody setData(java.util.Map<String, java.util.Map<String, ?>> data) {
        this.data = data;
        return this;
    }
    public java.util.Map<String, java.util.Map<String, ?>> getData() {
        return this.data;
    }

    public CountAlertHistoriesByFieldsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CountAlertHistoriesByFieldsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

}
