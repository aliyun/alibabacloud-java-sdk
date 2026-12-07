// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryPartitionsRequest extends TeaModel {
    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The maximum number of partitions to return per page. Default value: 10. The value must be greater than 0. If the value exceeds 50, 50 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The full partition name for exact filtering. To query all matching partitions under the table, omit this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>ds=20250101</p>
     */
    @NameInMap("partitionName")
    public String partitionName;

    /**
     * <p>The region ID. If omitted, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The schema name for exact filtering. To query all matching schemas, omit this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    public static ListDisasterRecoveryPartitionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryPartitionsRequest self = new ListDisasterRecoveryPartitionsRequest();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryPartitionsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListDisasterRecoveryPartitionsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListDisasterRecoveryPartitionsRequest setPartitionName(String partitionName) {
        this.partitionName = partitionName;
        return this;
    }
    public String getPartitionName() {
        return this.partitionName;
    }

    public ListDisasterRecoveryPartitionsRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListDisasterRecoveryPartitionsRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

}
