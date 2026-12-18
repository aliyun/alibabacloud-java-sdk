// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class DeleteDiskPoolResponseBody extends TeaModel {
    /**
     * <p>The number of cloud disks in the DiskPool. If the value is greater than 0, the DiskPool cannot be released.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DiskCount")
    public Long diskCount;

    /**
     * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>A1C00637-AC84-5EFD-89B5-D5CE39F0F2B1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteDiskPoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteDiskPoolResponseBody self = new DeleteDiskPoolResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteDiskPoolResponseBody setDiskCount(Long diskCount) {
        this.diskCount = diskCount;
        return this;
    }
    public Long getDiskCount() {
        return this.diskCount;
    }

    public DeleteDiskPoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
