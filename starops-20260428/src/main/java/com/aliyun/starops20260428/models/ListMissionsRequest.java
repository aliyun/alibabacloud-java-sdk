// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListMissionsRequest extends TeaModel {
    /**
     * <p>Filters the results by the exact name of the associated digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>ops-bot</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The maximum number of records to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor token. Pass the nextToken returned from the previous query to retrieve the next page of results.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListMissionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMissionsRequest self = new ListMissionsRequest();
        return TeaModel.build(map, self);
    }

    public ListMissionsRequest setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public ListMissionsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMissionsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
