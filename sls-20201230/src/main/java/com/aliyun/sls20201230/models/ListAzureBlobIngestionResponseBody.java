// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListAzureBlobIngestionResponseBody extends TeaModel {
    /**
     * <p>The number of Azure Blob import jobs currently listed.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("count")
    public Integer count;

    /**
     * <p>The list of Azure Blob import jobs.</p>
     */
    @NameInMap("results")
    public java.util.List<AzureBlobIngestion> results;

    /**
     * <p>The total number of Azure Blob import jobs in the specified project.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListAzureBlobIngestionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAzureBlobIngestionResponseBody self = new ListAzureBlobIngestionResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAzureBlobIngestionResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListAzureBlobIngestionResponseBody setResults(java.util.List<AzureBlobIngestion> results) {
        this.results = results;
        return this;
    }
    public java.util.List<AzureBlobIngestion> getResults() {
        return this.results;
    }

    public ListAzureBlobIngestionResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

}
