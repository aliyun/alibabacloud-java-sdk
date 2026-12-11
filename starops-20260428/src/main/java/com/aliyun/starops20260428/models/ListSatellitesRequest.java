// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatellitesRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return on a single page. Valid values: 1 to 500. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first request. To retrieve the next page, specify the nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListSatellitesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSatellitesRequest self = new ListSatellitesRequest();
        return TeaModel.build(map, self);
    }

    public ListSatellitesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSatellitesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
