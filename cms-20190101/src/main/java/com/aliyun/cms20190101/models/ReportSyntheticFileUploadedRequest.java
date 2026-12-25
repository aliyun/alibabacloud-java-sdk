// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class ReportSyntheticFileUploadedRequest extends TeaModel {
    /**
     * <p>The <code>fileName</code> returned when you obtain the upload URL for the site monitoring file. Pass this value exactly as returned after the upload is complete. You must call this operation within 15 minutes after the file name is generated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ca-cert_41ab6cc3-f229-48ea-91b1-3e35a90fefb0_1797984000000</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The type code of the site monitoring file. Set this parameter to <code>1</code> when you report a CA certificate file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("FileType")
    public Integer fileType;

    @NameInMap("RegionId")
    public String regionId;

    public static ReportSyntheticFileUploadedRequest build(java.util.Map<String, ?> map) throws Exception {
        ReportSyntheticFileUploadedRequest self = new ReportSyntheticFileUploadedRequest();
        return TeaModel.build(map, self);
    }

    public ReportSyntheticFileUploadedRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public ReportSyntheticFileUploadedRequest setFileType(Integer fileType) {
        this.fileType = fileType;
        return this;
    }
    public Integer getFileType() {
        return this.fileType;
    }

    public ReportSyntheticFileUploadedRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
