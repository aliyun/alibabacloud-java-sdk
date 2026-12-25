// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncNotifyTargetFromV1ResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7b1c92d4-53ae-4f06-9a38-c2d870e165b9</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SyncNotifyTargetFromV1ResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SyncNotifyTargetFromV1ResponseBody self = new SyncNotifyTargetFromV1ResponseBody();
        return TeaModel.build(map, self);
    }

    public SyncNotifyTargetFromV1ResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
