// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class DescribeDiagnosticResultRequest extends TeaModel {
    /**
     * <p>The diagnostic ID. This parameter is required. If you do not specify this parameter, the API returns an error. You can obtain the ID from the response of the CreateDiagnosticTask operation when you create a diagnostic task, or by calling the ListDiagnosticResults operation to query existing diagnostic tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>diag-i151942361720577788844</p>
     */
    @NameInMap("DiagnosticId")
    public String diagnosticId;

    public static DescribeDiagnosticResultRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDiagnosticResultRequest self = new DescribeDiagnosticResultRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDiagnosticResultRequest setDiagnosticId(String diagnosticId) {
        this.diagnosticId = diagnosticId;
        return this;
    }
    public String getDiagnosticId() {
        return this.diagnosticId;
    }

}
