// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class ReportSyntheticFileUploadedResponseBody extends TeaModel {
    /**
     * <p>The report result of the site monitoring CA certificate file. A value of <code>true</code> indicates that the uploaded file passed the check and was transferred and registered. A value of <code>false</code> indicates that the file check, transfer, or registration failed.</p>
     */
    @NameInMap("FileReportResult")
    public Boolean fileReportResult;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>5C772A91-3F6E-4D2B-8AE7-49C196027F33</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ReportSyntheticFileUploadedResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ReportSyntheticFileUploadedResponseBody self = new ReportSyntheticFileUploadedResponseBody();
        return TeaModel.build(map, self);
    }

    public ReportSyntheticFileUploadedResponseBody setFileReportResult(Boolean fileReportResult) {
        this.fileReportResult = fileReportResult;
        return this;
    }
    public Boolean getFileReportResult() {
        return this.fileReportResult;
    }

    public ReportSyntheticFileUploadedResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
