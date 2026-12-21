// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListManagedCollectorRuntimeVersionsRequest extends TeaModel {
    /**
     * <p>The maximum number of versions to return on the current page. Default value: 20. If you set this parameter to 0, the default value is used. If you set this parameter to a value greater than 100, a maximum of 100 versions are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned from the previous page. Do not specify this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListManagedCollectorRuntimeVersionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListManagedCollectorRuntimeVersionsRequest self = new ListManagedCollectorRuntimeVersionsRequest();
        return TeaModel.build(map, self);
    }

    public ListManagedCollectorRuntimeVersionsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListManagedCollectorRuntimeVersionsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
