// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpPoolDeleteRequest extends TeaModel {
    /**
     * <p>The ID of the IP pool.</p>
     * 
     * <strong>example:</strong>
     * <p>55xxxcff-ff22-4c00-854b-8997xxxxxx3a</p>
     */
    @NameInMap("Id")
    public String id;

    public static DedicatedIpPoolDeleteRequest build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpPoolDeleteRequest self = new DedicatedIpPoolDeleteRequest();
        return TeaModel.build(map, self);
    }

    public DedicatedIpPoolDeleteRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

}
