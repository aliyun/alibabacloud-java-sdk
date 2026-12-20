// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class FileImportUsersResponseBody extends TeaModel {
    /**
     * <p>The batch number of the current user import.</p>
     * 
     * <strong>example:</strong>
     * <p>1000123456789012</p>
     */
    @NameInMap("BatchNo")
    public Long batchNo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static FileImportUsersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FileImportUsersResponseBody self = new FileImportUsersResponseBody();
        return TeaModel.build(map, self);
    }

    public FileImportUsersResponseBody setBatchNo(Long batchNo) {
        this.batchNo = batchNo;
        return this;
    }
    public Long getBatchNo() {
        return this.batchNo;
    }

    public FileImportUsersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
