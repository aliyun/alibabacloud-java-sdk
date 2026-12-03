// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class ListConnector2InstanceRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return per page. Valid values: 20 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. If the data matching the query conditions is not fully retrieved, the server returns a nextToken. You can use this token to retrieve the remaining data. You do not need to specify this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>dc270401186b433f975d7e1faaa34e0e</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListConnector2InstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ListConnector2InstanceRequest self = new ListConnector2InstanceRequest();
        return TeaModel.build(map, self);
    }

    public ListConnector2InstanceRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConnector2InstanceRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
