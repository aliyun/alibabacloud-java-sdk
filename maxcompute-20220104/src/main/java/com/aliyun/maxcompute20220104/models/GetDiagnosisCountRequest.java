// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetDiagnosisCountRequest extends TeaModel {
    /**
     * <p>The start time of the query, specified as a UNIX timestamp in seconds. The value must be greater than 0 and earlier than the value of to.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600</p>
     */
    @NameInMap("from")
    public Long from;

    /**
     * <p>The end time of the query, specified as a UNIX timestamp in seconds. The value must be greater than the value of from, and the difference between the two values must not exceed 604,800 seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1735776000</p>
     */
    @NameInMap("to")
    public Long to;

    public static GetDiagnosisCountRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDiagnosisCountRequest self = new GetDiagnosisCountRequest();
        return TeaModel.build(map, self);
    }

    public GetDiagnosisCountRequest setFrom(Long from) {
        this.from = from;
        return this;
    }
    public Long getFrom() {
        return this.from;
    }

    public GetDiagnosisCountRequest setTo(Long to) {
        this.to = to;
        return this;
    }
    public Long getTo() {
        return this.to;
    }

}
