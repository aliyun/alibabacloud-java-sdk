// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class CreateAuditLogExportResponseBody extends TeaModel {
    /**
     * <p>The ID of the export task.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("ExportId")
    public String exportId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the task. After creation, the status is typically PENDING.</p>
     * 
     * <strong>example:</strong>
     * <p>READY</p>
     */
    @NameInMap("Status")
    public String status;

    public static CreateAuditLogExportResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditLogExportResponseBody self = new CreateAuditLogExportResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAuditLogExportResponseBody setExportId(String exportId) {
        this.exportId = exportId;
        return this;
    }
    public String getExportId() {
        return this.exportId;
    }

    public CreateAuditLogExportResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAuditLogExportResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
