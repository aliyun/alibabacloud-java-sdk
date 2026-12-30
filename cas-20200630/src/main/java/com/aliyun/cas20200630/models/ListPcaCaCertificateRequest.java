// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200630.models;

import com.aliyun.tea.*;

public class ListPcaCaCertificateRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return in the result set. Default value: 20.</p>
     * <p>Valid values: 1 to 2000.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. If this parameter is left empty, the query starts from the beginning. If the returned value is empty, it indicates the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>1d2db86sca4384811e0b5e8707e68181f</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListPcaCaCertificateRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPcaCaCertificateRequest self = new ListPcaCaCertificateRequest();
        return TeaModel.build(map, self);
    }

    public ListPcaCaCertificateRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPcaCaCertificateRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
