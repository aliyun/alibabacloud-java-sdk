// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListAnnotationDataSetsRequest extends TeaModel {
    /**
     * <p>The starting row of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("offset")
    public Integer offset;

    /**
     * <p>The paging Settings for the number of entries per page in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("size")
    public Integer size;

    public static ListAnnotationDataSetsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAnnotationDataSetsRequest self = new ListAnnotationDataSetsRequest();
        return TeaModel.build(map, self);
    }

    public ListAnnotationDataSetsRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public ListAnnotationDataSetsRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

}
