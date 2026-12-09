// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class ListAllNodeRequest extends TeaModel {
    /**
     * <p>Specifies whether to return the monitoring information of the nodes. Valid values:</p>
     * <ul>
     * <li><p>true: Returns the monitoring information. This is the default value.</p>
     * </li>
     * <li><p>false: Does not return the monitoring information.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("extended")
    public Boolean extended;

    public static ListAllNodeRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAllNodeRequest self = new ListAllNodeRequest();
        return TeaModel.build(map, self);
    }

    public ListAllNodeRequest setExtended(Boolean extended) {
        this.extended = extended;
        return this;
    }
    public Boolean getExtended() {
        return this.extended;
    }

}
