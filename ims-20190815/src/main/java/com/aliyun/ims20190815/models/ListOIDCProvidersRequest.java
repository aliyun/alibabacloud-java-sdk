// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class ListOIDCProvidersRequest extends TeaModel {
    /**
     * <p>The marker used to retrieve the remaining results when the response is truncated.</p>
     * 
     * <strong>example:</strong>
     * <p>EXAMPLE</p>
     */
    @NameInMap("Marker")
    public String marker;

    /**
     * <p>The maximum number of entries to return. If the number of entries exceeds this limit, the response is truncated and the <code>IsTruncated</code> parameter is set to <code>true</code>.</p>
     * <p>Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxItems")
    public Integer maxItems;

    public static ListOIDCProvidersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOIDCProvidersRequest self = new ListOIDCProvidersRequest();
        return TeaModel.build(map, self);
    }

    public ListOIDCProvidersRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListOIDCProvidersRequest setMaxItems(Integer maxItems) {
        this.maxItems = maxItems;
        return this;
    }
    public Integer getMaxItems() {
        return this.maxItems;
    }

}
