// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetMetricStoreMeteringModeResponseBody extends TeaModel {
    /**
     * <p>The current billing method of the Metricstore. A value of ChargeByFunction indicates the <a href="https://help.aliyun.com/document_detail/48220.html">pay-by-feature</a> billing method. A value of ChargeByDataIngest indicates the <a href="https://help.aliyun.com/document_detail/2365756.html">pay-by-ingested-data</a> billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>ChargeByFunction</p>
     */
    @NameInMap("meteringMode")
    public String meteringMode;

    public static GetMetricStoreMeteringModeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMetricStoreMeteringModeResponseBody self = new GetMetricStoreMeteringModeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMetricStoreMeteringModeResponseBody setMeteringMode(String meteringMode) {
        this.meteringMode = meteringMode;
        return this;
    }
    public String getMeteringMode() {
        return this.meteringMode;
    }

}
