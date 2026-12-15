// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class ListIcebergSnapshotsRequest extends TeaModel {
    /**
     * <p>The maximum number of records to return per request.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to retrieve the next page of data. If no token is provided in the response, pass an empty string (&quot;&quot;) or an empty character (&quot;&quot;).</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("pageToken")
    public String pageToken;

    public static ListIcebergSnapshotsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIcebergSnapshotsRequest self = new ListIcebergSnapshotsRequest();
        return TeaModel.build(map, self);
    }

    public ListIcebergSnapshotsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIcebergSnapshotsRequest setPageToken(String pageToken) {
        this.pageToken = pageToken;
        return this;
    }
    public String getPageToken() {
        return this.pageToken;
    }

}
