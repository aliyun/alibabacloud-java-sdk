// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class GetSyntheticFileUploadURLRequest extends TeaModel {
    /**
     * <p>The original name of the file to be uploaded, which can include an extension.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>root-ca.crt</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The type code of the file to be uploaded. The server recognizes <code>0</code> (<code>NOOP</code>), <code>1</code> (CA certificate), and <code>2</code> (user certificate).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("FileType")
    public Integer fileType;

    @NameInMap("RegionId")
    public String regionId;

    public static GetSyntheticFileUploadURLRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSyntheticFileUploadURLRequest self = new GetSyntheticFileUploadURLRequest();
        return TeaModel.build(map, self);
    }

    public GetSyntheticFileUploadURLRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public GetSyntheticFileUploadURLRequest setFileType(Integer fileType) {
        this.fileType = fileType;
        return this;
    }
    public Integer getFileType() {
        return this.fileType;
    }

    public GetSyntheticFileUploadURLRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
