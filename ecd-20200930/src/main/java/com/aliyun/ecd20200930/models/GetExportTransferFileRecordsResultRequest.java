// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetExportTransferFileRecordsResultRequest extends TeaModel {
    /**
     * <p>The ID of the file transfer record export task to query.</p>
     * 
     * <strong>example:</strong>
     * <p>63f19b4c-27d0-4e85-b6a2-9cd817e4****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetExportTransferFileRecordsResultRequest build(java.util.Map<String, ?> map) throws Exception {
        GetExportTransferFileRecordsResultRequest self = new GetExportTransferFileRecordsResultRequest();
        return TeaModel.build(map, self);
    }

    public GetExportTransferFileRecordsResultRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
