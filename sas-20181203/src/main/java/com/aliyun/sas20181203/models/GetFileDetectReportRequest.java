// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetFileDetectReportRequest extends TeaModel {
    /**
     * <p>The ID of the event associated with the detected file. You must specify at least one of the EventId and FileHash parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>81****</p>
     */
    @NameInMap("EventId")
    public Long eventId;

    /**
     * <p>The fields to query. You can specify multiple values separated by commas.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li><p><strong>ThreatTypes</strong>: the type of the threat intelligence event.</p>
     * </li>
     * <li><p><strong>Intelligences</strong>: the threat intelligence event.</p>
     * </li>
     * <li><p><strong>ThreatLevel</strong>: the threat intelligence level.</p>
     * </li>
     * <li><p><strong>Basic</strong>: the basic information of the report, such as the scan result.</p>
     * </li>
     * <li><p><strong>Sandbox</strong>: the detailed detection report of the cloud sandbox.</p>
     * </li>
     * </ul>
     * <p>Note: The preceding values may not be accepted when SourceType is set to object_scan. Verify the available values by calling the operation without the Field parameter, or contact the product team to confirm the valid values.</p>
     * 
     * <strong>example:</strong>
     * <p>Basic,ThreatTypes,Intelligences,Sandbox</p>
     */
    @NameInMap("Field")
    public String field;

    /**
     * <p>The hash value of the file to be detected. You must specify at least one of the EventId and FileHash parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>b63917332950e5d219d0737ffe31****</p>
     */
    @NameInMap("FileHash")
    public String fileHash;

    /**
     * <p>The language of the request and response. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The type of the data source. Valid values:</p>
     * <ul>
     * <li><strong>machine</strong>: alerts for hosts.</li>
     * <li><strong>object_scan</strong>: alerts for file detection.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>object_scan</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    public static GetFileDetectReportRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFileDetectReportRequest self = new GetFileDetectReportRequest();
        return TeaModel.build(map, self);
    }

    public GetFileDetectReportRequest setEventId(Long eventId) {
        this.eventId = eventId;
        return this;
    }
    public Long getEventId() {
        return this.eventId;
    }

    public GetFileDetectReportRequest setField(String field) {
        this.field = field;
        return this;
    }
    public String getField() {
        return this.field;
    }

    public GetFileDetectReportRequest setFileHash(String fileHash) {
        this.fileHash = fileHash;
        return this;
    }
    public String getFileHash() {
        return this.fileHash;
    }

    public GetFileDetectReportRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetFileDetectReportRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetFileDetectReportRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

}
