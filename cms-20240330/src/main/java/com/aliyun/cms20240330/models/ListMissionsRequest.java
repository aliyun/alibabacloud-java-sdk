// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListMissionsRequest extends TeaModel {
    /**
     * <p>The name of the digital employee. If you specify a non-empty value, missions are filtered by exact match of the name. If you omit this parameter or specify an empty string, missions are not filtered by digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>custom-emp</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The maximum number of missions to return per page. Minimum value: 1. Maximum value: 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. You can omit this parameter for the first query. To query the next page, pass the nextToken value from the previous response as is.</p>
     * 
     * <strong>example:</strong>
     * <p>pY4F9_xA2-Vw1Q6R3s0nBA</p>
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
