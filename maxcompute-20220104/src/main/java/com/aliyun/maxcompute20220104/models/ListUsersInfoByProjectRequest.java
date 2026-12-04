// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListUsersInfoByProjectRequest extends TeaModel {
    /**
     * <p>The pagination cursor reserved for compatibility with existing calls. The current implementation does not split results based on this value.</p>
     * 
     * <strong>example:</strong>
     * <p>example_marker</p>
     */
    @NameInMap("marker")
    public String marker;

    /**
     * <p>The page size parameter reserved for compatibility with existing calls. Default value: 10. The value must be greater than 0 when specified. The current implementation does not truncate the list based on this value.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    public static ListUsersInfoByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        ListUsersInfoByProjectRequest self = new ListUsersInfoByProjectRequest();
        return TeaModel.build(map, self);
    }

    public ListUsersInfoByProjectRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListUsersInfoByProjectRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

}
