// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hcs_mgw20240626.models;

import com.aliyun.tea.*;

public class ListAddressRequest extends TeaModel {
    /**
     * <p>Specifies the number of migration addresses to return.<br>Valid values: greater than 0 and less than or equal to 1000.<br>Default value: 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("count")
    public Integer count;

    /**
     * <p>Specifies the marker after which migration addresses are listed.<br>Default value: none.</p>
     * 
     * <strong>example:</strong>
     * <p>test_marker</p>
     */
    @NameInMap("marker")
    public String marker;

    public static ListAddressRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAddressRequest self = new ListAddressRequest();
        return TeaModel.build(map, self);
    }

    public ListAddressRequest setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListAddressRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

}
