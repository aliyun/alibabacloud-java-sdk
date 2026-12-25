// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteResourceReportTaskRequest extends TeaModel {
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The UUID of the resource report task to delete.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7b5f2c8e-3a91-4d62-8e17-2c6a40f9d3b5</p>
     */
    @NameInMap("ReportTaskUuid")
    public String reportTaskUuid;

    public static DeleteResourceReportTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteResourceReportTaskRequest self = new DeleteResourceReportTaskRequest();
        return TeaModel.build(map, self);
    }

    public DeleteResourceReportTaskRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DeleteResourceReportTaskRequest setReportTaskUuid(String reportTaskUuid) {
        this.reportTaskUuid = reportTaskUuid;
        return this;
    }
    public String getReportTaskUuid() {
        return this.reportTaskUuid;
    }

}
