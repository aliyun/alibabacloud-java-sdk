// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetAuditConversionSourceResponseBody extends TeaModel {
    /**
     * <p>The normalized ID of the transformation object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cluster-A</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>Indicates whether the object is selected for the transformation list of the current type. Valid values:</p>
     * <ul>
     * <li>true: The object is selected.</li>
     * <li>false: The object is not selected. This value is also returned when no audit configuration exists. It does not indicate whether the object is online or the task is healthy.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("selected")
    public Boolean selected;

    public static GetAuditConversionSourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAuditConversionSourceResponseBody self = new GetAuditConversionSourceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAuditConversionSourceResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetAuditConversionSourceResponseBody setSelected(Boolean selected) {
        this.selected = selected;
        return this;
    }
    public Boolean getSelected() {
        return this.selected;
    }

}
