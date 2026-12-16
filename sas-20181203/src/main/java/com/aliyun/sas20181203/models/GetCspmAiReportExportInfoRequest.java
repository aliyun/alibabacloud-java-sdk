// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCspmAiReportExportInfoRequest extends TeaModel {
    /**
     * <p>The ID of the export task. Obtain the value from the ExportId parameter returned by the ExportCspmAiReport operation. The value is a 32-character hexadecimal string. This parameter is required. If the value is empty, does not exist, or does not belong to the current account, the InvalidParam error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>a3f5c9d2e7b1486092d4f6a8c0e2b4d6</p>
     */
    @NameInMap("ExportId")
    public String exportId;

    public static GetCspmAiReportExportInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCspmAiReportExportInfoRequest self = new GetCspmAiReportExportInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetCspmAiReportExportInfoRequest setExportId(String exportId) {
        this.exportId = exportId;
        return this;
    }
    public String getExportId() {
        return this.exportId;
    }

}
