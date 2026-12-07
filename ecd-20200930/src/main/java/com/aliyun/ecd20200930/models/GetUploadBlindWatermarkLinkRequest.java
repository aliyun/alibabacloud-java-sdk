// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetUploadBlindWatermarkLinkRequest extends TeaModel {
    /**
     * <p>The name of the blind watermark file to be uploaded.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>watermark-demo.png</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetUploadBlindWatermarkLinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetUploadBlindWatermarkLinkRequest self = new GetUploadBlindWatermarkLinkRequest();
        return TeaModel.build(map, self);
    }

    public GetUploadBlindWatermarkLinkRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public GetUploadBlindWatermarkLinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
