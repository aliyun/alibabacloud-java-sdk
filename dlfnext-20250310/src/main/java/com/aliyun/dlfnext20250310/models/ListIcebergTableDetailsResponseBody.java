// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class ListIcebergTableDetailsResponseBody extends TeaModel {
    /**
     * <p>The pagination token used to retrieve the next page of data. A null value indicates that the current query has reached the last page of results.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("nextPageToken")
    public String nextPageToken;

    /**
     * <p>The list of tables.</p>
     */
    @NameInMap("tableDetails")
    public java.util.List<IcebergTable> tableDetails;

    public static ListIcebergTableDetailsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIcebergTableDetailsResponseBody self = new ListIcebergTableDetailsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIcebergTableDetailsResponseBody setNextPageToken(String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public ListIcebergTableDetailsResponseBody setTableDetails(java.util.List<IcebergTable> tableDetails) {
        this.tableDetails = tableDetails;
        return this;
    }
    public java.util.List<IcebergTable> getTableDetails() {
        return this.tableDetails;
    }

}
