// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvProjectsRequest extends TeaModel {
    /**
     * <p>The pagination cursor. Use the marker returned from the previous page. You can omit this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>example_next_marker</p>
     */
    @NameInMap("marker")
    public String marker;

    /**
     * <p>The maximum number of projects to return on a single page. The value must be a positive integer. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    /**
     * <p>The project name prefix.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("prefix")
    public String prefix;

    public static ListAutoMvProjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvProjectsRequest self = new ListAutoMvProjectsRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoMvProjectsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListAutoMvProjectsRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public ListAutoMvProjectsRequest setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

}
