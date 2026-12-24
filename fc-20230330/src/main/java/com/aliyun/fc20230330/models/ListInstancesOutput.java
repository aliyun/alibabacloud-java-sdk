// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class ListInstancesOutput extends TeaModel {
    /**
     * <p>The instance list information.</p>
     */
    @NameInMap("instances")
    public java.util.List<InstanceInfo> instances;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4E0B2B4F-895E-4AD8-9278-9B55A21C3B70</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListInstancesOutput build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesOutput self = new ListInstancesOutput();
        return TeaModel.build(map, self);
    }

    public ListInstancesOutput setInstances(java.util.List<InstanceInfo> instances) {
        this.instances = instances;
        return this;
    }
    public java.util.List<InstanceInfo> getInstances() {
        return this.instances;
    }

    public ListInstancesOutput setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
