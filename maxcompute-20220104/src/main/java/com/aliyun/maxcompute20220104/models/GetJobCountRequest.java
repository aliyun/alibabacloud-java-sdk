// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobCountRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("from")
    public Long from;

    @NameInMap("status")
    public String status;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("to")
    public Long to;

    public static GetJobCountRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobCountRequest self = new GetJobCountRequest();
        return TeaModel.build(map, self);
    }

    public GetJobCountRequest setFrom(Long from) {
        this.from = from;
        return this;
    }
    public Long getFrom() {
        return this.from;
    }

    public GetJobCountRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetJobCountRequest setTo(Long to) {
        this.to = to;
        return this;
    }
    public Long getTo() {
        return this.to;
    }

}
