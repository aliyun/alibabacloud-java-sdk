// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTablePartitionsRequest extends TeaModel {
    /**
     * <p>The pagination cursor. Pass the marker from the previous response to query the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>example_next_marker</p>
     */
    @NameInMap("marker")
    public String marker;

    /**
     * <p>The maximum number of entries to return per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    /**
     * <p>The partition specification.</p>
     * 
     * <strong>example:</strong>
     * <p>ds=20261101</p>
     */
    @NameInMap("partitionSpec")
    public String partitionSpec;

    /**
     * <p>The name of the target schema.</p>
     * 
     * <strong>example:</strong>
     * <p>example_schema</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    public static ListTablePartitionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTablePartitionsRequest self = new ListTablePartitionsRequest();
        return TeaModel.build(map, self);
    }

    public ListTablePartitionsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListTablePartitionsRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public ListTablePartitionsRequest setPartitionSpec(String partitionSpec) {
        this.partitionSpec = partitionSpec;
        return this;
    }
    public String getPartitionSpec() {
        return this.partitionSpec;
    }

    public ListTablePartitionsRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

}
