// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTablesRequest extends TeaModel {
    /**
     * <p>Specifies the marker from which results are returned in alphabetical order.</p>
     * 
     * <strong>example:</strong>
     * <p>Y29tbWlzc2lvbl9leHRlcm5hbF91cmdlXzFfd3Ih</p>
     */
    @NameInMap("marker")
    public String marker;

    /**
     * <p>The maximum number of results to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    /**
     * <p>Specifies the prefix for the returned resource names. Only resources whose names start with the specified prefix are returned. For example, if the prefix is a, all returned resource names start with a.</p>
     * 
     * <strong>example:</strong>
     * <p>a</p>
     */
    @NameInMap("prefix")
    public String prefix;

    /**
     * <p>The schema name.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    /**
     * <p>The table type.</p>
     * 
     * <strong>example:</strong>
     * <p>internal</p>
     */
    @NameInMap("type")
    public String type;

    public static ListTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTablesRequest self = new ListTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListTablesRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListTablesRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public ListTablesRequest setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public ListTablesRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

    public ListTablesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
