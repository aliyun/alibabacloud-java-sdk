// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class QuerySourceModelRequest extends TeaModel {
    /**
     * <p>The SPL query statement. This parameter cannot be empty. The data source is fixed to .umodel, which represents all elements in the model of the current project. Use the pipe operator (|) to perform filtering, projection, and limiting. Example: .umodel | where kind = &quot;log_set&quot; | limit 50.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>.umodel | where kind = &quot;log_set&quot; | limit 50</p>
     */
    @NameInMap("query")
    public String query;

    public static QuerySourceModelRequest build(java.util.Map<String, ?> map) throws Exception {
        QuerySourceModelRequest self = new QuerySourceModelRequest();
        return TeaModel.build(map, self);
    }

    public QuerySourceModelRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

}
