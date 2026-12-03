// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeBoundRamUsersResponseBody extends TeaModel {
    /**
     * <p>The list of bound RAM user IDs.</p>
     */
    @NameInMap("RamIds")
    public java.util.List<String> ramIds;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeBoundRamUsersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeBoundRamUsersResponseBody self = new DescribeBoundRamUsersResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeBoundRamUsersResponseBody setRamIds(java.util.List<String> ramIds) {
        this.ramIds = ramIds;
        return this;
    }
    public java.util.List<String> getRamIds() {
        return this.ramIds;
    }

    public DescribeBoundRamUsersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
