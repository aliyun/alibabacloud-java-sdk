// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class QueryContextModelRequest extends TeaModel {
    /**
     * <p>The SPL query statement. This parameter is required and cannot be an empty string. Otherwise, a 400 error is returned. It uses .umodel as the data source to query the element definitions of the model. Pipeline operations such as where, project, and limit are supported. Example: .umodel | where kind = &quot;log_set&quot; | limit 50.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>.umodel | where kind = &quot;log_set&quot; | limit 50</p>
     */
    @NameInMap("query")
    public String query;

    public static QueryContextModelRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryContextModelRequest self = new QueryContextModelRequest();
        return TeaModel.build(map, self);
    }

    public QueryContextModelRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

}
