// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetInventoryExportTaskStatusRequest extends TeaModel {
    /**
     * <p>The ID of the asynchronous export task, which is returned by AsyncExportInventoryKnowledge or AsyncExportInventoryAsset.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>501</p>
     */
    @NameInMap("ExportTaskId")
    public Long exportTaskId;

    public static GetInventoryExportTaskStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInventoryExportTaskStatusRequest self = new GetInventoryExportTaskStatusRequest();
        return TeaModel.build(map, self);
    }

    public GetInventoryExportTaskStatusRequest setExportTaskId(Long exportTaskId) {
        this.exportTaskId = exportTaskId;
        return this;
    }
    public Long getExportTaskId() {
        return this.exportTaskId;
    }

}
