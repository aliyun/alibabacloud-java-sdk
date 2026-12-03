// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DeleteRecordFileRequest extends TeaModel {
    /**
     * <p>The list of screen recording file names to delete.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FileNames")
    public java.util.List<String> fileNames;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DeleteRecordFileRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteRecordFileRequest self = new DeleteRecordFileRequest();
        return TeaModel.build(map, self);
    }

    public DeleteRecordFileRequest setFileNames(java.util.List<String> fileNames) {
        this.fileNames = fileNames;
        return this;
    }
    public java.util.List<String> getFileNames() {
        return this.fileNames;
    }

    public DeleteRecordFileRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
