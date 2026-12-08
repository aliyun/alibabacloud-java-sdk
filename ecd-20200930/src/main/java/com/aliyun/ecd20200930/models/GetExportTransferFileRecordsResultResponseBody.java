// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetExportTransferFileRecordsResultResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the export task is complete.</p>
     */
    @NameInMap("IsCompleted")
    public Boolean isCompleted;

    /**
     * <p>The unique identifier of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The URL of the exported result file.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-shanghai.aliyuncs.com/export_folder//export-transferfile-auditlogs.csv">https://example-bucket.oss-cn-shanghai.aliyuncs.com/export_folder//export-transferfile-auditlogs.csv</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static GetExportTransferFileRecordsResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetExportTransferFileRecordsResultResponseBody self = new GetExportTransferFileRecordsResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetExportTransferFileRecordsResultResponseBody setIsCompleted(Boolean isCompleted) {
        this.isCompleted = isCompleted;
        return this;
    }
    public Boolean getIsCompleted() {
        return this.isCompleted;
    }

    public GetExportTransferFileRecordsResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetExportTransferFileRecordsResultResponseBody setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
