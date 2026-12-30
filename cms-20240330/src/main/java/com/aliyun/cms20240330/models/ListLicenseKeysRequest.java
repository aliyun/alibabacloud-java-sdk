// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListLicenseKeysRequest extends TeaModel {
    /**
     * <p>The maximum number of results to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>fe39a2c1b00f4a0eb7ba4f81d983165d27809294417b4b488f4f099220d31f60</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListLicenseKeysRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLicenseKeysRequest self = new ListLicenseKeysRequest();
        return TeaModel.build(map, self);
    }

    public ListLicenseKeysRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListLicenseKeysRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
