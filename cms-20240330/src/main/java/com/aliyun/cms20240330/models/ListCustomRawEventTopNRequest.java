// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListCustomRawEventTopNRequest extends TeaModel {
    /**
     * <p>The maximum number of raw events to return. Default value: 10. If the value exceeds 10, it is treated as 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    public static ListCustomRawEventTopNRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCustomRawEventTopNRequest self = new ListCustomRawEventTopNRequest();
        return TeaModel.build(map, self);
    }

    public ListCustomRawEventTopNRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

}
