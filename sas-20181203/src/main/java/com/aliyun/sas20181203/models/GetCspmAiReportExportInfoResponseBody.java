// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCspmAiReportExportInfoResponseBody extends TeaModel {
    /**
     * <p>The signed OSS download URL of the report PDF file. This is the value saved in the export record and points to the cspm-ai-report/{aliUid}/{reportId}.pdf object. This parameter is available when ExportStatus is set to SUCCESS. If the export fails, an empty string is returned. This operation does not regenerate the URL. If the URL expires, you must call ExportCspmAiReport again.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-ai-report/1234567890/e25d171bf21a487b819a96d607641e36.pdf?Expires=1779182000&OSSAccessKeyId=****&Signature=">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-ai-report/1234567890/e25d171bf21a487b819a96d607641e36.pdf?Expires=1779182000&amp;OSSAccessKeyId=****&amp;Signature=</a>****</p>
     */
    @NameInMap("DownloadUrl")
    public String downloadUrl;

    /**
     * <p>A reserved field. The server does not return this field in the current version. The value is always empty.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-05-19</p>
     */
    @NameInMap("ExportDate")
    public String exportDate;

    /**
     * <p>The ID of the export task. The value is a 32-character hexadecimal string and echoes the ExportId in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>a3f5c9d2e7b1486092d4f6a8c0e2b4d6</p>
     */
    @NameInMap("ExportId")
    public String exportId;

    /**
     * <p>The export status. Valid values:</p>
     * <ul>
     * <li><strong>PENDING</strong>: Pending. This is a reserved value and is not returned in the current version.</li>
     * <li><strong>PROCESSING</strong>: Processing. This is a reserved value and is not returned in the current version.</li>
     * <li><strong>SUCCESS</strong>: The export succeeded and the report is available for download.</li>
     * <li><strong>FAILED</strong>: The export failed.
     * The current export process is synchronous. Only SUCCESS or FAILED is returned.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("ExportStatus")
    public String exportStatus;

    /**
     * <p>The name of the exported file. This is a reserved field. The server does not return this field in the current version. The value is always empty. The actual name of the OSS object is {reportId}.pdf, which is not returned in this field.</p>
     * 
     * <strong>example:</strong>
     * <p>e25d171bf21a487b819a96d607641e36.pdf</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The prompt message. This is a reserved field. The server does not return this field in the current version. The value is always empty. If a call fails, the error message is located in the top-level Message parameter of the response, not in this field.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-message</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the associated report. The value is a 32-character hexadecimal string and is the same as the ReportId parameter returned by the SubmitCspmAiReport operation or included in the ListCspmAiReportHistory response.</p>
     * 
     * <strong>example:</strong>
     * <p>e25d171bf21a487b819a96d607641e36</p>
     */
    @NameInMap("ReportId")
    public String reportId;

    /**
     * <p><strong>The request ID.</strong></p>
     * 
     * <strong>example:</strong>
     * <p>CB03A801-7A37-5686-8DC2-0B2A5E8B0011</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The expiration time of the download URL. The value is a UNIX timestamp in milliseconds. This corresponds to the url_expire_time field in the export record, which is calculated by adding the validity period in seconds multiplied by 1,000 to the time when the signature is generated. For example, the validity period can be configured as 3,600 seconds. If the URL expires, you must call ExportCspmAiReport again to refresh the download URL.</p>
     * 
     * <strong>example:</strong>
     * <p>1779182000000</p>
     */
    @NameInMap("UrlExpiredTime")
    public Long urlExpiredTime;

    public static GetCspmAiReportExportInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCspmAiReportExportInfoResponseBody self = new GetCspmAiReportExportInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCspmAiReportExportInfoResponseBody setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public GetCspmAiReportExportInfoResponseBody setExportDate(String exportDate) {
        this.exportDate = exportDate;
        return this;
    }
    public String getExportDate() {
        return this.exportDate;
    }

    public GetCspmAiReportExportInfoResponseBody setExportId(String exportId) {
        this.exportId = exportId;
        return this;
    }
    public String getExportId() {
        return this.exportId;
    }

    public GetCspmAiReportExportInfoResponseBody setExportStatus(String exportStatus) {
        this.exportStatus = exportStatus;
        return this;
    }
    public String getExportStatus() {
        return this.exportStatus;
    }

    public GetCspmAiReportExportInfoResponseBody setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public GetCspmAiReportExportInfoResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCspmAiReportExportInfoResponseBody setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }
    public String getReportId() {
        return this.reportId;
    }

    public GetCspmAiReportExportInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCspmAiReportExportInfoResponseBody setUrlExpiredTime(Long urlExpiredTime) {
        this.urlExpiredTime = urlExpiredTime;
        return this;
    }
    public Long getUrlExpiredTime() {
        return this.urlExpiredTime;
    }

}
